
package net.mcreator.tccar.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.tccar.procedures.SariKristalPlayerFinishesUsingItemProcedure;
import net.mcreator.tccar.init.TccarModTabs;

public class SariKristalItem extends Item {
	public SariKristalItem() {
		super(new Item.Properties().tab(TccarModTabs.TAB_GODSTRADE).stacksTo(64).fireResistant().rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).nutrition(20).saturationMod(10f).alwaysEat()

				.build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();

		SariKristalPlayerFinishesUsingItemProcedure.execute(entity);
		return retval;
	}
}
