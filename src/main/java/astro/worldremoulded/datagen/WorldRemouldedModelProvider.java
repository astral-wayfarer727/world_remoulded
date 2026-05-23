package astro.worldremoulded.datagen;

import astro.worldremoulded.blocks.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;

public class WorldRemouldedModelProvider extends FabricModelProvider {
    public WorldRemouldedModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //Alternate Cobblestone
        BlockStateModelGenerator.BlockTexturePool cobbledGranitePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_GRANITE);
        cobbledGranitePool.stairs(ModBlocks.COBBLED_GRANITE_STAIRS);
        cobbledGranitePool.slab(ModBlocks.COBBLED_GRANITE_SLAB);
        cobbledGranitePool.wall(ModBlocks.COBBLED_GRANITE_WALL);

        BlockStateModelGenerator.BlockTexturePool cobbledDioritePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_DIORITE);
        cobbledDioritePool.stairs(ModBlocks.COBBLED_DIORITE_STAIRS);
        cobbledDioritePool.slab(ModBlocks.COBBLED_DIORITE_SLAB);
        cobbledDioritePool.wall(ModBlocks.COBBLED_DIORITE_WALL);

        BlockStateModelGenerator.BlockTexturePool cobbledAndesitePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_ANDESITE);
        cobbledAndesitePool.stairs(ModBlocks.COBBLED_ANDESITE_STAIRS);
        cobbledAndesitePool.slab(ModBlocks.COBBLED_ANDESITE_SLAB);
        cobbledAndesitePool.wall(ModBlocks.COBBLED_ANDESITE_WALL);


        //Alternate Stone Bricks
        BlockStateModelGenerator.BlockTexturePool graniteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.GRANITE_BRICKS);
        graniteBrickPool.stairs(ModBlocks.GRANITE_BRICK_STAIRS);
        graniteBrickPool.slab(ModBlocks.GRANITE_BRICK_SLAB);
        graniteBrickPool.wall(ModBlocks.GRANITE_BRICK_WALL);

        BlockStateModelGenerator.BlockTexturePool dioriteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.DIORITE_BRICKS);
        dioriteBrickPool.stairs(ModBlocks.DIORITE_BRICK_STAIRS);
        dioriteBrickPool.slab(ModBlocks.DIORITE_BRICK_SLAB);
        dioriteBrickPool.wall(ModBlocks.DIORITE_BRICK_WALL);

        BlockStateModelGenerator.BlockTexturePool andesiteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.ANDESITE_BRICKS);
        andesiteBrickPool.stairs(ModBlocks.ANDESITE_BRICK_STAIRS);
        andesiteBrickPool.slab(ModBlocks.ANDESITE_BRICK_SLAB);
        andesiteBrickPool.wall(ModBlocks.ANDESITE_BRICK_WALL);


        //Snow and Ice related blocks
        BlockStateModelGenerator.BlockTexturePool packedSnowPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.PACKED_SNOW);
        packedSnowPool.stairs(ModBlocks.PACKED_SNOW_STAIRS);
        packedSnowPool.slab(ModBlocks.PACKED_SNOW_SLAB);
        packedSnowPool.wall(ModBlocks.PACKED_SNOW_WALL);

        BlockStateModelGenerator.BlockTexturePool packedIcePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CUT_PACKED_ICE);
        packedIcePool.stairs(ModBlocks.CUT_PACKED_ICE_STAIRS);
        packedIcePool.slab(ModBlocks.CUT_PACKED_ICE_SLAB);
        packedIcePool.wall(ModBlocks.CUT_PACKED_ICE_WALL);

        BlockStateModelGenerator.BlockTexturePool blueIcePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CUT_BLUE_ICE);
        blueIcePool.stairs(ModBlocks.CUT_BLUE_ICE_STAIRS);
        blueIcePool.slab(ModBlocks.CUT_BLUE_ICE_SLAB);
        blueIcePool.wall(ModBlocks.CUT_BLUE_ICE_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

    }
}
