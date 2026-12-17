package com.mraof.minestuck.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.Event;

import javax.annotation.Nullable;
import java.util.List;

public class EditmodeMultipartEvent extends Event
{
	private final Level level;
	private final BlockPos pos;
	private final BlockState state;
	@Nullable
	private Multipart multipart;
	
	public EditmodeMultipartEvent(Level level, BlockPos pos, BlockState state)
	{
		this.level = level;
		this.pos = pos;
		this.state = state;
	}
	
	public Level getLevel()
	{
		return level;
	}
	
	public BlockPos getPos()
	{
		return pos;
	}
	
	public BlockState getState()
	{
		return state;
	}
	
	@Nullable
	public Multipart getMultipart()
	{
		return multipart;
	}
	
	public void setMultipart(@Nullable Multipart multipart)
	{
		this.multipart = multipart;
	}
	
	public record Multipart(Object key, List<BlockPos> positions)
	{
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
}
