package com.mraof.minestuck.client.model.armor;

import com.mraof.minestuck.Minestuck;
import com.mraof.minestuck.item.armor.CircuitBreakerArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CircuitBreakerArmorModel extends GeoModel<CircuitBreakerArmorItem>
{
	@Override
	public ResourceLocation getModelResource(CircuitBreakerArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "geo/circuit_breaker_armor.geo.json");
	}
	
	@Override
	public ResourceLocation getTextureResource(CircuitBreakerArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "textures/models/armor/circuit_breaker.png");
	}
	
	@Override
	public ResourceLocation getAnimationResource(CircuitBreakerArmorItem animatable)
	{
		return ResourceLocation.fromNamespaceAndPath(Minestuck.MOD_ID, "animations/circuit_breaker.animation.json");
	}
}
