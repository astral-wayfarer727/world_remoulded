package astro.worldremoulded.blocks;

import astro.worldremoulded.WorldRemoulded;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Function;

public class ModBlocks {

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory,AbstractBlock.Settings settings) {
        final Identifier identifier = Identifier.of(WorldRemoulded.MOD_ID, name);
        final RegistryKey<Block> registryKey = RegistryKey.of(RegistryKeys.BLOCK, identifier);

        final Block block = Blocks.register(registryKey, factory, settings);
        Items.register(block);
        return block;
    }

    //Alternate Cobblestone
    public static Block COBBLED_GRANITE = register("cobbled_granite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block COBBLED_GRANITE_STAIRS = register("cobbled_granite_stairs",
            settings -> new StairsBlock(COBBLED_GRANITE.getDefaultState(), settings),
            Block.Settings.copy(COBBLED_GRANITE));
    public static SlabBlock COBBLED_GRANITE_SLAB = (SlabBlock) register("cobbled_granite_slab",
            SlabBlock::new, Block.Settings.copy(COBBLED_GRANITE));
    public static WallBlock COBBLED_GRANITE_WALL = (WallBlock) register("cobbled_granite_wall",
            WallBlock::new, Block.Settings.copy(COBBLED_GRANITE));

    public static Block COBBLED_DIORITE = register("cobbled_diorite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block COBBLED_DIORITE_STAIRS = register("cobbled_diorite_stairs",
            settings -> new StairsBlock(COBBLED_DIORITE.getDefaultState(), settings),
            Block.Settings.copy(COBBLED_DIORITE));
    public static SlabBlock COBBLED_DIORITE_SLAB = (SlabBlock) register("cobbled_diorite_slab",
            SlabBlock::new, Block.Settings.copy(COBBLED_DIORITE));
    public static WallBlock COBBLED_DIORITE_WALL = (WallBlock) register("cobbled_diorite_wall",
            WallBlock::new, Block.Settings.copy(COBBLED_DIORITE));

    public static Block COBBLED_ANDESITE = register("cobbled_andesite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block COBBLED_ANDESITE_STAIRS = register("cobbled_andesite_stairs",
            settings -> new StairsBlock(COBBLED_ANDESITE.getDefaultState(), settings),
            Block.Settings.copy(COBBLED_ANDESITE));
    public static SlabBlock COBBLED_ANDESITE_SLAB = (SlabBlock) register("cobbled_andesite_slab",
            SlabBlock::new, Block.Settings.copy(COBBLED_ANDESITE));
    public static WallBlock COBBLED_ANDESITE_WALL = (WallBlock) register("cobbled_andesite_wall",
            WallBlock::new, Block.Settings.copy(COBBLED_ANDESITE));


    //Alternate Stone Bricks
    public static Block GRANITE_BRICKS = register("granite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block GRANITE_BRICK_STAIRS = register("granite_brick_stairs",
            settings -> new StairsBlock(GRANITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(GRANITE_BRICKS));
    public static SlabBlock GRANITE_BRICK_SLAB = (SlabBlock) register("granite_brick_slab",
            SlabBlock::new, Block.Settings.copy(GRANITE_BRICKS));
    public static WallBlock GRANITE_BRICK_WALL = (WallBlock) register("granite_brick_wall",
            WallBlock::new, Block.Settings.copy(GRANITE_BRICKS));

    public static Block DIORITE_BRICKS = register("diorite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block DIORITE_BRICK_STAIRS = register("diorite_brick_stairs",
            settings -> new StairsBlock(DIORITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(DIORITE_BRICKS));
    public static SlabBlock DIORITE_BRICK_SLAB = (SlabBlock) register("diorite_brick_slab",
            SlabBlock::new, Block.Settings.copy(DIORITE_BRICKS));
    public static WallBlock DIORITE_BRICK_WALL = (WallBlock) register("diorite_brick_wall",
            WallBlock::new, Block.Settings.copy(DIORITE_BRICKS));

    public static Block ANDESITE_BRICKS = register("andesite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block ANDESITE_BRICK_STAIRS = register("andesite_brick_stairs",
            settings -> new StairsBlock(ANDESITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(ANDESITE_BRICKS));
    public static SlabBlock ANDESITE_BRICK_SLAB = (SlabBlock) register("andesite_brick_slab",
            SlabBlock::new, Block.Settings.copy(ANDESITE_BRICKS));
    public static WallBlock ANDESITE_BRICK_WALL = (WallBlock) register("andesite_brick_wall",
            WallBlock::new, Block.Settings.copy(ANDESITE_BRICKS));


    //Snow and Ice related blocks
    public static Block PACKED_SNOW = register("packed_snow",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE).requiresTool().strength(0.5F).sounds(BlockSoundGroup.SNOW));
    public static Block PACKED_SNOW_STAIRS = register("packed_snow_stairs",
            settings -> new StairsBlock(PACKED_SNOW.getDefaultState(), settings),
            Block.Settings.copy(PACKED_SNOW));
    public static SlabBlock PACKED_SNOW_SLAB = (SlabBlock) register("packed_snow_slab",
            SlabBlock::new, Block.Settings.copy(PACKED_SNOW));
    public static WallBlock PACKED_SNOW_WALL = (WallBlock) register("packed_snow_wall",
            WallBlock::new, Block.Settings.copy(PACKED_SNOW));

    public static Block CUT_PACKED_ICE = register("cut_packed_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().slipperiness(0.98F).strength(0.5F).sounds(BlockSoundGroup.GLASS));
    public static Block CUT_PACKED_ICE_STAIRS = register("cut_packed_ice_stairs",
            settings -> new StairsBlock(CUT_PACKED_ICE.getDefaultState(), settings),
            Block.Settings.copy(CUT_PACKED_ICE));
    public static SlabBlock CUT_PACKED_ICE_SLAB = (SlabBlock) register("cut_packed_ice_slab",
            SlabBlock::new, Block.Settings.copy(CUT_PACKED_ICE));
    public static WallBlock CUT_PACKED_ICE_WALL = (WallBlock) register("cut_packed_ice_wall",
            WallBlock::new, Block.Settings.copy(CUT_PACKED_ICE));


    public static Block CUT_BLUE_ICE = register("cut_blue_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().strength(2.8F).slipperiness(0.989F).sounds(BlockSoundGroup.GLASS));
    public static Block CUT_BLUE_ICE_STAIRS = register("cut_blue_ice_stairs",
            settings -> new StairsBlock(CUT_BLUE_ICE.getDefaultState(), settings),
            Block.Settings.copy(CUT_BLUE_ICE));
    public static SlabBlock CUT_BLUE_ICE_SLAB = (SlabBlock) register("cut_blue_ice_slab",
            SlabBlock::new, Block.Settings.copy(CUT_BLUE_ICE));
    public static WallBlock CUT_BLUE_ICE_WALL = (WallBlock) register("cut_blue_ice_wall",
            WallBlock::new, Block.Settings.copy(CUT_BLUE_ICE));

    public static void registerBlocks() {
        WorldRemoulded.LOGGER.info("Registering Blocks for " + WorldRemoulded.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(COBBLED_GRANITE);
            entries.add(COBBLED_GRANITE_STAIRS);
            entries.add(COBBLED_GRANITE_SLAB);
            entries.add(COBBLED_GRANITE_WALL);

            entries.add(COBBLED_DIORITE);
            entries.add(COBBLED_DIORITE_STAIRS);
            entries.add(COBBLED_DIORITE_SLAB);
            entries.add(COBBLED_DIORITE_WALL);

            entries.add(COBBLED_ANDESITE);
            entries.add(COBBLED_ANDESITE_STAIRS);
            entries.add(COBBLED_ANDESITE_SLAB);
            entries.add(COBBLED_ANDESITE_WALL);

            entries.add(GRANITE_BRICKS);
            entries.add(GRANITE_BRICK_STAIRS);
            entries.add(GRANITE_BRICK_SLAB);
            entries.add(GRANITE_BRICK_WALL);

            entries.add(DIORITE_BRICKS);
            entries.add(DIORITE_BRICK_STAIRS);
            entries.add(DIORITE_BRICK_SLAB);
            entries.add(DIORITE_BRICK_WALL);

            entries.add(ANDESITE_BRICKS);
            entries.add(ANDESITE_BRICK_STAIRS);
            entries.add(ANDESITE_BRICK_SLAB);
            entries.add(ANDESITE_BRICK_WALL);

            entries.add(PACKED_SNOW);
            entries.add(PACKED_SNOW_STAIRS);
            entries.add(PACKED_SNOW_SLAB);
            entries.add(PACKED_SNOW_WALL);

            entries.add(CUT_PACKED_ICE);
            entries.add(CUT_PACKED_ICE_STAIRS);
            entries.add(CUT_PACKED_ICE_SLAB);
            entries.add(CUT_PACKED_ICE_WALL);

            entries.add(CUT_BLUE_ICE);
            entries.add(CUT_BLUE_ICE_STAIRS);
            entries.add(CUT_BLUE_ICE_SLAB);
            entries.add(CUT_BLUE_ICE_WALL);
        });
    }
}
