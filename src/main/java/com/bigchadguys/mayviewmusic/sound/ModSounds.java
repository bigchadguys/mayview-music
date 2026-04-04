package com.bigchadguys.mayviewmusic.sound;

import com.bigchadguys.mayviewmusic.Mayviewmusic;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Mayviewmusic.MOD_ID);

    public static final Supplier<SoundEvent> BCG_WALTZ_FOR_THE_LILIES = registerSoundEvent("waltz_for_the_lilies");
    public static final ResourceKey<JukeboxSong> BCG_WALTZ_FOR_THE_LILIES_KEY = createSong("waltz_for_the_lilies");

    public static final Supplier<SoundEvent> BCG_BLESSINGS = registerSoundEvent("blessings");
    public static final ResourceKey<JukeboxSong> BCG_BLESSINGS_KEY = createSong("blessings");

    public static final Supplier<SoundEvent> BCG_BEGINNING_OF_INFINITY = registerSoundEvent("beginning_of_infinity");
    public static final ResourceKey<JukeboxSong> BCG_BEGINNING_OF_INFINITY_KEY = createSong("beginning_of_infinity");

    public static final Supplier<SoundEvent> BCG_PLANES_IN_SPACE = registerSoundEvent("planes_in_space");
    public static final ResourceKey<JukeboxSong> BCG_PLANES_IN_SPACE_KEY = createSong("planes_in_space");

    public static final Supplier<SoundEvent> BCG_JOE_THEME = registerSoundEvent("joe_theme");
    public static final ResourceKey<JukeboxSong> BCG_JOE_THEME_KEY = createSong("joe_theme");

    public static final Supplier<SoundEvent> BCG_VOYAGERS = registerSoundEvent("voyagers");
    public static final ResourceKey<JukeboxSong> BCG_VOYAGERS_KEY = createSong("voyagers");

    public static final Supplier<SoundEvent> BCG_DEPARTURE = registerSoundEvent("departure");
    public static final ResourceKey<JukeboxSong> BCG_DEPARTURE_KEY = createSong("departure");

    public static final Supplier<SoundEvent> BCG_ARRIVAL = registerSoundEvent("arrival");
    public static final ResourceKey<JukeboxSong> BCG_ARRIVAL_KEY = createSong("arrival");

    public static final Supplier<SoundEvent> MAYVIEW_THEME_MUSIC = registerSoundEvent("mayview_theme");
    public static final ResourceKey<JukeboxSong> MAYVIEW_THEME_MUSIC_KEY = createSong("mayview_theme");

    public static final Supplier<SoundEvent> MAYVIEW_JUNG = registerSoundEvent("jung");
    public static final ResourceKey<JukeboxSong> MAYVIEW_JUNG_KEY = createSong("jung");

    public static final Supplier<SoundEvent> MAYVIEW_IMPROVISATION = registerSoundEvent("improvisation");
    public static final ResourceKey<JukeboxSong> MAYVIEW_IMPROVISATION_KEY = createSong("improvisation");

    private static ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(Mayviewmusic.MOD_ID, name));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Mayviewmusic.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
