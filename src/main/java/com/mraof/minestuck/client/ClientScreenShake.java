package com.mraof.minestuck.client;

import com.mraof.minestuck.Minestuck;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = Minestuck.MOD_ID, value = Dist.CLIENT)
public final class ClientScreenShake
{
	private static float intensity = 0f;
	private static int totalTicks = 0;
	private static int ticksLeft = 0;
	private static float phase = 0f;
	
	public static void shake(float strength, int durationTicks)
	{
		intensity = Math.max(intensity, strength);
		totalTicks = Math.max(totalTicks, durationTicks);
		ticksLeft = Math.max(ticksLeft, durationTicks);
	}
	
	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event)
	{
		if(ticksLeft > 0) ticksLeft--;
		if(ticksLeft == 0)
		{
			intensity = 0f;
			totalTicks = 0;
		}
		phase += 0.15f;
	}
	
	@SubscribeEvent
	public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event)
	{
		if(ticksLeft <= 0) return;
		float decay = (float) ticksLeft / totalTicks;
		float amp = intensity * decay;
		event.setYaw(event.getYaw() + (float) (Math.sin(phase * 3.7) * amp * 3.0));
		event.setPitch(event.getPitch() + (float) (Math.cos(phase * 4.3) * amp * 2.5));
		event.setRoll(event.getRoll() + (float) (Math.sin(phase * 5.1) * amp * 1.5));
	}
}
