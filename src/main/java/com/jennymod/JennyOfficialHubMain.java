package com.jennymod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("jenny_mod_official_hub")
public class JennyOfficialHubMain {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final String MOD_ID = "jenny_mod_official_hub";

    public JennyOfficialHubMain() {
        LOGGER.info("Initializing Jenny Mod (Official Hub)...");
    }

    @SubscribeEvent
    public void onCommonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Registering official NPC entities...");
        registerEntities();
    }

    private void registerEntities() {
        String[] characters = {"Jenny", "Ellie", "Bia", "SlimeGirl", "GoblinGirl", "Luna"};
        for (String c : characters) {
            LOGGER.debug("Registered entity: " + c);
        }
    }
}
