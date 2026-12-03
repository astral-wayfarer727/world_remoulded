package astro.treeandgeo.datagen;

import astro.treeandgeo.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class TAGLootTablesProvider extends FabricBlockLootTableProvider {
    protected TAGLootTablesProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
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
        addDrop(ModBlocks.MAPLE_SIGN);
        addDrop(ModBlocks.MAPLE_HANGING_SIGN);
        addDrop(ModBlocks.MAPLE_SHELF);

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
        addDrop(ModBlocks.BEECH_SIGN);
        addDrop(ModBlocks.BEECH_HANGING_SIGN);
        addDrop(ModBlocks.BEECH_SHELF);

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
        addDrop(ModBlocks.MUSHROOM_SIGN);
        addDrop(ModBlocks.MUSHROOM_HANGING_SIGN);
        addDrop(ModBlocks.MUSHROOM_SHELF);

        addDrop(ModBlocks.SHORT_MYCELIUM_ROOTS, dropsWithShears(ModBlocks.SHORT_MYCELIUM_ROOTS));
        addDrop(ModBlocks.TALL_MYCELIUM_ROOTS, dropsWithShears(ModBlocks.TALL_MYCELIUM_ROOTS));

        //Pine Woodset
        addDrop(ModBlocks.PINE_LOG);
        addDrop(ModBlocks.STRIPPED_PINE_LOG);
        addDrop(ModBlocks.PINE_WOOD);
        addDrop(ModBlocks.STRIPPED_PINE_WOOD);
        addDrop(ModBlocks.PINE_SAPLING);
        addDrop(ModBlocks.POTTED_PINE_SAPLING, pottedPlantDrops(ModBlocks.PINE_SAPLING));
        addDrop(ModBlocks.PINE_PLANKS);
        addDrop(ModBlocks.PINE_STAIRS);
        addDrop(ModBlocks.PINE_SLAB, slabDrops(ModBlocks.PINE_SLAB));
        addDrop(ModBlocks.PINE_FENCE);
        addDrop(ModBlocks.PINE_FENCE_GATE);
        addDrop(ModBlocks.PINE_DOOR, doorDrops(ModBlocks.PINE_DOOR));
        addDrop(ModBlocks.PINE_TRAPDOOR);
        addDrop(ModBlocks.PINE_PRESSURE_PLATE);
        addDrop(ModBlocks.PINE_BUTTON);
        addDrop(ModBlocks.PINE_SIGN);
        addDrop(ModBlocks.PINE_HANGING_SIGN);
        addDrop(ModBlocks.PINE_SHELF);

        //Azalea Woodset
        addDrop(ModBlocks.AZALEA_LOG);
        addDrop(ModBlocks.STRIPPED_AZALEA_LOG);
        addDrop(ModBlocks.AZALEA_WOOD);
        addDrop(ModBlocks.STRIPPED_AZALEA_WOOD);
        addDrop(ModBlocks.AZALEA_PLANKS);
        addDrop(ModBlocks.AZALEA_STAIRS);
        addDrop(ModBlocks.AZALEA_SLAB, slabDrops(ModBlocks.AZALEA_SLAB));
        addDrop(ModBlocks.AZALEA_FENCE);
        addDrop(ModBlocks.AZALEA_FENCE_GATE);
        addDrop(ModBlocks.AZALEA_DOOR, doorDrops(ModBlocks.AZALEA_DOOR));
        addDrop(ModBlocks.AZALEA_TRAPDOOR);
        addDrop(ModBlocks.AZALEA_PRESSURE_PLATE);
        addDrop(ModBlocks.AZALEA_BUTTON);
        addDrop(ModBlocks.AZALEA_SIGN);
        addDrop(ModBlocks.AZALEA_HANGING_SIGN);
        addDrop(ModBlocks.AZALEA_SHELF);

        //Wood Extra
        addDrop(ModBlocks.COPPER_BEECH_SAPLING);
        addDrop(ModBlocks.POTTED_COPPER_BEECH_SAPLING, pottedPlantDrops(ModBlocks.COPPER_BEECH_SAPLING));
        addDrop(ModBlocks.OPEN_BIRCH_SAPLING);
        addDrop(ModBlocks.POTTED_OPEN_BIRCH_SAPLING, pottedPlantDrops(ModBlocks.OPEN_BIRCH_SAPLING));
        addDrop(ModBlocks.COLUMNAR_OAK_SAPLING);
        addDrop(ModBlocks.POTTED_COLUMNAR_OAK_SAPLING, pottedPlantDrops(ModBlocks.COLUMNAR_OAK_SAPLING));

        //Stone Related
        addDrop(ModBlocks.COBBLED_ANDESITE);
        addDrop(ModBlocks.COBBLED_ANDESITE_STAIRS);
        addDrop(ModBlocks.COBBLED_ANDESITE_SLAB, slabDrops(ModBlocks.COBBLED_ANDESITE_SLAB));
        addDrop(ModBlocks.COBBLED_ANDESITE_WALL);

        addDrop(ModBlocks.COBBLED_GRANITE);
        addDrop(ModBlocks.COBBLED_GRANITE_STAIRS);
        addDrop(ModBlocks.COBBLED_GRANITE_SLAB, slabDrops(ModBlocks.COBBLED_GRANITE_SLAB));
        addDrop(ModBlocks.COBBLED_GRANITE_WALL);

        addDrop(ModBlocks.COBBLED_DIORITE);
        addDrop(ModBlocks.COBBLED_DIORITE_STAIRS);
        addDrop(ModBlocks.COBBLED_DIORITE_SLAB, slabDrops(ModBlocks.COBBLED_DIORITE_SLAB));
        addDrop(ModBlocks.COBBLED_DIORITE_WALL);

        addDrop(ModBlocks.ANDESITE_BRICKS);
        addDrop(ModBlocks.ANDESITE_BRICK_STAIRS);
        addDrop(ModBlocks.ANDESITE_BRICK_SLAB, slabDrops(ModBlocks.ANDESITE_BRICK_SLAB));
        addDrop(ModBlocks.ANDESITE_BRICK_WALL);

        addDrop(ModBlocks.GRANITE_BRICKS);
        addDrop(ModBlocks.GRANITE_BRICK_STAIRS);
        addDrop(ModBlocks.GRANITE_BRICK_SLAB, slabDrops(ModBlocks.GRANITE_BRICK_SLAB));
        addDrop(ModBlocks.GRANITE_BRICK_WALL);

        addDrop(ModBlocks.DIORITE_BRICKS);
        addDrop(ModBlocks.DIORITE_BRICK_STAIRS);
        addDrop(ModBlocks.DIORITE_BRICK_SLAB, slabDrops(ModBlocks.DIORITE_BRICK_SLAB));
        addDrop(ModBlocks.DIORITE_BRICK_WALL);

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
