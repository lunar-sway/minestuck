package com.mraof.minestuck.network.editmode;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.computer.editmode.ServerEditHandler;
import com.mraof.minestuck.network.MSPacket;
import com.mraof.minestuck.util.MSSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record CursorSoundPacket(BlockPos pos, boolean filled) implements MSPacket.PlayToServer
{
	public static final Type<CursorSoundPacket> ID = new Type<>(Minestuck.id("editmode_drag/cursor_sound"));
	public static final StreamCodec<FriendlyByteBuf, CursorSoundPacket> STREAM_CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, CursorSoundPacket::pos, ByteBufCodecs.BOOL, CursorSoundPacket::filled, CursorSoundPacket::new);
	
	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return ID;
	}
	
	@Override
	public void execute(IPayloadContext context, ServerPlayer player)
	{
		if(!ServerEditHandler.isInEditmode(player)) return;
		player.level().playSound(player, pos, (filled ? MSSoundEvents.EVENT_EDIT_MODE_CURSOR_FILLED : MSSoundEvents.EVENT_EDIT_MODE_CURSOR_EMPTY).get(), SoundSource.AMBIENT, 0.5f, 1.0f);
	}
}