package astro.treeandgeo.datagen;

import astro.treeandgeo.world.TAGConfiguredFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class TreeAndGeoDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(TreeAndGeoModelProvider::new);
        pack.addProvider(TAGLootTablesProvider::new);
        pack.addProvider(TAGWorldGenerator::new);
        pack.addProvider(TAGBlockTagProvider::new);
        pack.addProvider(TAGItemTagProvider::new);
    }

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, TAGConfiguredFeatures::bootstrap);
    }
}
