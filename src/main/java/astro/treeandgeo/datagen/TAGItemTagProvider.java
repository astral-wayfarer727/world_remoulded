package astro.treeandgeo.datagen;

import astro.treeandgeo.blocks.ModBlocks;
import astro.treeandgeo.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class TAGItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public TAGItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ItemTags.LEAVES)
                .add(Item.fromBlock(ModBlocks.MAPLE_LEAVES))
                .add(Item.fromBlock(ModBlocks.DARK_MAPLE_LEAVES))
                .add(Item.fromBlock(ModBlocks.BEECH_LEAVES))
                .add(Item.fromBlock(ModBlocks.FLOWERING_OAK_LEAVES))
                .add(Item.fromBlock(ModBlocks.BLOOMING_OAK_LEAVES))
                .add(Item.fromBlock(ModBlocks.COLUMNAR_OAK_LEAVES))
                .add(Item.fromBlock(ModBlocks.OPEN_BIRCH_LEAVES))
                .add(Item.fromBlock(ModBlocks.COPPER_BEECH_LEAVES))
                .add(Item.fromBlock(ModBlocks.PINE_LEAVES));
        valueLookupBuilder(ItemTags.FENCE_GATES)
                .add(Item.fromBlock(ModBlocks.MAPLE_FENCE_GATE))
                .add(Item.fromBlock(ModBlocks.BEECH_FENCE_GATE))
                .add(Item.fromBlock(ModBlocks.PINE_FENCE_GATE))
                .add(Item.fromBlock(ModBlocks.AZALEA_FENCE_GATE))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_FENCE_GATE));
        valueLookupBuilder(ItemTags.PLANKS)
                .add(Item.fromBlock(ModBlocks.MAPLE_PLANKS))
                .add(Item.fromBlock(ModBlocks.BEECH_PLANKS))
                .add(Item.fromBlock(ModBlocks.PINE_PLANKS))
                .add(Item.fromBlock(ModBlocks.AZALEA_PLANKS))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_PLANKS));
        valueLookupBuilder(ItemTags.SAPLINGS)
                .add(Item.fromBlock(ModBlocks.BEECH_SAPLING))
                .add(Item.fromBlock(ModBlocks.COLUMNAR_OAK_SAPLING))
                .add(Item.fromBlock(ModBlocks.COPPER_BEECH_SAPLING))
                .add(Item.fromBlock(ModBlocks.MAPLE_SAPLING))
                .add(Item.fromBlock(ModBlocks.PINE_SAPLING))
                .add(Item.fromBlock(ModBlocks.OPEN_BIRCH_SAPLING));
        valueLookupBuilder(ItemTags.STAIRS)
                .add(Item.fromBlock(ModBlocks.COBBLED_GRANITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.COBBLED_DIORITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.COBBLED_ANDESITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.COBBLED_TUFF_STAIRS))
                .add(Item.fromBlock(ModBlocks.GRANITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.DIORITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.ANDESITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_GRANITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_DIORITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_ANDESITE_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_TUFF_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_GRANITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_DIORITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.MOSSY_ANDESITE_BRICK_STAIRS))
                .add(Item.fromBlock(ModBlocks.SMOOTH_STONE_STAIRS));
        valueLookupBuilder(ItemTags.SLABS)
                .add(Item.fromBlock(ModBlocks.COBBLED_GRANITE_SLAB))
                .add(Item.fromBlock(ModBlocks.COBBLED_DIORITE_SLAB))
                .add(Item.fromBlock(ModBlocks.COBBLED_ANDESITE_SLAB))
                .add(Item.fromBlock(ModBlocks.COBBLED_TUFF_SLAB))
                .add(Item.fromBlock(ModBlocks.GRANITE_BRICK_SLAB))
                .add(Item.fromBlock(ModBlocks.DIORITE_BRICK_SLAB))
                .add(Item.fromBlock(ModBlocks.ANDESITE_BRICK_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_GRANITE_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_DIORITE_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_TUFF_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_GRANITE_BRICK_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_DIORITE_BRICK_SLAB))
                .add(Item.fromBlock(ModBlocks.MOSSY_ANDESITE_BRICK_SLAB));
        valueLookupBuilder(ItemTags.WALLS)
                .add(Item.fromBlock(ModBlocks.COBBLED_GRANITE_WALL))
                .add(Item.fromBlock(ModBlocks.COBBLED_DIORITE_WALL))
                .add(Item.fromBlock(ModBlocks.COBBLED_ANDESITE_WALL))
                .add(Item.fromBlock(ModBlocks.POLISHED_GRANITE_WALL))
                .add(Item.fromBlock(ModBlocks.POLISHED_DIORITE_WALL))
                .add(Item.fromBlock(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(Item.fromBlock(ModBlocks.SMOOTH_STONE_WALL))
                .add(Item.fromBlock(ModBlocks.STONE_WALL))
                .add(Item.fromBlock(ModBlocks.GRANITE_BRICK_WALL))
                .add(Item.fromBlock(ModBlocks.DIORITE_BRICK_WALL))
                .add(Item.fromBlock(ModBlocks.ANDESITE_BRICK_WALL))
                .add(Item.fromBlock(ModBlocks.COBBLED_TUFF_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_GRANITE_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_DIORITE_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_ANDESITE_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_COBBLED_TUFF_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_GRANITE_BRICK_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_DIORITE_BRICK_WALL))
                .add(Item.fromBlock(ModBlocks.MOSSY_ANDESITE_BRICK_WALL));

        valueLookupBuilder(ItemTags.WOODEN_BUTTONS)
                .add(Item.fromBlock(ModBlocks.BEECH_BUTTON))
                .add(Item.fromBlock(ModBlocks.MAPLE_BUTTON))
                .add(Item.fromBlock(ModBlocks.PINE_BUTTON))
                .add(Item.fromBlock(ModBlocks.AZALEA_BUTTON))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_BUTTON));
        valueLookupBuilder(ItemTags.WOODEN_DOORS)
                .add(Item.fromBlock(ModBlocks.BEECH_DOOR))
                .add(Item.fromBlock(ModBlocks.MAPLE_DOOR))
                .add(Item.fromBlock(ModBlocks.AZALEA_DOOR))
                .add(Item.fromBlock(ModBlocks.PINE_DOOR))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_DOOR));
        valueLookupBuilder(ItemTags.WOODEN_TRAPDOORS)
                .add(Item.fromBlock(ModBlocks.BEECH_TRAPDOOR))
                .add(Item.fromBlock(ModBlocks.MAPLE_TRAPDOOR))
                .add(Item.fromBlock(ModBlocks.AZALEA_TRAPDOOR))
                .add(Item.fromBlock(ModBlocks.PINE_TRAPDOOR))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_TRAPDOOR));
        valueLookupBuilder(ItemTags.WOODEN_FENCES)
                .add(Item.fromBlock(ModBlocks.MUSHROOM_FENCE))
                .add(Item.fromBlock(ModBlocks.BEECH_FENCE))
                .add(Item.fromBlock(ModBlocks.PINE_FENCE))
                .add(Item.fromBlock(ModBlocks.AZALEA_FENCE))
                .add(Item.fromBlock(ModBlocks.MAPLE_FENCE));
        valueLookupBuilder(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(Item.fromBlock(ModBlocks.BEECH_PRESSURE_PLATE))
                .add(Item.fromBlock(ModBlocks.MAPLE_PRESSURE_PLATE))
                .add(Item.fromBlock(ModBlocks.AZALEA_PRESSURE_PLATE))
                .add(Item.fromBlock(ModBlocks.PINE_PRESSURE_PLATE))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_PRESSURE_PLATE));
        valueLookupBuilder(ItemTags.WOODEN_SLABS)
                .add(Item.fromBlock(ModBlocks.BEECH_SLAB))
                .add(Item.fromBlock(ModBlocks.MAPLE_SLAB))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_SLAB))
                .add(Item.fromBlock(ModBlocks.PINE_SLAB))
                .add(Item.fromBlock(ModBlocks.AZALEA_SLAB))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_MOSAIC_SLAB));
        valueLookupBuilder(ItemTags.WOODEN_STAIRS)
                .add(Item.fromBlock(ModBlocks.BEECH_STAIRS))
                .add(Item.fromBlock(ModBlocks.MAPLE_STAIRS))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_STAIRS))
                .add(Item.fromBlock(ModBlocks.AZALEA_STAIRS))
                .add(Item.fromBlock(ModBlocks.PINE_STAIRS))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_MOSAIC_STAIRS));

        valueLookupBuilder(ItemTags.SIGNS)
                .add(ModItems.BEECH_SIGN)
                .add(ModItems.MAPLE_SIGN)
                .add(ModItems.AZALEA_SIGN)
                .add(ModItems.PINE_SIGN)
                .add(ModItems.MUSHROOM_SIGN);
        valueLookupBuilder(ItemTags.HANGING_SIGNS)
                .add(ModItems.BEECH_HANGING_SIGN)
                .add(ModItems.MAPLE_HANGING_SIGN)
                .add(ModItems.PINE_HANGING_SIGN)
                .add(ModItems.AZALEA_HANGING_SIGN)
                .add(ModItems.MUSHROOM_HANGING_SIGN);

        valueLookupBuilder(ItemTags.WOODEN_SHELVES)
                .add(Item.fromBlock(ModBlocks.MAPLE_SHELF))
                .add(Item.fromBlock(ModBlocks.BEECH_SHELF))
                .add(Item.fromBlock(ModBlocks.AZALEA_SHELF))
                .add(Item.fromBlock(ModBlocks.PINE_SHELF))
                .add(Item.fromBlock(ModBlocks.MUSHROOM_SHELF));

        valueLookupBuilder(ItemTags.BOATS)
                .add(ModItems.MAPLE_BOAT)
                .add(ModItems.MAPLE_CHEST_BOAT)
                .add(ModItems.BEECH_BOAT)
                .add(ModItems.BEECH_CHEST_BOAT)
                .add(ModItems.PINE_BOAT)
                .add(ModItems.PINE_CHEST_BOAT)
                .add(ModItems.AZALEA_BOAT)
                .add(ModItems.AZALEA_CHEST_BOAT)
                .add(ModItems.MUSHROOM_RAFT)
                .add(ModItems.MUSHROOM_CHEST_RAFT);
    }
}