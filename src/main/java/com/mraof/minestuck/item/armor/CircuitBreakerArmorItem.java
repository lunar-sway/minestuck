package com.mraof.minestuck.item.armor;

import com.mraof.minestuck.client.model.armor.CircuitBreakerArmorModel;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.ParametersAreNonnullByDefault;

import org.jetbrains.annotations.Nullable;


import java.util.function.Consumer;

@ParametersAreNonnullByDefault
public class CircuitBreakerArmorItem extends ArmorItem implements GeoItem
{
	private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
	
	public CircuitBreakerArmorItem(Holder<ArmorMaterial> mat, ArmorItem.Type slot, Properties props)
	{
		super(mat, slot, props);
		SingletonGeoAnimatable.registerSyncedAnimatable(this);
	}
	
	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllers)
	{
	
	}
	
	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache()
	{
		return cache;
	}
	
	@Override
	public void createGeoRenderer(Consumer<GeoRenderProvider> consumer)
	{
		consumer.accept(new GeoRenderProvider()
		{
			private GeoArmorRenderer<?> renderer;
			
			@Override
			public <T extends LivingEntity> @Nullable HumanoidModel<?> getGeoArmorRenderer(@Nullable T livingEntity,
																						   ItemStack itemStack, @Nullable EquipmentSlot equipmentSlot, @Nullable HumanoidModel<T> original)
			{
				if(this.renderer == null)
					this.renderer = new GeoArmorRenderer<>(new CircuitBreakerArmorModel());
				
				return this.renderer;
			}
		});
	}
}
