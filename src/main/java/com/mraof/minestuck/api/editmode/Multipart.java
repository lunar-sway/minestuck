package com.mraof.minestuck.api.editmode;

import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Objects;

/**
 * Represents a multiblock structure in the world, like an alchemiter or a door.
 */
public record Multipart(Object key, List<BlockPos> positions)
{
	/**
	 * Constructs a new {@code Multipart}.
	 *
	 * @param key       A unique key identifying this {@code Multipart}.
	 * @param positions A list of every {@code BlockPos} this {@code Multipart} occupies. The positions must all be {@linkplain BlockPos#immutable() immutable}.
	 */
	public Multipart
	{
		Objects.requireNonNull(key, "key");
		Objects.requireNonNull(positions, "positions");
	}
	
	public boolean isFullyInside(BlockPos min, BlockPos max)
	{
		for(BlockPos partPos : positions)
		{
			if(partPos.getX() < min.getX() || partPos.getX() > max.getX() || partPos.getY() < min.getY() || partPos.getY() > max.getY() || partPos.getZ() < min.getZ() || partPos.getZ() > max.getZ())
				return false;
		}
		return true;
	}
}