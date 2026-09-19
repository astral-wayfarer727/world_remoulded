package astro.worldremoulded.blocks;

import astro.worldremoulded.WorldRemoulded;
import astro.worldremoulded.world.tree.WRSaplingGenerators;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Function;

import java.util.Optional;

import static net.minecraft.block.Blocks.*;
import static net.minecraft.block.Blocks.createButtonSettings;
import static net.minecraft.block.Blocks.createLogSettings;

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

    public static Block MOSSY_COBBLED_GRANITE = register("mossy_cobbled_granite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_COBBLED_GRANITE_STAIRS = register("mossy_cobbled_granite_stairs",
            settings -> new StairsBlock(MOSSY_COBBLED_GRANITE.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_COBBLED_GRANITE));
    public static SlabBlock MOSSY_COBBLED_GRANITE_SLAB = (SlabBlock) register("mossy_cobbled_granite_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_COBBLED_GRANITE));
    public static WallBlock MOSSY_COBBLED_GRANITE_WALL = (WallBlock) register("mossy_cobbled_granite_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_COBBLED_GRANITE));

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

    public static Block MOSSY_COBBLED_DIORITE = register("mossy_cobbled_diorite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_COBBLED_DIORITE_STAIRS = register("mossy_cobbled_diorite_stairs",
            settings -> new StairsBlock(MOSSY_COBBLED_DIORITE.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_COBBLED_DIORITE));
    public static SlabBlock MOSSY_COBBLED_DIORITE_SLAB = (SlabBlock) register("mossy_cobbled_diorite_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_COBBLED_DIORITE));
    public static WallBlock MOSSY_COBBLED_DIORITE_WALL = (WallBlock) register("mossy_cobbled_diorite_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_COBBLED_DIORITE));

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

    public static Block MOSSY_COBBLED_ANDESITE = register("mossy_cobbled_andesite",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_COBBLED_ANDESITE_STAIRS = register("mossy_cobbled_andesite_stairs",
            settings -> new StairsBlock(MOSSY_COBBLED_ANDESITE.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_COBBLED_ANDESITE));
    public static SlabBlock MOSSY_COBBLED_ANDESITE_SLAB = (SlabBlock) register("mossy_cobbled_andesite_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_COBBLED_ANDESITE));
    public static WallBlock MOSSY_COBBLED_ANDESITE_WALL = (WallBlock) register("mossy_cobbled_andesite_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_COBBLED_ANDESITE));

    public static Block COBBLED_TUFF = register("cobbled_tuff",
            Block::new, AbstractBlock.Settings.create().mapColor(TUFF.getDefaultMapColor()).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.TUFF));
    public static Block COBBLED_TUFF_STAIRS = register("cobbled_tuff_stairs",
            settings -> new StairsBlock(COBBLED_TUFF.getDefaultState(), settings),
            Block.Settings.copy(COBBLED_TUFF));
    public static SlabBlock COBBLED_TUFF_SLAB = (SlabBlock) register("cobbled_tuff_slab",
            SlabBlock::new, Block.Settings.copy(COBBLED_TUFF));
    public static WallBlock COBBLED_TUFF_WALL = (WallBlock) register("cobbled_tuff_wall",
            WallBlock::new, Block.Settings.copy(COBBLED_TUFF));

    public static Block MOSSY_COBBLED_TUFF = register("mossy_cobbled_tuff",
            Block::new, AbstractBlock.Settings.create().mapColor(TUFF.getDefaultMapColor()).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.TUFF));
    public static Block MOSSY_COBBLED_TUFF_STAIRS = register("mossy_cobbled_tuff_stairs",
            settings -> new StairsBlock(MOSSY_COBBLED_TUFF.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_COBBLED_TUFF));
    public static SlabBlock MOSSY_COBBLED_TUFF_SLAB = (SlabBlock) register("mossy_cobbled_tuff_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_COBBLED_TUFF));
    public static WallBlock MOSSY_COBBLED_TUFF_WALL = (WallBlock) register("mossy_cobbled_tuff_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_COBBLED_TUFF));


    //Alternate Stone Bricks
    public static Block GRANITE_BRICKS = register("granite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CRACKED_GRANITE_BRICKS = register("cracked_granite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CHISELED_GRANITE_BRICKS = register("chiseled_granite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block GRANITE_BRICK_STAIRS = register("granite_brick_stairs",
            settings -> new StairsBlock(GRANITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(GRANITE_BRICKS));
    public static SlabBlock GRANITE_BRICK_SLAB = (SlabBlock) register("granite_brick_slab",
            SlabBlock::new, Block.Settings.copy(GRANITE_BRICKS));
    public static WallBlock GRANITE_BRICK_WALL = (WallBlock) register("granite_brick_wall",
            WallBlock::new, Block.Settings.copy(GRANITE_BRICKS));

    public static Block MOSSY_GRANITE_BRICKS = register("mossy_granite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_GRANITE_BRICK_STAIRS = register("mossy_granite_brick_stairs",
            settings -> new StairsBlock(MOSSY_GRANITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_GRANITE_BRICKS));
    public static SlabBlock MOSSY_GRANITE_BRICK_SLAB = (SlabBlock) register("mossy_granite_brick_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_GRANITE_BRICKS));
    public static WallBlock MOSSY_GRANITE_BRICK_WALL = (WallBlock) register("mossy_granite_brick_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_GRANITE_BRICKS));

    public static Block DIORITE_BRICKS = register("diorite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CRACKED_DIORITE_BRICKS = register("cracked_diorite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CHISELED_DIORITE_BRICKS = register("chiseled_diorite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block DIORITE_BRICK_STAIRS = register("diorite_brick_stairs",
            settings -> new StairsBlock(DIORITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(DIORITE_BRICKS));
    public static SlabBlock DIORITE_BRICK_SLAB = (SlabBlock) register("diorite_brick_slab",
            SlabBlock::new, Block.Settings.copy(DIORITE_BRICKS));
    public static WallBlock DIORITE_BRICK_WALL = (WallBlock) register("diorite_brick_wall",
            WallBlock::new, Block.Settings.copy(DIORITE_BRICKS));

    public static Block MOSSY_DIORITE_BRICKS = register("mossy_diorite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_DIORITE_BRICK_STAIRS = register("mossy_diorite_brick_stairs",
            settings -> new StairsBlock(MOSSY_DIORITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_DIORITE_BRICKS));
    public static SlabBlock MOSSY_DIORITE_BRICK_SLAB = (SlabBlock) register("mossy_diorite_brick_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_DIORITE_BRICKS));
    public static WallBlock MOSSY_DIORITE_BRICK_WALL = (WallBlock) register("mossy_diorite_brick_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_DIORITE_BRICKS));

    public static Block ANDESITE_BRICKS = register("andesite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CRACKED_ANDESITE_BRICKS = register("cracked_andesite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block CHISELED_ANDESITE_BRICKS = register("chiseled_andesite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block ANDESITE_BRICK_STAIRS = register("andesite_brick_stairs",
            settings -> new StairsBlock(ANDESITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(ANDESITE_BRICKS));
    public static SlabBlock ANDESITE_BRICK_SLAB = (SlabBlock) register("andesite_brick_slab",
            SlabBlock::new, Block.Settings.copy(ANDESITE_BRICKS));
    public static WallBlock ANDESITE_BRICK_WALL = (WallBlock) register("andesite_brick_wall",
            WallBlock::new, Block.Settings.copy(ANDESITE_BRICKS));

    public static Block MOSSY_ANDESITE_BRICKS = register("mossy_andesite_bricks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.STONE));
    public static Block MOSSY_ANDESITE_BRICK_STAIRS = register("mossy_andesite_brick_stairs",
            settings -> new StairsBlock(MOSSY_ANDESITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(MOSSY_ANDESITE_BRICKS));
    public static SlabBlock MOSSY_ANDESITE_BRICK_SLAB = (SlabBlock) register("mossy_andesite_brick_slab",
            SlabBlock::new, Block.Settings.copy(MOSSY_ANDESITE_BRICKS));
    public static WallBlock MOSSY_ANDESITE_BRICK_WALL = (WallBlock) register("mossy_andesite_brick_wall",
            WallBlock::new, Block.Settings.copy(MOSSY_ANDESITE_BRICKS));


    //Missing Stone Blocks
    public static WallBlock STONE_WALL = (WallBlock) register("stone_wall",
            WallBlock::new, Block.Settings.copy(STONE));
    public static WallBlock SMOOTH_STONE_WALL = (WallBlock) register("smooth_stone_wall",
            WallBlock::new, Block.Settings.copy(SMOOTH_STONE));
    public static Block SMOOTH_STONE_STAIRS = register("smooth_stone_stairs",
            settings -> new StairsBlock(SMOOTH_STONE.getDefaultState(), settings),
            Block.Settings.copy(SMOOTH_STONE));
    public static WallBlock POLISHED_GRANITE_WALL = (WallBlock) register("polished_granite_wall",
            WallBlock::new, Block.Settings.copy(POLISHED_GRANITE));
    public static WallBlock POLISHED_ANDESITE_WALL = (WallBlock) register("polished_andesite_wall",
            WallBlock::new, Block.Settings.copy(POLISHED_ANDESITE));
    public static WallBlock POLISHED_DIORITE_WALL = (WallBlock) register("polished_diorite_wall",
            WallBlock::new, Block.Settings.copy(POLISHED_DIORITE));


    //Maple Woodset
    public static Block MAPLE_LOG = register("maple_log",
            PillarBlock::new, createLogSettings(MapColor.TERRACOTTA_BROWN, MapColor.ORANGE, BlockSoundGroup.CHERRY_WOOD));
    public static Block MAPLE_WOOD = register("maple_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block STRIPPED_MAPLE_LOG = register("stripped_maple_log",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block STRIPPED_MAPLE_WOOD = register("stripped_maple_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());

    public static Block MAPLE_PLANKS = register("maple_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block MAPLE_STAIRS = register("maple_stairs",
            settings -> new StairsBlock(MAPLE_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(MAPLE_PLANKS));
    public static SlabBlock MAPLE_SLAB = (SlabBlock) register("maple_slab",
            SlabBlock::new, Block.Settings.copy(MAPLE_PLANKS));
    public static FenceBlock MAPLE_FENCE = (FenceBlock) register("maple_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static FenceGateBlock MAPLE_FENCE_GATE = (FenceGateBlock) register("maple_fence_gate",
            settings -> new FenceGateBlock(WoodType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static DoorBlock MAPLE_DOOR = (DoorBlock) register("maple_door",
            settings -> new DoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock MAPLE_TRAPDOOR = (TrapdoorBlock) register("maple_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock MAPLE_PRESSURE_PLATE = (PressurePlateBlock) register("maple_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block MAPLE_BUTTON = register("maple_button", settings -> new ButtonBlock(BlockSetType.CHERRY, 30, settings), createButtonSettings());

    public static Block MAPLE_LEAVES = register("maple_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 15536162), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());
    public static Block DARK_MAPLE_LEAVES = register("dark_maple_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 10816385), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());

    public static Block MAPLE_SAPLING = register("maple_sapling",
            settings -> new SaplingBlock(WRSaplingGenerators.MAPLE, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_MAPLE_SAPLING = register("potted_maple_sapling", settings -> new FlowerPotBlock(MAPLE_SAPLING, settings), createFlowerPotSettings());


    //Beech Woodset
    public static Block BEECH_LOG = register("beech_log",
            PillarBlock::new, createLogSettings(MapColor.LIGHT_GRAY, MapColor.LIGHT_GRAY, BlockSoundGroup.WOOD));
    public static Block BEECH_WOOD = register("beech_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block STRIPPED_BEECH_LOG = register("stripped_beech_log",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block STRIPPED_BEECH_WOOD = register("stripped_beech_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());

    public static Block BEECH_PLANKS = register("beech_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block BEECH_STAIRS = register("beech_stairs",
            settings -> new StairsBlock(BEECH_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(BEECH_PLANKS));
    public static SlabBlock BEECH_SLAB = (SlabBlock) register("beech_slab",
            SlabBlock::new, Block.Settings.copy(BEECH_PLANKS));
    public static FenceBlock BEECH_FENCE = (FenceBlock) register("beech_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static FenceGateBlock BEECH_FENCE_GATE = (FenceGateBlock) register("beech_fence_gate",
            settings -> new FenceGateBlock(WoodType.OAK, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static DoorBlock BEECH_DOOR = (DoorBlock) register("beech_door",
            settings -> new DoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock BEECH_TRAPDOOR = (TrapdoorBlock) register("beech_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock BEECH_PRESSURE_PLATE = (PressurePlateBlock) register("beech_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block BEECH_BUTTON = register("beech_button", settings -> new ButtonBlock(BlockSetType.BIRCH, 30, settings), createButtonSettings());

    public static Block BEECH_LEAVES = register("beech_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 16244050), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.GOLD).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());

    public static Block BEECH_SAPLING = register("beech_sapling",
            settings -> new SaplingBlock(WRSaplingGenerators.BEECH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_BEECH_SAPLING = register("potted_beech_sapling", settings -> new FlowerPotBlock(BEECH_SAPLING, settings), createFlowerPotSettings());


    //Mushroom Woodset
    public static Block MUSHROOM_PLANKS = register("mushroom_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static Block MUSHROOM_STAIRS = register("mushroom_stairs",
            settings -> new StairsBlock(MUSHROOM_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(MUSHROOM_PLANKS));
    public static SlabBlock MUSHROOM_SLAB = (SlabBlock) register("mushroom_slab",
            SlabBlock::new, Block.Settings.copy(MUSHROOM_PLANKS));
    public static Block MUSHROOM_MOSAIC = register("mushroom_mosaic",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static Block MUSHROOM_MOSAIC_STAIRS = register("mushroom_mosaic_stairs",
            settings -> new StairsBlock(MUSHROOM_MOSAIC.getDefaultState(), settings),
            Block.Settings.copy(MUSHROOM_MOSAIC));
    public static SlabBlock MUSHROOM_MOSAIC_SLAB = (SlabBlock) register("mushroom_mosaic_slab",
            SlabBlock::new, Block.Settings.copy(MUSHROOM_MOSAIC));
    public static FenceBlock MUSHROOM_FENCE = (FenceBlock) register("mushroom_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static FenceGateBlock MUSHROOM_FENCE_GATE = (FenceGateBlock) register("mushroom_fence_gate",
            settings -> new FenceGateBlock(WoodType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static DoorBlock MUSHROOM_DOOR = (DoorBlock) register("mushroom_door",
            settings -> new DoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock MUSHROOM_TRAPDOOR = (TrapdoorBlock) register("mushroom_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock MUSHROOM_PRESSURE_PLATE = (PressurePlateBlock) register("mushroom_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block MUSHROOM_BUTTON = register("mushroom_button", settings -> new ButtonBlock(BlockSetType.BAMBOO, 30, settings), createButtonSettings());

    //Misc
    public static Block COLUMNAR_OAK_LEAVES = register("columnar_oak_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 6800482), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.GOLD).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());
    public static Block COLUMNAR_OAK_SAPLING = register("columnar_oak_sapling",
            settings -> new SaplingBlock(WRSaplingGenerators.COLUMNAR_OAK, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_COLUMNAR_OAK_SAPLING = register("potted_columnar_oak_sapling", settings -> new FlowerPotBlock(COLUMNAR_OAK_SAPLING, settings), createFlowerPotSettings());

    public static Block OPEN_BIRCH_LEAVES = register("open_birch_leaves",
            settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
    public static Block OPEN_BIRCH_SAPLING = register("open_birch_sapling",
            settings -> new SaplingBlock(WRSaplingGenerators.OPEN_BIRCH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_OPEN_BIRCH_SAPLING = register("potted_open_birch_sapling", settings -> new FlowerPotBlock(OPEN_BIRCH_SAPLING, settings), createFlowerPotSettings());

    public static Block COPPER_BEECH_LEAVES = register("copper_beech_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 16228143), settings), createLeavesSettings(BlockSoundGroup.GRASS));
    public static Block COPPER_BEECH_SAPLING = register("copper_beech_sapling",
            settings -> new SaplingBlock(WRSaplingGenerators.COPPER_BEECH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_COPPER_BEECH_SAPLING = register("potted_copper_beech_sapling", settings -> new FlowerPotBlock(COPPER_BEECH_SAPLING, settings), createFlowerPotSettings());

    public static Block FLOWERING_OAK_LEAVES = register("flowering_oak_leaves",
            settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
    public static Block SHORT_MYCELIUM_ROOTS = register("short_mycelium_roots",
            MyceliumRootBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).replaceable().noCollision().breakInstantly()
            .sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XYZ).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block TALL_MYCELIUM_ROOTS = register("tall_mycelium_roots",
            TallMyceliumRootBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).replaceable().noCollision().breakInstantly()
                    .sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XYZ).burnable().pistonBehavior(PistonBehavior.DESTROY));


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
            entries.addAfter(Blocks.ANDESITE_WALL, ModBlocks.COBBLED_ANDESITE);
            entries.addAfter(ModBlocks.COBBLED_ANDESITE, ModBlocks.COBBLED_ANDESITE_STAIRS);
            entries.addAfter(ModBlocks.COBBLED_ANDESITE_STAIRS, ModBlocks.COBBLED_ANDESITE_SLAB);
            entries.addAfter(ModBlocks.COBBLED_ANDESITE_SLAB, ModBlocks.COBBLED_ANDESITE_WALL);
            entries.addAfter(ModBlocks.COBBLED_ANDESITE_WALL, ModBlocks.MOSSY_COBBLED_ANDESITE);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_ANDESITE, ModBlocks.MOSSY_COBBLED_ANDESITE_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_ANDESITE_STAIRS, ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_ANDESITE_SLAB, ModBlocks.MOSSY_COBBLED_ANDESITE_WALL);

            entries.addAfter(Blocks.DIORITE_WALL, ModBlocks.COBBLED_DIORITE);
            entries.addAfter(ModBlocks.COBBLED_DIORITE, ModBlocks.COBBLED_DIORITE_STAIRS);
            entries.addAfter(ModBlocks.COBBLED_DIORITE_STAIRS, ModBlocks.COBBLED_DIORITE_SLAB);
            entries.addAfter(ModBlocks.COBBLED_DIORITE_SLAB, ModBlocks.COBBLED_DIORITE_WALL);
            entries.addAfter(ModBlocks.COBBLED_DIORITE_WALL, ModBlocks.MOSSY_COBBLED_DIORITE);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_DIORITE, ModBlocks.MOSSY_COBBLED_DIORITE_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_DIORITE_STAIRS, ModBlocks.MOSSY_COBBLED_DIORITE_SLAB);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_DIORITE_SLAB, ModBlocks.MOSSY_COBBLED_DIORITE_WALL);

            entries.addAfter(Blocks.GRANITE_WALL, ModBlocks.COBBLED_GRANITE);
            entries.addAfter(ModBlocks.COBBLED_GRANITE, ModBlocks.COBBLED_GRANITE_STAIRS);
            entries.addAfter(ModBlocks.COBBLED_GRANITE_STAIRS, ModBlocks.COBBLED_GRANITE_SLAB);
            entries.addAfter(ModBlocks.COBBLED_GRANITE_SLAB, ModBlocks.COBBLED_GRANITE_WALL);
            entries.addAfter(ModBlocks.COBBLED_GRANITE_WALL, ModBlocks.MOSSY_COBBLED_GRANITE);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_GRANITE, ModBlocks.MOSSY_COBBLED_GRANITE_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_GRANITE_STAIRS, ModBlocks.MOSSY_COBBLED_GRANITE_SLAB);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_GRANITE_SLAB, ModBlocks.MOSSY_COBBLED_GRANITE_WALL);

            entries.addAfter(Blocks.TUFF_WALL, ModBlocks.COBBLED_TUFF);
            entries.addAfter(ModBlocks.COBBLED_TUFF, ModBlocks.COBBLED_TUFF_STAIRS);
            entries.addAfter(ModBlocks.COBBLED_TUFF_STAIRS, ModBlocks.COBBLED_TUFF_SLAB);
            entries.addAfter(ModBlocks.COBBLED_TUFF_SLAB, ModBlocks.COBBLED_TUFF_WALL);
            entries.addAfter(ModBlocks.COBBLED_TUFF_WALL, ModBlocks.MOSSY_COBBLED_TUFF);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_TUFF, ModBlocks.MOSSY_COBBLED_TUFF_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_TUFF_STAIRS, ModBlocks.MOSSY_COBBLED_TUFF_SLAB);
            entries.addAfter(ModBlocks.MOSSY_COBBLED_TUFF_SLAB, ModBlocks.MOSSY_COBBLED_TUFF_WALL);

            entries.addAfter(Blocks.POLISHED_ANDESITE_SLAB, ModBlocks.ANDESITE_BRICKS);
            entries.addAfter(ModBlocks.ANDESITE_BRICKS, ModBlocks.CRACKED_ANDESITE_BRICKS);
            entries.addAfter(ModBlocks.CRACKED_ANDESITE_BRICKS, ModBlocks.ANDESITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.ANDESITE_BRICK_STAIRS, ModBlocks.ANDESITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.ANDESITE_BRICK_SLAB, ModBlocks.ANDESITE_BRICK_WALL);
            entries.addAfter(ModBlocks.ANDESITE_BRICK_WALL, ModBlocks.CHISELED_ANDESITE_BRICKS);
            entries.addAfter(ModBlocks.CHISELED_ANDESITE_BRICKS, ModBlocks.MOSSY_ANDESITE_BRICKS);
            entries.addAfter(ModBlocks.MOSSY_ANDESITE_BRICKS, ModBlocks.MOSSY_ANDESITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_ANDESITE_BRICK_STAIRS, ModBlocks.MOSSY_ANDESITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.MOSSY_ANDESITE_BRICK_SLAB, ModBlocks.MOSSY_ANDESITE_BRICK_WALL);

            entries.addAfter(Blocks.POLISHED_DIORITE_SLAB, ModBlocks.DIORITE_BRICKS);
            entries.addAfter(ModBlocks.DIORITE_BRICKS, ModBlocks.CRACKED_DIORITE_BRICKS);
            entries.addAfter(ModBlocks.CRACKED_DIORITE_BRICKS, ModBlocks.DIORITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.DIORITE_BRICK_STAIRS, ModBlocks.DIORITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.DIORITE_BRICK_SLAB, ModBlocks.DIORITE_BRICK_WALL);
            entries.addAfter(ModBlocks.DIORITE_BRICK_WALL, ModBlocks.CHISELED_DIORITE_BRICKS);
            entries.addAfter(ModBlocks.CHISELED_DIORITE_BRICKS, ModBlocks.MOSSY_DIORITE_BRICKS);
            entries.addAfter(ModBlocks.MOSSY_DIORITE_BRICKS, ModBlocks.MOSSY_DIORITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_DIORITE_BRICK_STAIRS, ModBlocks.MOSSY_DIORITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.MOSSY_DIORITE_BRICK_SLAB, ModBlocks.MOSSY_DIORITE_BRICK_WALL);

            entries.addAfter(Blocks.POLISHED_GRANITE_SLAB, ModBlocks.GRANITE_BRICKS);
            entries.addAfter(ModBlocks.GRANITE_BRICKS, ModBlocks.CRACKED_GRANITE_BRICKS);
            entries.addAfter(ModBlocks.CRACKED_GRANITE_BRICKS, ModBlocks.GRANITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.GRANITE_BRICK_STAIRS, ModBlocks.GRANITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.GRANITE_BRICK_SLAB, ModBlocks.GRANITE_BRICK_WALL);
            entries.addAfter(ModBlocks.GRANITE_BRICK_WALL, ModBlocks.CHISELED_GRANITE_BRICKS);
            entries.addAfter(ModBlocks.CHISELED_GRANITE_BRICKS, ModBlocks.MOSSY_GRANITE_BRICKS);
            entries.addAfter(ModBlocks.MOSSY_GRANITE_BRICKS, ModBlocks.MOSSY_GRANITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.MOSSY_GRANITE_BRICK_STAIRS, ModBlocks.MOSSY_GRANITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.MOSSY_GRANITE_BRICK_SLAB, ModBlocks.MOSSY_GRANITE_BRICK_WALL);

            entries.addAfter(Blocks.STONE_SLAB, ModBlocks.STONE_WALL);
            entries.addAfter(Blocks.SMOOTH_STONE, ModBlocks.SMOOTH_STONE_STAIRS);
            entries.addAfter(Blocks.SMOOTH_STONE_SLAB, ModBlocks.SMOOTH_STONE_WALL);
            entries.addAfter(Blocks.POLISHED_ANDESITE_SLAB, ModBlocks.POLISHED_ANDESITE_WALL);
            entries.addAfter(Blocks.POLISHED_GRANITE_SLAB, ModBlocks.POLISHED_GRANITE_WALL);
            entries.addAfter(Blocks.POLISHED_DIORITE_SLAB, ModBlocks.POLISHED_DIORITE_WALL);

            entries.addAfter(Blocks.PALE_OAK_BUTTON, ModBlocks.MAPLE_LOG);
            entries.addAfter(ModBlocks.MAPLE_LOG, ModBlocks.MAPLE_WOOD);
            entries.addAfter(ModBlocks.MAPLE_WOOD, ModBlocks.STRIPPED_MAPLE_LOG);
            entries.addAfter(ModBlocks.STRIPPED_MAPLE_LOG, ModBlocks.STRIPPED_MAPLE_WOOD);
            entries.addAfter(ModBlocks.STRIPPED_MAPLE_WOOD, ModBlocks.MAPLE_PLANKS);
            entries.addAfter(ModBlocks.MAPLE_PLANKS, ModBlocks.MAPLE_STAIRS);
            entries.addAfter(ModBlocks.MAPLE_STAIRS, ModBlocks.MAPLE_SLAB);
            entries.addAfter(ModBlocks.MAPLE_SLAB, ModBlocks.MAPLE_FENCE);
            entries.addAfter(ModBlocks.MAPLE_FENCE, ModBlocks.MAPLE_FENCE_GATE);
            entries.addAfter(ModBlocks.MAPLE_FENCE_GATE, ModBlocks.MAPLE_DOOR);
            entries.addAfter(ModBlocks.MAPLE_DOOR, ModBlocks.MAPLE_TRAPDOOR);
            entries.addAfter(ModBlocks.MAPLE_TRAPDOOR, ModBlocks.MAPLE_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.MAPLE_PRESSURE_PLATE, ModBlocks.MAPLE_BUTTON);

            entries.addAfter(ModBlocks.MAPLE_BUTTON, ModBlocks.BEECH_LOG);
            entries.addAfter(ModBlocks.BEECH_LOG, ModBlocks.BEECH_WOOD);
            entries.addAfter(ModBlocks.BEECH_WOOD, ModBlocks.STRIPPED_BEECH_LOG);
            entries.addAfter(ModBlocks.STRIPPED_BEECH_LOG, ModBlocks.STRIPPED_BEECH_WOOD);
            entries.addAfter(ModBlocks.STRIPPED_BEECH_WOOD, ModBlocks.BEECH_PLANKS);
            entries.addAfter(ModBlocks.BEECH_PLANKS, ModBlocks.BEECH_STAIRS);
            entries.addAfter(ModBlocks.BEECH_STAIRS, ModBlocks.BEECH_SLAB);
            entries.addAfter(ModBlocks.BEECH_SLAB, ModBlocks.BEECH_FENCE);
            entries.addAfter(ModBlocks.BEECH_FENCE, ModBlocks.BEECH_FENCE_GATE);
            entries.addAfter(ModBlocks.BEECH_FENCE_GATE, ModBlocks.BEECH_DOOR);
            entries.addAfter(ModBlocks.BEECH_DOOR, ModBlocks.BEECH_TRAPDOOR);
            entries.addAfter(ModBlocks.BEECH_TRAPDOOR, ModBlocks.BEECH_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.BEECH_PRESSURE_PLATE, ModBlocks.BEECH_BUTTON);

            entries.addAfter(Blocks.BAMBOO_BUTTON, ModBlocks.MUSHROOM_PLANKS);
            entries.addAfter(ModBlocks.MUSHROOM_PLANKS, ModBlocks.MUSHROOM_MOSAIC);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC, ModBlocks.MUSHROOM_STAIRS);
            entries.addAfter(ModBlocks.MUSHROOM_STAIRS, ModBlocks.MUSHROOM_MOSAIC_STAIRS);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC_STAIRS, ModBlocks.MUSHROOM_SLAB);
            entries.addAfter(ModBlocks.MUSHROOM_SLAB, ModBlocks.MUSHROOM_MOSAIC_SLAB);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC_SLAB, ModBlocks.MUSHROOM_FENCE);
            entries.addAfter(ModBlocks.MUSHROOM_FENCE, ModBlocks.MUSHROOM_FENCE_GATE);
            entries.addAfter(ModBlocks.MUSHROOM_FENCE_GATE, ModBlocks.MUSHROOM_DOOR);
            entries.addAfter(ModBlocks.MUSHROOM_DOOR, ModBlocks.MUSHROOM_TRAPDOOR);
            entries.addAfter(ModBlocks.MUSHROOM_TRAPDOOR, ModBlocks.MUSHROOM_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.MUSHROOM_PRESSURE_PLATE, ModBlocks.MUSHROOM_BUTTON);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Blocks.OPEN_EYEBLOSSOM, ModBlocks.RED_ROSE);
            entries.addAfter(ModBlocks.RED_ROSE, ModBlocks.ORANGE_ROSE);
            entries.addAfter(ModBlocks.ORANGE_ROSE, ModBlocks.LIME_ROSE);
            entries.addAfter(ModBlocks.LIME_ROSE, ModBlocks.LIGHT_BLUE_ROSE);
            entries.addAfter(ModBlocks.LIGHT_BLUE_ROSE, ModBlocks.PURPLE_ROSE);
            entries.addAfter(ModBlocks.PURPLE_ROSE, ModBlocks.PINK_ROSE);
            entries.addAfter(ModBlocks.PINK_ROSE, ModBlocks.WHITE_ROSE);

            entries.addAfter(Blocks.SHORT_DRY_GRASS, ModBlocks.SHORT_MYCELIUM_ROOTS);
            entries.addAfter(Blocks.TALL_DRY_GRASS, ModBlocks.TALL_MYCELIUM_ROOTS);

            entries.addAfter(Blocks.PALE_OAK_LOG, ModBlocks.MAPLE_LOG);
            entries.addAfter(Blocks.PALE_OAK_LEAVES, ModBlocks.MAPLE_LEAVES);
            entries.addAfter(ModBlocks.MAPLE_LEAVES, ModBlocks.DARK_MAPLE_LEAVES);
            entries.addAfter(Blocks.PALE_OAK_SAPLING, ModBlocks.MAPLE_SAPLING);
            
            entries.addAfter(ModBlocks.MAPLE_LOG, ModBlocks.BEECH_LOG);
            entries.addAfter(ModBlocks.DARK_MAPLE_LEAVES, ModBlocks.BEECH_LEAVES);
            entries.addAfter(ModBlocks.BEECH_LEAVES, ModBlocks.COPPER_BEECH_LEAVES);
            entries.addAfter(ModBlocks.MAPLE_SAPLING, ModBlocks.BEECH_SAPLING);
            entries.addAfter(ModBlocks.BEECH_SAPLING, ModBlocks.COPPER_BEECH_SAPLING);

            entries.addAfter(Blocks.OAK_SAPLING, ModBlocks.COLUMNAR_OAK_SAPLING);
            entries.addAfter(Blocks.BIRCH_SAPLING, ModBlocks.OPEN_BIRCH_SAPLING);
            entries.addAfter(Blocks.OAK_LEAVES, ModBlocks.FLOWERING_OAK_LEAVES);
            entries.addAfter(ModBlocks.FLOWERING_OAK_LEAVES, ModBlocks.COLUMNAR_OAK_LEAVES);
            entries.addAfter(Blocks.BIRCH_LEAVES, ModBlocks.OPEN_BIRCH_LEAVES);
        });
    }
}
