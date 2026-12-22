package com.mraof.minestuck.client.renderer;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.model.pipeline.VertexConsumerWrapper;

public final class SelectedPreviewRenderer extends VertexConsumerWrapper
{
	private final float alphaMultiplier;
	
	public SelectedPreviewRenderer(VertexConsumer delegate, float alphaMultiplier)
	{
		super(delegate);
		this.alphaMultiplier = Mth.clamp(alphaMultiplier, 0f, 1f);
	}
	
	@Override
	public VertexConsumer setColor(int red, int green, int blue, int alpha)
	{
		return parent.setColor(red, green, blue, Math.round(alpha * alphaMultiplier));
	}
}
