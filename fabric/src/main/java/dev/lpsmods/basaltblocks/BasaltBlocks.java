package dev.lpsmods.basaltblocks;

import com.mrcrayfish.framework.FrameworkSetup;
import dev.lpsmods.basaltblocks.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class BasaltBlocks implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FrameworkSetup.run();
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
