package dev.lpsmods.morepumpkins;

import dev.lpsmods.morepumpkins.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class MorePumpkins implements ModInitializer {
    
    @Override
    public void onInitialize() {
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
