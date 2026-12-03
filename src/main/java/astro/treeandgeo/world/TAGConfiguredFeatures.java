package astro.treeandgeo.world;

import astro.treeandgeo.TreeAndGeo;
import astro.treeandgeo.blocks.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.CherryFoliagePlacer;
import net.minecraft.world.gen.foliage.SpruceFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.treedecorator.AttachedToLeavesTreeDecorator;
import net.minecraft.world.gen.trunk.CherryTrunkPlacer;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

import static net.minecraft.util.math.Direction.DOWN;

public class TAGConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE = registerKey("maple");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DARK_MAPLE = registerKey("dark_maple");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BEECH = registerKey("beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SUPER_BEECH = registerKey("super_beech");

    public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_OAK = registerKey("mega_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> COLUMNAR_OAK = registerKey("columnar_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_ACACIA = registerKey("fancy_acacia");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_JUNGLE_TREE = registerKey("fancy_jungle_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_CHERRY_TREE = registerKey("small_cherry_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BAOBAB = registerKey("baobab");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BEACH_JUNGLE = registerKey("small_beach_jungle");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MANGROVE_JUNGLE_TREE = registerKey("mangrove_jungle_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> OPEN_BEECH = registerKey("open_beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> OPEN_BIRCH = registerKey("open_birch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROUND_BIRCH = registerKey("round_birch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROUND_BEECH = registerKey("round_beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SAVANNA_OAK = registerKey("savanna_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_DARK_OAK = registerKey("small_dark_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_PALE_OAK_BONEMEAL = registerKey("small_pale_oak_bonemeal");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WEAK_OAK_BONEMEAL = registerKey("weak_oak_bonemeal");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_SPRUCE_BONEMEAL = registerKey("mega_spruce_bonemeal");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_PINE_BONEMEAL = registerKey("mega_pine_bonemeal");

    public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_OAK_BEE = registerKey("flower_oak_bee");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_FLOWER_OAK_BEE = registerKey("fancy_flower_oak_bee");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(TreeAndGeo.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key,new ConfiguredFeature<>(feature, configuration));
    }
}