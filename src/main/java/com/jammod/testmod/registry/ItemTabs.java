package com.jammod.testmod.registry;

import com.jammod.testmod.TestMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;


public class ItemTabs {
    //レジストリ作成
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TestMod.MOD_ID);
    //タブを作成
    public static final RegistryObject<CreativeModeTab> ITEM_TAB =
            TABS.register("item_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetabs.item_tab"))
                    .icon(TestItems.GERMANY_CANDY.get()::getDefaultInstance)
                    .displayItems((pParameters, pOutput) -> {
                        //タブにアイテムを追加
                        pOutput.accept(TestItems.GERMANY_CANDY.get());
                    })
                    //タブの順番を設定
                    //.withTabsAfter()
                    .build());
    public static void register(IEventBus eventBus){
        TABS.register(eventBus);
    }
}
