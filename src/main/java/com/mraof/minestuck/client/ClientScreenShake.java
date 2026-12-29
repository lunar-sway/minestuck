package com.mraof.minestuck.client;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.MinestuckConfig;
import net.minecraft.util.Mth;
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
		float screenShake = MinestuckConfig.CLIENT.screenShake.get().floatValue();
		if(screenShake == 0.0D)
			return;
		
		intensity = Math.max(intensity, strength * screenShake);
		totalTicks = Math.max(totalTicks, durationTicks);
		ticksLeft = Math.max(ticksLeft, durationTicks);
	}
	
	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event)
	{
		if(MinestuckConfig.CLIENT.screenShake.get() == 0.0D)
		{
			ticksLeft = 0;
			intensity = 0f;
			totalTicks = 0;
			return;
		}
		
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
		if(ticksLeft <= 0 || MinestuckConfig.CLIENT.screenShake.get() == 0.0D)
			return;
		
		float decay = (float) ticksLeft / totalTicks;
		float amp = intensity * decay;
		event.setYaw(event.getYaw() + Mth.sin(phase * 3.7f) * amp * 3.0f);
		event.setPitch(event.getPitch() + Mth.cos(phase * 4.3f) * amp * 2.5f);
		event.setRoll(event.getRoll() + Mth.sin(phase * 5.1f) * amp * 1.5f);
	}
}
