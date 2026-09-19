package astro.worldremoulded.world;

import astro.worldremoulded.WorldRemoulded;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public abstract class WRBiomeKeys {

    public static final RegistryKey<Biome> ROCKY_HILLS = register("rocky_hills");
    public static final RegistryKey<Biome> THICKET = register("thicket");
    public static final RegistryKey<Biome> BEECH_FOREST = register("beech_forest");
    public static final RegistryKey<Biome> OLD_GROWTH_BEECH_FOREST = register("old_growth_beech_forest");
    public static final RegistryKey<Biome> MAPLE_GROVE = register("maple_grove");
    public static final RegistryKey<Biome> MARSH = register("marsh");
    public static final RegistryKey<Biome> OLD_GROWTH_FOREST = register("old_growth_forest");
    public static final RegistryKey<Biome> LUKEWARM_RIVER = register("lukewarm_river");
    public static final RegistryKey<Biome> SPARSE_DARK_FOREST = register("sparse_dark_forest");
    public static final RegistryKey<Biome> SNOWY_THICKET = register("snowy_thicket");
    public static final RegistryKey<Biome> SNOWY_HILLS = register("snowy_hills");
    public static final RegistryKey<Biome> SNOWY_OLD_GROWTH_PINE_TAIGA = register("snowy_old_growth_pine_taiga");
    public static final RegistryKey<Biome> SNOWY_OLD_GROWTH_SPRUCE_TAIGA = register("snowy_old_growth_spruce_taiga");
    public static final RegistryKey<Biome> WARM_RIVER = register("warm_river");
    public static final RegistryKey<Biome> CONIFEROUS_FOREST = register("coniferous_forest");
    public static final RegistryKey<Biome> RAINFOREST = register("rainforest");
    public static final RegistryKey<Biome> ADANSONIA_SAVANNA = register("adansonia_savanna");
    public static final RegistryKey<Biome> ADANSONIA_SAVANNA_PLATEAU = register("adansonia_savanna_plateau");
    public static final RegistryKey<Biome> FADED_DARK_FOREST = register("faded_dark_forest");
    public static final RegistryKey<Biome> MUSHROOM_SHORE = register("mushroom_shore");
    public static final RegistryKey<Biome> CAVERNS = register("caverns");
    public static final RegistryKey<Biome> COLD_RIVER = register("cold_river");
    public static final RegistryKey<Biome> DEEP_DARK_PERIMETER = register("deep_dark_perimeter");

    private static RegistryKey<Biome> register(String name) {
        return RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WorldRemoulded.MOD_ID, name));
    }
}
