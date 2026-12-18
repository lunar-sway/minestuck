package com.mraof.minestuck.api.editmode;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.bus.api.Event;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * An event for registering {@link MultipartPredicate MultipartPredicates} for edit mode.
 * Use this event to add support for multipart blocks from other mods.
 * </p>
 * <p>This event is fired on the NeoForge event bus.</p>
 */
public final class RegisterMultipartPredicatesEvent extends Event
{
	//visible to avoid synthetic accessors in reload()
	final Map<ResourceKey<Block>, MultipartPredicate> blocks = new IdentityHashMap<>();
	final List<MultipartPredicate.ConfiguredPropertyPredicate> byProperty = new ArrayList<>();
	final List<MultipartPredicate> generic = new ArrayList<>();
	
	/**
	 * Registers a {@code MultipartPredicate} for a specific block.
	 * @param key The block ID.
	 * @param predicate The predicate.
	 */
	public void registerBlockMultipart(ResourceKey<Block> key, MultipartPredicate predicate)
	{
		blocks.put(Objects.requireNonNull(key, "key"), Objects.requireNonNull(predicate, "predicate"));
	}
	
	/**
	 * {@code Holder} version of {@link #registerBlockMultipart(ResourceKey, MultipartPredicate)}.
	 * @param holder The block holder.
	 * @param predicate The predicate.
	 */
	public void registerBlockMultipart(Holder<Block> holder, MultipartPredicate predicate)
	{
		registerBlockMultipart(holder.getKey(), predicate);
	}
	
	/**
	 * Registers a {@code MultipartPredicate} for a block state property.
	 * @param predicate The predicate.
	 */
	public void registerPropertyMultipart(List<Property<?>> properties, MultipartPredicate predicate)
	{
		byProperty.add(new MultipartPredicate.ConfiguredPropertyPredicate(List.copyOf(properties), Objects.requireNonNull(predicate)));
	}
	
	/**
	 * Registers a generic {@code MultipartPredicate}.
	 * @param predicate The predicate.
	 */
	public void registerGenericMultipart(MultipartPredicate predicate)
	{
		generic.add(Objects.requireNonNull(predicate));
	}
}