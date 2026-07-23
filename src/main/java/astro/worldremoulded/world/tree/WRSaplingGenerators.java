package astro.worldremoulded.world.tree;

import astro.worldremoulded.WorldRemoulded;
import astro.worldremoulded.world.WRConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class WRSaplingGenerators {
    public static final SaplingGenerator MAPLE = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":maple",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.MAPLE_KEY),
            Optional.of(WRConfiguredFeatures.RARE_MAPLE_KEY),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator BEECH = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.BEECH_KEY),
            Optional.of(WRConfiguredFeatures.SUPER_BEECH_KEY),
            Optional.empty(),
            Optional.empty()
    );
}
