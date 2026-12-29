package com.mraof.minestuck.api.editmode;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.List;

import javax.annotation.Nullable;

/**
 * A predicate for checking whether blocks are multipart and additionally which positions are connected.
 * @see RegisterMultipartPredicatesEvent
 */
public interface MultipartPredicate
{
	/**
	 * Tests if the specified block is a multipart block supported by this predicate.
	 * Returns a {@link Multipart} if so, or {@code null} otherwise.
	 *
	 * @param level The level.
	 * @param pos   The position of the block. May be mutable, so make sure to pass an immutable version into the {@code Multipart} constructor!
	 * @param state The block state.
	 * @return The overall {@code Multipart} represented by the block, or {@code null} otherwise.
	 */
	public @Nullable Multipart test(Level level, BlockPos pos, BlockState state);
	
	public record ConfiguredPropertyPredicate(List<Property<?>> properties, MultipartPredicate predicate) {}
}