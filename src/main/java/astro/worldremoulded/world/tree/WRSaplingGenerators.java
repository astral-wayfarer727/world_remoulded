package astro.worldremoulded.world.tree;

import astro.worldremoulded.WorldRemoulded;
import astro.worldremoulded.world.WRConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;

import java.util.Optional;

public class WRSaplingGenerators {
    // New Woodsets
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

    // Tree Variants
    public static final SaplingGenerator COLUMNAR_OAK = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":columnar_oak",
            0.0F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.COLUMNAR_OAK),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator OPEN_BIRCH = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":open_birch",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.ROUND_BIRCH),
            Optional.of(WRConfiguredFeatures.OPEN_BIRCH),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator COPPER_BEECH = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":copper_beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.ROUND_BEECH),
            Optional.of(WRConfiguredFeatures.OPEN_BEECH),
            Optional.empty(),
            Optional.empty()
    );

    // Dark and Pale Oak Overwrite
    public static final SaplingGenerator NEW_DARK_OAK = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":new_dark_oak",
            0.01F,
            Optional.of(TreeConfiguredFeatures.DARK_OAK),
            Optional.of(TreeConfiguredFeatures.PALE_OAK),
            Optional.of(WRConfiguredFeatures.SMALL_DARK_OAK),
            Optional.of(WRConfiguredFeatures.SMALL_PALE_OAK),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_PALE_OAK = new SaplingGenerator(
            WorldRemoulded.MOD_ID + ":new_pale_oak",
            0.0F,
            Optional.of(TreeConfiguredFeatures.PALE_OAK),
            Optional.empty(),
            Optional.of(WRConfiguredFeatures.SMALL_PALE_OAK),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
}
