package astro.treeandgeo.world.tree;

import astro.treeandgeo.TreeAndGeo;
import astro.treeandgeo.mixin.FoliagePlacerTypeInvoker;
import net.minecraft.world.gen.foliage.FoliagePlacerType;

public class TAGFoliagePlacerTypes {
    public static final FoliagePlacerType<?> MEGA_SPRUCE_FOLIAGE_PLACER = FoliagePlacerTypeInvoker.callRegister(TreeAndGeo.MOD_ID + ":mega_spruce_foliage_placer",
            MegaSpruceFoliagePlacer.CODEC);

    public static void registerFoliagePlacerTypes() {
        TreeAndGeo.LOGGER.info("Registering Foliage Placers for " + TreeAndGeo.MOD_ID);
    }
}
