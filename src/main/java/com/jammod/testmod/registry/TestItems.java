package com.jammod.testmod.registry;

import com.jammod.testmod.TestMod;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TestItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TestMod.MOD_ID);
    //アイテム作成とレジストリ登録
    public static final RegistryObject<Item> GERMANY_CANDY = ITEMS.register("germany_candy",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.8f) //隠し満腹度
                    .alwaysEdible()
                    .effect(new MobEffectInstance(MobEffects.GLOWING,600),1.0f)
                    .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 1.0f)
                    .build())));

    //レジストリ登録
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
