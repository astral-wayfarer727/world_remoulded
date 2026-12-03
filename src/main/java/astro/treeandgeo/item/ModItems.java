package astro.treeandgeo.item;

import astro.treeandgeo.TreeAndGeo;
import astro.treeandgeo.blocks.ModBlocks;
import astro.treeandgeo.sound.TAGSound;
import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import org.spongepowered.include.com.google.common.base.Function;

import static astro.treeandgeo.TreeAndGeo.MOD_ID;

public class ModItems {
    public static final Identifier MAPLE = Identifier.of(TreeAndGeo.MOD_ID, "maple");
    public static final Identifier BEECH = Identifier.of(TreeAndGeo.MOD_ID, "beech");
    public static final Identifier MUSHROOM = Identifier.of(TreeAndGeo.MOD_ID, "mushroom");
    public static final Identifier AZALEA = Identifier.of(TreeAndGeo.MOD_ID, "azalea");
    public static final Identifier PINE = Identifier.of(TreeAndGeo.MOD_ID, "pine");

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    //Wood Related
    public static Item MAPLE_BOAT;
    public static Item MAPLE_CHEST_BOAT;

    public static Item BEECH_BOAT;
    public static Item BEECH_CHEST_BOAT;

    public static Item AZALEA_BOAT;
    public static Item AZALEA_CHEST_BOAT;

    public static Item PINE_BOAT;
    public static Item PINE_CHEST_BOAT;

    public static Item MUSHROOM_RAFT;
    public static Item MUSHROOM_CHEST_RAFT;

    public static final SignItem MAPLE_SIGN = new SignItem(
            ModBlocks.MAPLE_SIGN,
            ModBlocks.MAPLE_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "maple_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final SignItem BEECH_SIGN = new SignItem(
            ModBlocks.BEECH_SIGN,
            ModBlocks.BEECH_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "beech_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final SignItem MUSHROOM_SIGN = new SignItem(
            ModBlocks.MUSHROOM_SIGN,
            ModBlocks.MUSHROOM_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "mushroom_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final SignItem AZALEA_SIGN = new SignItem(
            ModBlocks.AZALEA_SIGN,
            ModBlocks.AZALEA_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "azalea_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final SignItem PINE_SIGN = new SignItem(
            ModBlocks.PINE_SIGN,
            ModBlocks.PINE_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "pine_sign")))
                    .useBlockPrefixedTranslationKey());

    public static final HangingSignItem MAPLE_HANGING_SIGN = new HangingSignItem(
            ModBlocks.MAPLE_HANGING_SIGN,
            ModBlocks.MAPLE_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "maple_hanging_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final HangingSignItem BEECH_HANGING_SIGN = new HangingSignItem(
            ModBlocks.BEECH_HANGING_SIGN,
            ModBlocks.BEECH_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "beech_hanging_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final HangingSignItem MUSHROOM_HANGING_SIGN = new HangingSignItem(
            ModBlocks.MUSHROOM_HANGING_SIGN,
            ModBlocks.MUSHROOM_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "mushroom_hanging_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final HangingSignItem AZALEA_HANGING_SIGN = new HangingSignItem(
            ModBlocks.AZALEA_HANGING_SIGN,
            ModBlocks.AZALEA_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "azalea_hanging_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final HangingSignItem PINE_HANGING_SIGN = new HangingSignItem(
            ModBlocks.PINE_HANGING_SIGN,
            ModBlocks.PINE_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "pine_hanging_sign")))
                    .useBlockPrefixedTranslationKey());


    public static Item CANOPY_MUSIC_DISC = register("music_disc_canopy", Item::new, new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(TAGSound.CANOPY_KEY));

    public static void registerItems() {
        TreeAndGeo.LOGGER.info("Registering Items for " + MOD_ID);

        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "maple_sign"),
                MAPLE_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "beech_sign"),
                BEECH_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "mushroom_sign"),
                MUSHROOM_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "azalea_sign"),
                AZALEA_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "pine_sign"),
                PINE_SIGN
        );

        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "maple_hanging_sign"),
                MAPLE_HANGING_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "beech_hanging_sign"),
                BEECH_HANGING_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "mushroom_hanging_sign"),
                MUSHROOM_HANGING_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "pine_hanging_sign"),
                PINE_HANGING_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(TreeAndGeo.MOD_ID, "azalea_hanging_sign"),
                AZALEA_HANGING_SIGN
        );

        MAPLE_BOAT = TerraformBoatItemHelper.registerBoatItem(
                MAPLE,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, MAPLE)),
                false,
                false
        );

        MAPLE_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
                MAPLE,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "maple_chest_boat"))),
                true,
                false
        );
        BEECH_BOAT = TerraformBoatItemHelper.registerBoatItem(
                BEECH,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, BEECH)),
                false,
                false
        );

        BEECH_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
                BEECH,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "beech_chest_boat"))),
                true,
                false
        );
        AZALEA_BOAT = TerraformBoatItemHelper.registerBoatItem(
                AZALEA,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, AZALEA)),
                false,
                false
        );

        AZALEA_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
                AZALEA,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "azalea_chest_boat"))),
                true,
                false
        );
        PINE_BOAT = TerraformBoatItemHelper.registerBoatItem(
                PINE,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, PINE)),
                false,
                false
        );

        PINE_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
                PINE,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "pine_chest_boat"))),
                true,
                false
        );
        MUSHROOM_RAFT = TerraformBoatItemHelper.registerBoatItem(
                MUSHROOM,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, MUSHROOM)),
                false,
                true
        );

        MUSHROOM_CHEST_RAFT = TerraformBoatItemHelper.registerBoatItem(
                MUSHROOM,
                new Item.Settings()
                        .maxCount(1)
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TreeAndGeo.MOD_ID, "mushroom_chest_raft"))),
                true,
                true
        );

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.MUSIC_DISC_LAVA_CHICKEN, ModItems.CANOPY_MUSIC_DISC);
            entries.addAfter(Items.CHERRY_CHEST_BOAT, ModItems.MAPLE_BOAT, ModItems.MAPLE_CHEST_BOAT);
            entries.addAfter(Items.BIRCH_CHEST_BOAT, ModItems.BEECH_BOAT, ModItems.BEECH_CHEST_BOAT);
            entries.addAfter(Items.SPRUCE_CHEST_BOAT, ModItems.PINE_BOAT, ModItems.PINE_CHEST_BOAT);
            entries.addAfter(Items.PALE_OAK_CHEST_BOAT, ModItems.AZALEA_BOAT, ModItems.AZALEA_CHEST_BOAT);
            entries.addAfter(Items.BAMBOO_CHEST_RAFT, ModItems.MUSHROOM_RAFT, ModItems.MUSHROOM_CHEST_RAFT);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.addAfter(Items.CHERRY_HANGING_SIGN, ModItems.MAPLE_SIGN, ModItems.MAPLE_HANGING_SIGN);
            entries.addAfter(Items.BIRCH_HANGING_SIGN, ModItems.BEECH_SIGN, ModItems.BEECH_HANGING_SIGN);
            entries.addAfter(Items.SPRUCE_HANGING_SIGN, ModItems.PINE_SIGN, ModItems.PINE_HANGING_SIGN);
            entries.addAfter(Items.PALE_OAK_HANGING_SIGN, ModItems.AZALEA_SIGN, ModItems.AZALEA_HANGING_SIGN);
            entries.addAfter(Items.BAMBOO_HANGING_SIGN, ModItems.MUSHROOM_SIGN, ModItems.MUSHROOM_HANGING_SIGN);
        });
    }
}
