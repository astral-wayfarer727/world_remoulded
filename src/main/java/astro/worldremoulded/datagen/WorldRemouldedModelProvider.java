package astro.worldremoulded.datagen;

import astro.worldremoulded.blocks.ModBlocks;
import astro.worldremoulded.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Blocks;
import net.minecraft.client.data.*;
import net.minecraft.client.render.model.json.WeightedVariant;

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
        BlockStateModelGenerator.BlockTexturePool mossyCobbledGranitePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_COBBLED_GRANITE);
        mossyCobbledGranitePool.stairs(ModBlocks.MOSSY_COBBLED_GRANITE_STAIRS);
        mossyCobbledGranitePool.slab(ModBlocks.MOSSY_COBBLED_GRANITE_SLAB);
        mossyCobbledGranitePool.wall(ModBlocks.MOSSY_COBBLED_GRANITE_WALL);

        BlockStateModelGenerator.BlockTexturePool cobbledDioritePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_DIORITE);
        cobbledDioritePool.stairs(ModBlocks.COBBLED_DIORITE_STAIRS);
        cobbledDioritePool.slab(ModBlocks.COBBLED_DIORITE_SLAB);
        cobbledDioritePool.wall(ModBlocks.COBBLED_DIORITE_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyCobbledDioritePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_COBBLED_DIORITE);
        mossyCobbledDioritePool.stairs(ModBlocks.MOSSY_COBBLED_DIORITE_STAIRS);
        mossyCobbledDioritePool.slab(ModBlocks.MOSSY_COBBLED_DIORITE_SLAB);
        mossyCobbledDioritePool.wall(ModBlocks.MOSSY_COBBLED_DIORITE_WALL);

        BlockStateModelGenerator.BlockTexturePool cobbledAndesitePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_ANDESITE);
        cobbledAndesitePool.stairs(ModBlocks.COBBLED_ANDESITE_STAIRS);
        cobbledAndesitePool.slab(ModBlocks.COBBLED_ANDESITE_SLAB);
        cobbledAndesitePool.wall(ModBlocks.COBBLED_ANDESITE_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyCobbledAndesitePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_COBBLED_ANDESITE);
        mossyCobbledAndesitePool.stairs(ModBlocks.MOSSY_COBBLED_ANDESITE_STAIRS);
        mossyCobbledAndesitePool.slab(ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB);
        mossyCobbledAndesitePool.wall(ModBlocks.MOSSY_COBBLED_ANDESITE_WALL);

        BlockStateModelGenerator.BlockTexturePool cobbledTuffPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.COBBLED_TUFF);
        cobbledTuffPool.stairs(ModBlocks.COBBLED_TUFF_STAIRS);
        cobbledTuffPool.slab(ModBlocks.COBBLED_TUFF_SLAB);
        cobbledTuffPool.wall(ModBlocks.COBBLED_TUFF_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyCobbledTuffPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_COBBLED_TUFF);
        mossyCobbledTuffPool.stairs(ModBlocks.MOSSY_COBBLED_TUFF_STAIRS);
        mossyCobbledTuffPool.slab(ModBlocks.MOSSY_COBBLED_TUFF_SLAB);
        mossyCobbledTuffPool.wall(ModBlocks.MOSSY_COBBLED_TUFF_WALL);


        //Alternate Stone Bricks
        BlockStateModelGenerator.BlockTexturePool graniteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.GRANITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRACKED_GRANITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_GRANITE_BRICKS);
        graniteBrickPool.stairs(ModBlocks.GRANITE_BRICK_STAIRS);
        graniteBrickPool.slab(ModBlocks.GRANITE_BRICK_SLAB);
        graniteBrickPool.wall(ModBlocks.GRANITE_BRICK_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyGraniteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_GRANITE_BRICKS);
        mossyGraniteBrickPool.stairs(ModBlocks.MOSSY_GRANITE_BRICK_STAIRS);
        mossyGraniteBrickPool.slab(ModBlocks.MOSSY_GRANITE_BRICK_SLAB);
        mossyGraniteBrickPool.wall(ModBlocks.MOSSY_GRANITE_BRICK_WALL);

        BlockStateModelGenerator.BlockTexturePool dioriteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.DIORITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRACKED_DIORITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_DIORITE_BRICKS);
        dioriteBrickPool.stairs(ModBlocks.DIORITE_BRICK_STAIRS);
        dioriteBrickPool.slab(ModBlocks.DIORITE_BRICK_SLAB);
        dioriteBrickPool.wall(ModBlocks.DIORITE_BRICK_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyDioriteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_DIORITE_BRICKS);
        mossyDioriteBrickPool.stairs(ModBlocks.MOSSY_DIORITE_BRICK_STAIRS);
        mossyDioriteBrickPool.slab(ModBlocks.MOSSY_DIORITE_BRICK_SLAB);
        mossyDioriteBrickPool.wall(ModBlocks.MOSSY_DIORITE_BRICK_WALL);

        BlockStateModelGenerator.BlockTexturePool andesiteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.ANDESITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRACKED_ANDESITE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_ANDESITE_BRICKS);
        andesiteBrickPool.stairs(ModBlocks.ANDESITE_BRICK_STAIRS);
        andesiteBrickPool.slab(ModBlocks.ANDESITE_BRICK_SLAB);
        andesiteBrickPool.wall(ModBlocks.ANDESITE_BRICK_WALL);
        BlockStateModelGenerator.BlockTexturePool mossyAndesiteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MOSSY_ANDESITE_BRICKS);
        mossyAndesiteBrickPool.stairs(ModBlocks.MOSSY_ANDESITE_BRICK_STAIRS);
        mossyAndesiteBrickPool.slab(ModBlocks.MOSSY_ANDESITE_BRICK_SLAB);
        mossyAndesiteBrickPool.wall(ModBlocks.MOSSY_ANDESITE_BRICK_WALL);

        BlockStateModelGenerator.BlockTexturePool smoothStoneExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.SMOOTH_STONE);
        smoothStoneExtrasPool.stairs(ModBlocks.SMOOTH_STONE_STAIRS);
        smoothStoneExtrasPool.wall(ModBlocks.SMOOTH_STONE_WALL);

        BlockStateModelGenerator.BlockTexturePool stoneExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.STONE);
        stoneExtrasPool.wall(ModBlocks.STONE_WALL);

        BlockStateModelGenerator.BlockTexturePool polishedGraniteExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.POLISHED_GRANITE);
        polishedGraniteExtrasPool.wall(ModBlocks.POLISHED_GRANITE_WALL);
        BlockStateModelGenerator.BlockTexturePool polishedAndesiteExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.POLISHED_ANDESITE);
        polishedAndesiteExtrasPool.wall(ModBlocks.POLISHED_ANDESITE_WALL);
        BlockStateModelGenerator.BlockTexturePool polishedDioriteExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.POLISHED_DIORITE);
        polishedDioriteExtrasPool.wall(ModBlocks.POLISHED_DIORITE_WALL);

        //Maple Woodset
        blockStateModelGenerator.createLogTexturePool(ModBlocks.MAPLE_LOG).log(ModBlocks.MAPLE_LOG).wood(ModBlocks.MAPLE_WOOD);
        blockStateModelGenerator.createLogTexturePool(ModBlocks.STRIPPED_MAPLE_LOG).log(ModBlocks.STRIPPED_MAPLE_LOG).wood(ModBlocks.STRIPPED_MAPLE_WOOD);

        blockStateModelGenerator.registerSingleton(ModBlocks.MAPLE_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerSingleton(ModBlocks.DARK_MAPLE_LEAVES, TexturedModel.LEAVES);

        BlockStateModelGenerator.BlockTexturePool maplePlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MAPLE_PLANKS);
        maplePlankPool.stairs(ModBlocks.MAPLE_STAIRS);
        maplePlankPool.slab(ModBlocks.MAPLE_SLAB);
        maplePlankPool.fence(ModBlocks.MAPLE_FENCE);
        maplePlankPool.fenceGate(ModBlocks.MAPLE_FENCE_GATE);
        maplePlankPool.pressurePlate(ModBlocks.MAPLE_PRESSURE_PLATE);
        maplePlankPool.button(ModBlocks.MAPLE_BUTTON);
        blockStateModelGenerator.registerDoor(ModBlocks.MAPLE_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.MAPLE_TRAPDOOR);


        //Beech Woodset
        blockStateModelGenerator.createLogTexturePool(ModBlocks.BEECH_LOG).log(ModBlocks.BEECH_LOG).wood(ModBlocks.BEECH_WOOD);
        blockStateModelGenerator.createLogTexturePool(ModBlocks.STRIPPED_BEECH_LOG).log(ModBlocks.STRIPPED_BEECH_LOG).wood(ModBlocks.STRIPPED_BEECH_WOOD);

        blockStateModelGenerator.registerSingleton(ModBlocks.BEECH_LEAVES, TexturedModel.LEAVES);

        BlockStateModelGenerator.BlockTexturePool beechPlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.BEECH_PLANKS);
        beechPlankPool.stairs(ModBlocks.BEECH_STAIRS);
        beechPlankPool.slab(ModBlocks.BEECH_SLAB);
        beechPlankPool.fence(ModBlocks.BEECH_FENCE);
        beechPlankPool.fenceGate(ModBlocks.BEECH_FENCE_GATE);
        beechPlankPool.pressurePlate(ModBlocks.BEECH_PRESSURE_PLATE);
        beechPlankPool.button(ModBlocks.BEECH_BUTTON);
        blockStateModelGenerator.registerDoor(ModBlocks.BEECH_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.BEECH_TRAPDOOR);


        //Wood Extra
        blockStateModelGenerator.registerSingleton(ModBlocks.COLUMNAR_OAK_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerTintedBlockAndItem(ModBlocks.OPEN_BIRCH_LEAVES, TexturedModel.LEAVES, -12012264);
        blockStateModelGenerator.registerSingleton(ModBlocks.COPPER_BEECH_LEAVES, TexturedModel.LEAVES);


        //Mushroom Woodset
        BlockStateModelGenerator.BlockTexturePool mushroomPlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MUSHROOM_PLANKS);
        mushroomPlankPool.stairs(ModBlocks.MUSHROOM_STAIRS);
        mushroomPlankPool.slab(ModBlocks.MUSHROOM_SLAB);
        mushroomPlankPool.pressurePlate(ModBlocks.MUSHROOM_PRESSURE_PLATE);
        mushroomPlankPool.button(ModBlocks.MUSHROOM_BUTTON);
        BlockStateModelGenerator.BlockTexturePool mushroomMosaicPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MUSHROOM_MOSAIC);
        mushroomMosaicPool.stairs(ModBlocks.MUSHROOM_MOSAIC_STAIRS);
        mushroomMosaicPool.slab(ModBlocks.MUSHROOM_MOSAIC_SLAB);
        blockStateModelGenerator.registerDoor(ModBlocks.MUSHROOM_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.MUSHROOM_TRAPDOOR);

        blockStateModelGenerator.registerTintableCross(ModBlocks.SHORT_MYCELIUM_ROOTS, BlockStateModelGenerator.CrossType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.TALL_MYCELIUM_ROOTS, BlockStateModelGenerator.CrossType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.CANOPY_MUSIC_DISC, Models.GENERATED);
    }
}
