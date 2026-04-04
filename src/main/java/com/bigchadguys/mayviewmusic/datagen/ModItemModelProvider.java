package com.bigchadguys.mayviewmusic.datagen;

import com.bigchadguys.mayviewmusic.Mayviewmusic;
import com.bigchadguys.mayviewmusic.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Mayviewmusic.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.BCG_WALTZ_FOR_THE_LILIES_MUSIC_DISC.get());
        basicItem(ModItems.BCG_BLESSINGS_MUSIC_DISC.get());
        basicItem(ModItems.BCG_BEGINNING_OF_INFINITY_MUSIC_DISC.get());
        basicItem(ModItems.BCG_PLANES_IN_SPACE_MUSIC_DISC.get());
        basicItem(ModItems.BCG_JOE_THEME_MUSIC_DISC.get());
        basicItem(ModItems.BCG_VOYAGERS_MUSIC_DISC.get());
        basicItem(ModItems.BCG_DEPARTURE_MUSIC_DISC.get());
        basicItem(ModItems.BCG_ARRIVAL_MUSIC_DISC.get());
        basicItem(ModItems.MAYVIEW_THEME_MUSIC_DISC.get());
        basicItem(ModItems.MAYVIEW_JUNG_MUSIC_DISC.get());
        basicItem(ModItems.MAYVIEW_IMPROVISATION_MUSIC_DISC.get());
    }
}
