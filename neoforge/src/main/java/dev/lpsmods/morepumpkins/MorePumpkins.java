package dev.lpsmods.morepumpkins;


import dev.lpsmods.morepumpkins.datafixer.NeoForgeLegacyIds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(Constants.MOD_ID)
public class MorePumpkins {

    public MorePumpkins(IEventBus eventBus) {
        eventBus.addListener(this::onCommonSetup);
        NeoForgeLegacyIds.registerLegacyAliases(eventBus);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Bootstrap::init);
    }
}