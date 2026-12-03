package astro.treeandgeo.sound;

import astro.treeandgeo.TreeAndGeo;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class TAGSound {
    public static final SoundEvent CANOPY = registerSoundEvent("canopy");
    public static final RegistryKey<JukeboxSong> CANOPY_KEY =
            RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(TreeAndGeo.MOD_ID, "canopy"));

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(TreeAndGeo.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        TreeAndGeo.LOGGER.info("Registering Sounds for " + TreeAndGeo.MOD_ID);
    }
}
