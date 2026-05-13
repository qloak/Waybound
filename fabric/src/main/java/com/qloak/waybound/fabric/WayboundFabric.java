package com.qloak.waybound.fabric;

import com.qloak.waybound.WayboundMod;
import com.qloak.waybound.WayboundItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

public class WayboundFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        WayboundItems.ITEMS.register();
        WayboundMod.init();

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(new ItemStack(WayboundItems.WAYBOUND_COMPASS.get()));
        });
    }
}
