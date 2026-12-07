package dev.lpsmods.basaltblocks;


import dev.lpsmods.basaltblocks.datafixer.NeoForgeLegacyIds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Author: legopitstop
 */
@Mod(Constants.MOD_ID)
public class BasaltBlocks {
    public BasaltBlocks(IEventBus eventBus) {
        NeoForgeLegacyIds.registerLegacyAliases(eventBus);
    }
}
