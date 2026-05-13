package com.qloak.waybound;

import com.qloak.qlibs.core.platform.Platform;
import com.qloak.qlibs.render.HudOverlay;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WayboundMod {
    public static final String MOD_ID = "waybound";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("waybound on {}", Platform.getLoaderName());

        WayboundConfig.init();
        WayboundItems.init();
        WayboundNetworking.init();

        HudOverlay.init();
        WayboundHud.register();

        LOGGER.info("waybound loaded");
    }
}
