package astro.treeandgeo.world.tree;

import astro.treeandgeo.TreeAndGeo;
import astro.treeandgeo.world.TAGConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;

import java.util.Optional;

public class TAGSaplingGenerators {
    // New Woodsets
    public static final SaplingGenerator MAPLE = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":maple",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TAGConfiguredFeatures.MAPLE),
            Optional.of(TAGConfiguredFeatures.DARK_MAPLE),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator BEECH = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TAGConfiguredFeatures.BEECH),
            Optional.of(TAGConfiguredFeatures.SUPER_BEECH),
            Optional.empty(),
            Optional.empty()
    );

    // Tree Variants
    public static final SaplingGenerator COLUMNAR_OAK = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":columnar_oak",
            0.0F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TAGConfiguredFeatures.COLUMNAR_OAK),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator OPEN_BIRCH = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":open_birch",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TAGConfiguredFeatures.ROUND_BIRCH),
            Optional.of(TAGConfiguredFeatures.OPEN_BIRCH),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator COPPER_BEECH = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":copper_beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TAGConfiguredFeatures.ROUND_BEECH),
            Optional.of(TAGConfiguredFeatures.OPEN_BEECH),
            Optional.empty(),
            Optional.empty()
    );

    // Vanilla Tree Overwrite
    public static final SaplingGenerator NEW_DARK_OAK = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_dark_oak",
            0.01F,
            Optional.of(TreeConfiguredFeatures.DARK_OAK),
            Optional.of(TreeConfiguredFeatures.PALE_OAK_BONEMEAL),
            Optional.of(TAGConfiguredFeatures.SMALL_DARK_OAK),
            Optional.of(TAGConfiguredFeatures.SMALL_PALE_OAK_BONEMEAL),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_PALE_OAK = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_pale_oak",
            0.01F,
            Optional.of(TreeConfiguredFeatures.PALE_OAK_BONEMEAL),
            Optional.of(TreeConfiguredFeatures.PALE_OAK_CREAKING),
            Optional.of(TAGConfiguredFeatures.SMALL_PALE_OAK_BONEMEAL),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_ACACIA = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_acacia",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.ACACIA),
            Optional.of(TAGConfiguredFeatures.FANCY_ACACIA),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_JUNGLE = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_jungle",
            0.1F,
            Optional.of(TreeConfiguredFeatures.MEGA_JUNGLE_TREE),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.JUNGLE_TREE),
            Optional.of(TAGConfiguredFeatures.FANCY_JUNGLE_TREE),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_CHERRY = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_cherry",
            0.5F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.CHERRY),
            Optional.of(TAGConfiguredFeatures.SMALL_CHERRY_TREE),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_OAK = new SaplingGenerator(
            TreeAndGeo.MOD_ID + ":new_oak",
            0.1F,
            Optional.of(TAGConfiguredFeatures.MEGA_OAK),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.OAK),
            Optional.of(TreeConfiguredFeatures.FANCY_OAK),
            Optional.of(TAGConfiguredFeatures.FLOWER_OAK_BEE),
            Optional.of(TAGConfiguredFeatures.FANCY_FLOWER_OAK_BEE)
    );
    public static final SaplingGenerator NEW_SPRUCE = new SaplingGenerator(
            "spruce",
            0.0F,
            Optional.of(TAGConfiguredFeatures.MEGA_SPRUCE_BONEMEAL),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.SPRUCE),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator PINE = new SaplingGenerator(
            "pine",
            0.0F,
            Optional.of(TAGConfiguredFeatures.MEGA_PINE_BONEMEAL),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.PINE),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
}
