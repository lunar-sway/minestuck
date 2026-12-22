package com.mraof.minestuck.computer.editmode;

import net.minecraft.core.BlockPos;

import java.util.ArrayList;
import java.util.List;

public final class ClientMoveTransitions
{
	public record Transition(BlockPos from, BlockPos to, long startTime, boolean isCopy) { }
	
	public record Interpolated(double x, double y, double z, float r, float g, float b) { }
	
	private static final long DURATION_MS = 180;
	private static final List<Transition> active = new ArrayList<>();
	
	public static void start(List<BlockPos> from, List<BlockPos> to) {start(from, to, false);}
	
	public static void start(List<BlockPos> from, List<BlockPos> to, boolean isCopy)
	{
		long now = System.currentTimeMillis();
		for(int i = 0; i < from.size(); i++)
		{
			BlockPos fromPos = from.get(i);
			active.removeIf(t -> t.from().equals(fromPos) && now - t.startTime() < DURATION_MS);
			active.add(new Transition(fromPos, to.get(i), now, isCopy));
		}
	}
	
	public static boolean hasActive()
	{
		purgeExpired();
		return !active.isEmpty();
	}
	
	private static void purgeExpired()
	{
		long now = System.currentTimeMillis();
		active.removeIf(t -> now - t.startTime() > DURATION_MS);
	}
	
	public static List<Interpolated> getInterpolatedPositions()
	{
		purgeExpired();
		long now = System.currentTimeMillis();
		List<Interpolated> out = new ArrayList<>(active.size());
		for(Transition t : active)
		{
			double ease = 1 - Math.pow(1 - Math.min(1.0, (now - t.startTime()) / (double) DURATION_MS), 3);
			out.add(new Interpolated(t.from().getX() + (t.to().getX() - t.from().getX()) * ease, t.from().getY() + (t.to().getY() - t.from().getY()) * ease, t.from().getZ() + (t.to().getZ() - t.from().getZ()) * ease, t.isCopy() ? 0.33f : 1f, t.isCopy() ? 1f : 0.67f, t.isCopy() ? 1f : 0f));
		}
		return out;
	}
}