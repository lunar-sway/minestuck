package com.mraof.minestuck.network.editmode;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.client.ClientScreenShake;
import com.mraof.minestuck.network.MSPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ScreenShakePacket(float intensity, int duration) implements MSPacket.PlayToClient
{
	public static final Type<ScreenShakePacket> ID = new Type<>(Minestuck.id("screen_shake"));
	public static final StreamCodec<FriendlyByteBuf, ScreenShakePacket> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.FLOAT, ScreenShakePacket::intensity, ByteBufCodecs.VAR_INT, ScreenShakePacket::duration, ScreenShakePacket::new);
	
	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return ID;
	}
	
	@Override
	public void execute(IPayloadContext context)
	{
		context.enqueueWork(() -> ClientScreenShake.shake(intensity, duration));
	}
}
