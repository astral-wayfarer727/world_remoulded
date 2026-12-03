package astro.treeandgeo.world;

import astro.treeandgeo.TreeAndGeo;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public abstract class TAGBiomeKeys {

    public static final RegistryKey<Biome> MARSH = register("marsh");
    public static final RegistryKey<Biome> BAYOU = register("bayou");
    public static final RegistryKey<Biome> OASIS = register("oasis");
    public static final RegistryKey<Biome> ADANSONIA_SAVANNA = register("adansonia_savanna");
    public static final RegistryKey<Biome> ADANSONIA_SAVANNA_PLATEAU = register("adansonia_savanna_plateau");

    private static RegistryKey<Biome> register(String name) {
        return RegistryKey.of(RegistryKeys.BIOME, Identifier.of(TreeAndGeo.MOD_ID, name));
    }
}
