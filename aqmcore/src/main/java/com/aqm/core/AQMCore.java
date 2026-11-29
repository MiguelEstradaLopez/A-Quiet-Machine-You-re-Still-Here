package com.aqm.core;

import com.aqm.core.ecology.ZombieSpawnController;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(AQMCore.MODID)
public class AQMCore {
    public static final String MODID = "aqmcore";
    private static final Logger LOGGER = LogUtils.getLogger();

    public AQMCore() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        ZombieSpawnController.register();
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("A Quiet Machine: Core (aqmcore) initialized.");
    }
}
