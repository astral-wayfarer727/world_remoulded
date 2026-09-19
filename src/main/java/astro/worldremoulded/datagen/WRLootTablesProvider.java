package astro.worldremoulded.datagen;

import astro.worldremoulded.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class WRLootTablesProvider extends FabricBlockLootTableProvider {
    protected WRLootTablesProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        //Nostalgic Rare Roses
        addDrop(ModBlocks.RED_ROSE);
        addDrop(ModBlocks.ORANGE_ROSE);
        addDrop(ModBlocks.LIME_ROSE);
        addDrop(ModBlocks.LIGHT_BLUE_ROSE);
        addDrop(ModBlocks.PURPLE_ROSE);
        addDrop(ModBlocks.PINK_ROSE);
        addDrop(ModBlocks.WHITE_ROSE);

        addDrop(ModBlocks.POTTED_RED_ROSE, pottedPlantDrops(ModBlocks.RED_ROSE));
        addDrop(ModBlocks.POTTED_ORANGE_ROSE, pottedPlantDrops(ModBlocks.ORANGE_ROSE));
        addDrop(ModBlocks.POTTED_LIME_ROSE, pottedPlantDrops(ModBlocks.LIME_ROSE));
        addDrop(ModBlocks.POTTED_LIGHT_BLUE_ROSE, pottedPlantDrops(ModBlocks.LIGHT_BLUE_ROSE));
        addDrop(ModBlocks.POTTED_PURPLE_ROSE, pottedPlantDrops(ModBlocks.PURPLE_ROSE));
        addDrop(ModBlocks.POTTED_PINK_ROSE, pottedPlantDrops(ModBlocks.PINK_ROSE));
        addDrop(ModBlocks.POTTED_WHITE_ROSE, pottedPlantDrops(ModBlocks.WHITE_ROSE));

        //Maple Woodset
        addDrop(ModBlocks.MAPLE_LOG);
        addDrop(ModBlocks.STRIPPED_MAPLE_LOG);
        addDrop(ModBlocks.MAPLE_WOOD);
        addDrop(ModBlocks.STRIPPED_MAPLE_WOOD);
        addDrop(ModBlocks.MAPLE_SAPLING);
        addDrop(ModBlocks.POTTED_MAPLE_SAPLING, pottedPlantDrops(ModBlocks.MAPLE_SAPLING));
        addDrop(ModBlocks.MAPLE_PLANKS);
        addDrop(ModBlocks.MAPLE_STAIRS);
        addDrop(ModBlocks.MAPLE_SLAB, slabDrops(ModBlocks.MAPLE_SLAB));
        addDrop(ModBlocks.MAPLE_FENCE);
        addDrop(ModBlocks.MAPLE_FENCE_GATE);
        addDrop(ModBlocks.MAPLE_DOOR, doorDrops(ModBlocks.MAPLE_DOOR));
        addDrop(ModBlocks.MAPLE_TRAPDOOR);
        addDrop(ModBlocks.MAPLE_PRESSURE_PLATE);
        addDrop(ModBlocks.MAPLE_BUTTON);

        //Beech Woodset
        addDrop(ModBlocks.BEECH_LOG);
        addDrop(ModBlocks.STRIPPED_BEECH_LOG);
        addDrop(ModBlocks.BEECH_WOOD);
        addDrop(ModBlocks.STRIPPED_BEECH_WOOD);
        addDrop(ModBlocks.BEECH_SAPLING);
        addDrop(ModBlocks.POTTED_BEECH_SAPLING, pottedPlantDrops(ModBlocks.BEECH_SAPLING));
        addDrop(ModBlocks.BEECH_PLANKS);
        addDrop(ModBlocks.BEECH_STAIRS);
        addDrop(ModBlocks.BEECH_SLAB, slabDrops(ModBlocks.BEECH_SLAB));
        addDrop(ModBlocks.BEECH_FENCE);
        addDrop(ModBlocks.BEECH_FENCE_GATE);
        addDrop(ModBlocks.BEECH_DOOR, doorDrops(ModBlocks.BEECH_DOOR));
        addDrop(ModBlocks.BEECH_TRAPDOOR);
        addDrop(ModBlocks.BEECH_PRESSURE_PLATE);
        addDrop(ModBlocks.BEECH_BUTTON);

        //Mushroom Woodset
        addDrop(ModBlocks.MUSHROOM_PLANKS);
        addDrop(ModBlocks.MUSHROOM_STAIRS);
        addDrop(ModBlocks.MUSHROOM_SLAB, slabDrops(ModBlocks.MUSHROOM_SLAB));
        addDrop(ModBlocks.MUSHROOM_MOSAIC);
        addDrop(ModBlocks.MUSHROOM_MOSAIC_STAIRS);
        addDrop(ModBlocks.MUSHROOM_MOSAIC_SLAB, slabDrops(ModBlocks.MUSHROOM_MOSAIC_SLAB));
        addDrop(ModBlocks.MUSHROOM_FENCE);
        addDrop(ModBlocks.MUSHROOM_FENCE_GATE);
        addDrop(ModBlocks.MUSHROOM_DOOR, doorDrops(ModBlocks.MUSHROOM_DOOR));
        addDrop(ModBlocks.MUSHROOM_TRAPDOOR);
        addDrop(ModBlocks.MUSHROOM_PRESSURE_PLATE);
        addDrop(ModBlocks.MUSHROOM_BUTTON);

        addDrop(ModBlocks.SHORT_MYCELIUM_ROOTS, dropsWithShears(ModBlocks.SHORT_MYCELIUM_ROOTS));
        addDrop(ModBlocks.TALL_MYCELIUM_ROOTS, dropsWithShears(ModBlocks.TALL_MYCELIUM_ROOTS));

        //Wood Extra
        addDrop(ModBlocks.COPPER_BEECH_SAPLING);
        addDrop(ModBlocks.POTTED_COPPER_BEECH_SAPLING, pottedPlantDrops(ModBlocks.COPPER_BEECH_SAPLING));
        addDrop(ModBlocks.OPEN_BIRCH_SAPLING);
        addDrop(ModBlocks.POTTED_OPEN_BIRCH_SAPLING, pottedPlantDrops(ModBlocks.OPEN_BIRCH_SAPLING));
        addDrop(ModBlocks.COLUMNAR_OAK_SAPLING);
        addDrop(ModBlocks.POTTED_COLUMNAR_OAK_SAPLING, pottedPlantDrops(ModBlocks.COLUMNAR_OAK_SAPLING));

        //Stone Related
        addDrop(ModBlocks.MOSSY_COBBLED_ANDESITE);
        addDrop(ModBlocks.MOSSY_COBBLED_ANDESITE_STAIRS);
        addDrop(ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB, slabDrops(ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB));
        addDrop(ModBlocks.MOSSY_COBBLED_ANDESITE_WALL);

        addDrop(ModBlocks.MOSSY_COBBLED_GRANITE);
        addDrop(ModBlocks.MOSSY_COBBLED_GRANITE_STAIRS);
        addDrop(ModBlocks.MOSSY_COBBLED_GRANITE_SLAB, slabDrops(ModBlocks.MOSSY_COBBLED_GRANITE_SLAB));
        addDrop(ModBlocks.MOSSY_COBBLED_GRANITE_WALL);

        addDrop(ModBlocks.MOSSY_COBBLED_DIORITE);
        addDrop(ModBlocks.MOSSY_COBBLED_DIORITE_STAIRS);
        addDrop(ModBlocks.MOSSY_COBBLED_DIORITE_SLAB, slabDrops(ModBlocks.MOSSY_COBBLED_DIORITE_SLAB));
        addDrop(ModBlocks.MOSSY_COBBLED_DIORITE_WALL);

        addDrop(ModBlocks.MOSSY_ANDESITE_BRICKS);
        addDrop(ModBlocks.MOSSY_ANDESITE_BRICK_STAIRS);
        addDrop(ModBlocks.MOSSY_ANDESITE_BRICK_SLAB, slabDrops(ModBlocks.MOSSY_ANDESITE_BRICK_SLAB));
        addDrop(ModBlocks.MOSSY_ANDESITE_BRICK_WALL);

        addDrop(ModBlocks.MOSSY_GRANITE_BRICKS);
        addDrop(ModBlocks.MOSSY_GRANITE_BRICK_STAIRS);
        addDrop(ModBlocks.MOSSY_GRANITE_BRICK_SLAB, slabDrops(ModBlocks.MOSSY_GRANITE_BRICK_SLAB));
        addDrop(ModBlocks.MOSSY_GRANITE_BRICK_WALL);

        addDrop(ModBlocks.MOSSY_DIORITE_BRICKS);
        addDrop(ModBlocks.MOSSY_DIORITE_BRICK_STAIRS);
        addDrop(ModBlocks.MOSSY_DIORITE_BRICK_SLAB, slabDrops(ModBlocks.MOSSY_DIORITE_BRICK_SLAB));
        addDrop(ModBlocks.MOSSY_DIORITE_BRICK_WALL);

        addDrop(ModBlocks.CRACKED_DIORITE_BRICKS);
        addDrop(ModBlocks.CRACKED_GRANITE_BRICKS);
        addDrop(ModBlocks.CRACKED_ANDESITE_BRICKS);
        addDrop(ModBlocks.CHISELED_DIORITE_BRICKS);
        addDrop(ModBlocks.CHISELED_GRANITE_BRICKS);
        addDrop(ModBlocks.CHISELED_ANDESITE_BRICKS);

        addDrop(ModBlocks.COBBLED_TUFF);
        addDrop(ModBlocks.COBBLED_TUFF_STAIRS);
        addDrop(ModBlocks.COBBLED_TUFF_SLAB, slabDrops(ModBlocks.COBBLED_TUFF_SLAB));
        addDrop(ModBlocks.COBBLED_TUFF_WALL);
        addDrop(ModBlocks.MOSSY_COBBLED_TUFF);
        addDrop(ModBlocks.MOSSY_COBBLED_TUFF_STAIRS);
        addDrop(ModBlocks.MOSSY_COBBLED_TUFF_SLAB, slabDrops(ModBlocks.MOSSY_COBBLED_TUFF_SLAB));
        addDrop(ModBlocks.MOSSY_COBBLED_TUFF_WALL);

        addDrop(ModBlocks.STONE_WALL);
        addDrop(ModBlocks.SMOOTH_STONE_WALL);
        addDrop(ModBlocks.SMOOTH_STONE_STAIRS);
    }
}
