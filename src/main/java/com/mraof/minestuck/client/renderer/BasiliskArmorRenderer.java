package com.mraof.minestuck.client.renderer;

import com.mraof.minestuck.client.model.armor.BasiliskArmorModel;
import com.mraof.minestuck.item.armor.BasiliskArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class BasiliskArmorRenderer extends GeoArmorRenderer<BasiliskArmorItem>
{
	public BasiliskArmorRenderer()
	{
		super(new BasiliskArmorModel());
	}
	
	@Override
	protected void applyBoneVisibilityBySlot(EquipmentSlot currentSlot) {
		super.applyBoneVisibilityBySlot(currentSlot);
		
		if (currentSlot == EquipmentSlot.CHEST) {
			this.getGeoModel().getBone("armorBody").ifPresent(body -> setBoneVisible(body, true));
			this.getGeoModel().getBone("armorChest").ifPresent(chest -> setBoneVisible(chest, true));
			this.getGeoModel().getBone("armorWaist").ifPresent(waist -> setBoneVisible(waist, false));
		} else if (currentSlot == EquipmentSlot.LEGS) {
			this.getGeoModel().getBone("armorBody").ifPresent(body -> setBoneVisible(body, true));
			this.getGeoModel().getBone("armorChest").ifPresent(chest -> setBoneVisible(chest, false));
			this.getGeoModel().getBone("armorWaist").ifPresent(waist -> setBoneVisible(waist, true));
		}
	}
}
