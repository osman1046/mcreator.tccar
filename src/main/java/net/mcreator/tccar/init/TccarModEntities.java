
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.tccar.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.tccar.entity.SEntity;
import net.mcreator.tccar.entity.PlainDwellerEntity;
import net.mcreator.tccar.TccarMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TccarModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITIES, TccarMod.MODID);
	public static final RegistryObject<EntityType<PlainDwellerEntity>> PLAIN_DWELLER = register("plain_dweller",
			EntityType.Builder.<PlainDwellerEntity>of(PlainDwellerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PlainDwellerEntity::new)

					.sized(0.6f, 3f));
	public static final RegistryObject<EntityType<SEntity>> S = register("projectile_s",
			EntityType.Builder.<SEntity>of(SEntity::new, MobCategory.MISC).setCustomClientFactory(SEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			PlainDwellerEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(PLAIN_DWELLER.get(), PlainDwellerEntity.createAttributes().build());
	}
}
