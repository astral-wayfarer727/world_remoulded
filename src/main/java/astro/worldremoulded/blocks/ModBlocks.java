package astro.worldremoulded.blocks;

import astro.worldremoulded.WorldRemoulded;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Function;

import static net.minecraft.block.Blocks.createFlowerPotSettings;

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


    //Nostalgic Rare Roses
    public static Block RED_ROSE = register("red_rose",
            settings -> new FlowerBlock(StatusEffects.STRENGTH, 7.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_RED_ROSE = register("potted_red_rose", settings -> new FlowerPotBlock(RED_ROSE, settings), createFlowerPotSettings());
    public static Block ORANGE_ROSE = register("orange_rose",
            settings -> new FlowerBlock(StatusEffects.HASTE, 7.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_ORANGE_ROSE = register("potted_orange_rose", settings -> new FlowerPotBlock(ORANGE_ROSE, settings), createFlowerPotSettings());
    public static Block LIME_ROSE = register("lime_rose",
            settings -> new FlowerBlock(StatusEffects.OOZING, 11.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_LIME_ROSE = register("potted_lime_rose", settings -> new FlowerPotBlock(LIME_ROSE, settings), createFlowerPotSettings());
    public static Block LIGHT_BLUE_ROSE = register("light_blue_rose",
            settings -> new FlowerBlock(StatusEffects.SLOW_FALLING, 7.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_LIGHT_BLUE_ROSE = register("potted_light_blue_rose", settings -> new FlowerPotBlock(LIGHT_BLUE_ROSE, settings), createFlowerPotSettings());
    public static Block PURPLE_ROSE = register("purple_rose",
            settings -> new FlowerBlock(StatusEffects.LEVITATION, 11.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_PURPLE_ROSE = register("potted_purple_rose", settings -> new FlowerPotBlock(PURPLE_ROSE, settings), createFlowerPotSettings());
    public static Block PINK_ROSE = register("pink_rose",
            settings -> new FlowerBlock(StatusEffects.MINING_FATIGUE, 7.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_PINK_ROSE = register("potted_pink_rose", settings -> new FlowerPotBlock(PINK_ROSE, settings), createFlowerPotSettings());
    public static Block WHITE_ROSE = register("white_rose",
            settings -> new FlowerBlock(StatusEffects.INVISIBILITY, 11.0F, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_WHITE_ROSE = register("potted_white_rose", settings -> new FlowerPotBlock(WHITE_ROSE, settings), createFlowerPotSettings());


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
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(RED_ROSE);
            entries.add(ORANGE_ROSE);
            entries.add(LIME_ROSE);
            entries.add(LIGHT_BLUE_ROSE);
            entries.add(PURPLE_ROSE);
            entries.add(PINK_ROSE);
            entries.add(WHITE_ROSE);
        });
    }
}
