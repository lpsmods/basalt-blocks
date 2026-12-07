package dev.lpsmods.basaltblocks.datafixer;

import dev.lpsmods.basaltblocks.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.stream.Stream;

/**
 * @author Legopitstop
 */
public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
            "basalt_slab",
            "basalt_stairs",
            "basalt_wall",
            "basalt_button",
            "basalt_pressure_plate",
            "smooth_basalt_slab",
            "smooth_basalt_stairs",
            "smooth_basalt_wall",
            "smooth_basalt_button",
            "smooth_basalt_pressure_plate",
            "chiseled_polished_basalt",
            "polished_basalt_slab",
            "polished_basalt_stairs",
            "polished_basalt_wall",
            "polished_basalt_button",
            "polished_basalt_pressure_plate",
            "polished_basalt_brick_door",
            "polished_basalt_brick_trapdoor",
            "polished_basalt_bricks",
            "cracked_polished_basalt_bricks",
            "polished_basalt_brick_pillar",
            "polished_basalt_brick_slab",
            "polished_basalt_brick_stairs",
            "polished_basalt_brick_wall",
            "polished_basalt_brick_button",
            "polished_basalt_brick_pressure_plate",
            "cobbled_basalt",
            "cobbled_basalt_slab",
            "cobbled_basalt_stairs",
            "cobbled_basalt_wall",
            "cobbled_basalt_button",
            "cobbled_basalt_pressure_plate"
    );
    private static final List<String> STANDALONE_ITEMS = List.of();
    public static final List<String> ITEMS = Stream.concat(BLOCKS.stream(), STANDALONE_ITEMS.stream()).toList();

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("basaltblocks", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
