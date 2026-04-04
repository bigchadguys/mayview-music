package com.bigchadguys.mayviewmusic.item;

import com.bigchadguys.mayviewmusic.Mayviewmusic;
import com.bigchadguys.mayviewmusic.sound.ModSounds;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Mayviewmusic.MOD_ID);

    // BigChadGuys Music Discs
    public static final DeferredItem<Item> BCG_WALTZ_FOR_THE_LILIES_MUSIC_DISC = ITEMS.registerItem("waltz_for_the_lilies_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_WALTZ_FOR_THE_LILIES_KEY)));
    public static final DeferredItem<Item> BCG_BLESSINGS_MUSIC_DISC = ITEMS.registerItem("blessings_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_BLESSINGS_KEY)));
    public static final DeferredItem<Item> BCG_BEGINNING_OF_INFINITY_MUSIC_DISC = ITEMS.registerItem("beginning_of_infinity_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_BEGINNING_OF_INFINITY_KEY)));
    public static final DeferredItem<Item> BCG_PLANES_IN_SPACE_MUSIC_DISC = ITEMS.registerItem("planes_in_space_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_PLANES_IN_SPACE_KEY)));
    public static final DeferredItem<Item> BCG_JOE_THEME_MUSIC_DISC = ITEMS.registerItem("joe_theme_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_JOE_THEME_KEY)));
    public static final DeferredItem<Item> BCG_VOYAGERS_MUSIC_DISC = ITEMS.registerItem("voyagers_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_VOYAGERS_KEY)));
    public static final DeferredItem<Item> BCG_DEPARTURE_MUSIC_DISC = ITEMS.registerItem("departure_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_DEPARTURE_KEY)));
    public static final DeferredItem<Item> BCG_ARRIVAL_MUSIC_DISC = ITEMS.registerItem("arrival_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.BCG_ARRIVAL_KEY)));

    // Mayview Music Discs
    public static final DeferredItem<Item> MAYVIEW_THEME_MUSIC_DISC = ITEMS.registerItem("mayview_theme_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.MAYVIEW_THEME_MUSIC_KEY)));
    // Placeholder names jung_music_disc and improvisation_music_disc.json, will update when bndf88 updates the song names
    public static final DeferredItem<Item> MAYVIEW_JUNG_MUSIC_DISC = ITEMS.registerItem("jung_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.MAYVIEW_JUNG_KEY)));
    public static final DeferredItem<Item> MAYVIEW_IMPROVISATION_MUSIC_DISC = ITEMS.registerItem("improvisation_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.MAYVIEW_IMPROVISATION_KEY)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
