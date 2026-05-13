package com.qloak.waybound.neoforge;

import com.qloak.waybound.WayboundMod;
import com.qloak.waybound.WayboundItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(WayboundMod.MOD_ID)
public class WayboundNeoForge {
    public WayboundNeoForge(IEventBus modBus) {
        WayboundItems.ITEMS.register();
        WayboundMod.init();

        modBus.addListener(this::onCreativeTab);
    }

    private void onCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(new ItemStack(WayboundItems.WAYBOUND_COMPASS.get()));
        }
    }
}
