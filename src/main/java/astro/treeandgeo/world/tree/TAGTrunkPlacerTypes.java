package astro.treeandgeo.world.tree;

import astro.treeandgeo.TreeAndGeo;
import astro.treeandgeo.mixin.TrunkPlacerTypeInvoker;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

public class TAGTrunkPlacerTypes {
    public static final TrunkPlacerType<?> NEW_JUNGLE_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":new_jungle_trunk_placer",
            NewJungleTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> FANCY_JUNGLE_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":fancy_jungle_trunk_placer",
            FancyJungleTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> FANCY_BIRCH_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":fancy_birch_trunk_placer",
            FancyBirchTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> FANCY_ACACIA_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":fancy_acacia_trunk_placer",
            FancyAcaciaTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> BAOBAB_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":baobab_trunk_placer",
            BaobabTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> MEGA_OAK_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":mega_oak_trunk_placer",
            MegaOakTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> CREAKING_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":creaking_trunk_placer",
            CreakingTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> FORKIER_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":forkier_trunk_placer",
            ForkierTrunkPlacer.CODEC);

    public static void registerTrunkPlacerTypes() {
        TreeAndGeo.LOGGER.info("Registering Trunk Placers for " + TreeAndGeo.MOD_ID);
    }
}
