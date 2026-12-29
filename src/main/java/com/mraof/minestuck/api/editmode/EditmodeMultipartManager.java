package com.mraof.minestuck.api.editmode;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.block.machine.MachineMultiblock;
import com.mraof.minestuck.item.block.MultiblockItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoader;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.*;

/**
 * Manages {@link Multipart Multiparts} for edit mode.
 *
 * @see RegisterMultipartPredicatesEvent
 */
@EventBusSubscriber(modid = Minestuck.MOD_ID)
public final class EditmodeMultipartManager
{
	private static final Map<ResourceKey<Block>, MultipartPredicate> BLOCK_PREDICATES = new IdentityHashMap<>();
	private static final List<MultipartPredicate.ConfiguredPropertyPredicate> PROPERTY_PREDICATES = new ArrayList<>();
	private static final List<MultipartPredicate> GENERIC_PREDICATES = new ArrayList<>();
	
	private EditmodeMultipartManager()
	{
	}
	
	/**
	 * Checks if the specified block is part of a multiblock structure, and returns a {@link Multipart} representing the overall multiblock if so.
	 *
	 * @param level The level.
	 * @param pos   The position of the block.
	 * @param state The block state.
	 * @return A {@code Multipart} representing the overall multiblock, or {@code null} if the block isn't part of one.
	 */
	@Nullable
	public static Multipart findMultipart(Level level, BlockPos pos, BlockState state)
	{
		//Avoid checking air blocks just to reduce the number of times we consult the predicates.
		if(state.isAir()) return null;
		
		//Check blocks first since they're the most specific
		ResourceKey<Block> key = state.getBlock().builtInRegistryHolder().getKey();
		MultipartPredicate predicate = BLOCK_PREDICATES.get(key);
		Multipart ret = predicate != null ? predicate.test(level, pos = pos.immutable(), state) : null;
		if(ret != null) return ret;
		
		//Check block state properties second because they're more specific than generic predicates
		parent:
		for(MultipartPredicate.ConfiguredPropertyPredicate pred : PROPERTY_PREDICATES)
		{
			for(Property<?> property : pred.properties())
				if(!state.hasProperty(property))
					continue parent;
			
			ret = pred.predicate().test(level, pos = pos.immutable(), state);
			if(ret != null) return ret;
		}
		
		//Check generic predicates last because they're the least specific
		for(MultipartPredicate pred : GENERIC_PREDICATES)
		{
			ret = pred.test(level, pos, state); //Don't make the position immutable to avoid excess allocations
			if(ret != null) return ret;
		}
		
		return null;
	}
	
	private static void reload()
	{
		BLOCK_PREDICATES.clear();
		PROPERTY_PREDICATES.clear();
		GENERIC_PREDICATES.clear();
		
		RegisterMultipartPredicatesEvent event = new RegisterMultipartPredicatesEvent();
		ModLoader.postEvent(event);
		
		BLOCK_PREDICATES.putAll(event.blocks);
		PROPERTY_PREDICATES.addAll(event.byProperty);
		GENERIC_PREDICATES.addAll(event.generic);
	}
	
	@SubscribeEvent
	static void onCommonSetup(FMLCommonSetupEvent event)
	{
		event.enqueueWork(EditmodeMultipartManager::reload);
	}
	
	@SubscribeEvent
	static void registerDefaults(RegisterMultipartPredicatesEvent event)
	{
		event.registerBlockMultipart(Blocks.PISTON_HEAD.builtInRegistryHolder(), (level, pos, state) ->
		{
			Direction facing = state.getValue(BlockStateProperties.FACING);
			BlockPos basePos = pos.relative(facing.getOpposite()).immutable();
			BlockState base = level.getBlockState(basePos);
			if(base.getBlock() instanceof PistonBaseBlock && base.getValue(BlockStateProperties.EXTENDED) && base.getValue(BlockStateProperties.FACING) == facing)
				return new Multipart(basePos, List.of(basePos, pos.immutable()));
			return null;
		});
		
		MultipartPredicate pistonBase = (level, pos, state) ->
		{
			if(!state.getValue(BlockStateProperties.EXTENDED)) return null;
			Direction facing = state.getValue(BlockStateProperties.FACING);
			BlockPos headPos = pos.relative(facing);
			BlockState head = level.getBlockState(headPos);
			if(head.getBlock() instanceof PistonHeadBlock && head.getValue(BlockStateProperties.FACING) == facing)
				return new Multipart(pos, List.of(pos, headPos));
			return null;
		};
		
		event.registerBlockMultipart(Blocks.PISTON.builtInRegistryHolder(), pistonBase);
		event.registerBlockMultipart(Blocks.STICKY_PISTON.builtInRegistryHolder(), pistonBase);
		
		event.registerPropertyMultipart(List.of(DOUBLE_BLOCK_HALF), (level, pos, state) ->
		{
			BlockPos lowerPos = state.getValue(DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos;
			BlockPos upperPos = lowerPos.above();
			BlockState lower = level.getBlockState(lowerPos), upper = level.getBlockState(upperPos);
			if(lower.is(state.getBlock()) && upper.is(state.getBlock()) && lower.getValue(DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER && upper.getValue(DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER)
				return new Multipart(lowerPos, List.of(lowerPos, upperPos));
			return null;
		});
		
		event.registerPropertyMultipart(List.of(BED_PART, HORIZONTAL_FACING), (level, pos, state) ->
		{
			Direction facing = state.getValue(HORIZONTAL_FACING);
			BlockPos footPos = state.getValue(BED_PART) == BedPart.HEAD ? pos.relative(facing.getOpposite()) : pos;
			BlockPos headPos = footPos.relative(facing);
			BlockState foot = level.getBlockState(footPos), head = level.getBlockState(headPos);
			if(foot.is(state.getBlock()) && head.is(state.getBlock()) && foot.getValue(BED_PART) == BedPart.FOOT && head.getValue(BED_PART) == BedPart.HEAD)
				return new Multipart(footPos, List.of(footPos, headPos));
			return null;
		});
		
		event.registerGenericMultipart((level, pos, state) ->
		{
			if(state.getBlock().asItem() instanceof MultiblockItem multiblockItem)
			{
				MachineMultiblock multiblock = multiblockItem.getMultiblock();
				MachineMultiblock.Placement placement = multiblock.findValidPlacement(level, pos, state).orElse(null);
				if(placement == null) return null;
				return new Multipart(new MachineKey(multiblock, placement), multiblock.getRequiredPositions(placement));
			}
			return null;
		});
	}
	
	private record MachineKey(MachineMultiblock multiblock, MachineMultiblock.Placement placement)
	{
	}
}