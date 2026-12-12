package com.mraof.minestuck.client.model.armor;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.item.armor.BasiliskArmorItem;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import net.minecraft.client.renderer.entity.layers.CapeLayer;

public class BasiliskArmorModel extends GeoModel<BasiliskArmorItem>
{
	@Override
	public ResourceLocation getModelResource(BasiliskArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "geo/basilisk_outfit.geo.json");
	}
	
	@Override
	public ResourceLocation getTextureResource(BasiliskArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "textures/models/armor/basilisk_outfit.png");
	}
	
	@Override
	public ResourceLocation getAnimationResource(BasiliskArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "animations/basilisk_outfit.animation.json");
	}
	
	@Override
	public void setCustomAnimations(BasiliskArmorItem animatable, long instanceId, AnimationState<BasiliskArmorItem> animationState) {
		super.setCustomAnimations(animatable, instanceId, animationState);
		
		GeoBone tail = this.getAnimationProcessor().getBone("armorTail");
		Entity entity = animationState.getData(DataTickets.ENTITY);
		
		if (tail != null && entity instanceof AbstractClientPlayer player) {
			float partialTick = animationState.getPartialTick();
			
			//capeLayer.render()
			double d0 = Mth.lerp(partialTick, player.xCloakO, player.xCloak) - Mth.lerp(partialTick, player.xo, player.getX());
			double d1 = Mth.lerp(partialTick, player.yCloakO, player.yCloak) - Mth.lerp(partialTick, player.yo, player.getY());
			double d2 = Mth.lerp(partialTick, player.zCloakO, player.zCloak) - Mth.lerp(partialTick, player.zo, player.getZ());
			
			float bodyRot = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
			double sin = Mth.sin(bodyRot * ((float) Math.PI / 180F));
			double cos = -Mth.cos(bodyRot * ((float) Math.PI / 180F));
			
			float verticalSwing = Mth.clamp((float) d1 * 10.0F, -6.0F, 32.0F);
			float forwardSwing = Mth.clamp((float) (d0 * sin + d2 * cos) * 150.0F, 0.0F, 180.0F);
			float sideSwing = Mth.clamp((float) (d0 * cos - d2 * sin) * 100.0F, -20.0F, 20.0F);
			
			float walkDist = Mth.lerp(partialTick, player.oBob, player.bob);
			verticalSwing += Mth.sin(Mth.lerp(partialTick, player.walkDistO, player.walkDist) * 6.0F) * 20.0F * walkDist;
			
			float liftAngle = 12.0F + (forwardSwing / 1.5F) + (verticalSwing * 0.5F);
			liftAngle = Mth.clamp(liftAngle, 5.0F, 75.0F);
			
			float xRot = (float) Math.toRadians(liftAngle);
			float zRot = (float) Math.toRadians(sideSwing / 2.0F);
			float yRot = (float) Math.toRadians(sideSwing / 2.0F);
			
			tail.setRotX(-xRot);
			tail.setRotY(yRot);
			tail.setRotZ(zRot);
		}
	}

	
}
