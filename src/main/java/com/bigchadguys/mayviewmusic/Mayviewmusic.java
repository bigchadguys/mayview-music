package com.bigchadguys.mayviewmusic;

import com.bigchadguys.mayviewmusic.item.ModItems;
import com.bigchadguys.mayviewmusic.sound.ModSounds;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Mayviewmusic.MOD_ID)
public class Mayviewmusic {
    public static final String MOD_ID = "mayviewmusic";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Mayviewmusic(IEventBus modEventBus, ModContainer modContainer)
    {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        ModSounds.register(modEventBus);
        ModItems.register(modEventBus);
    }

    private void commonSetup(final FMLCommonSetupEvent event){ }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.BCG_WALTZ_FOR_THE_LILIES_MUSIC_DISC);
            event.accept(ModItems.BCG_BLESSINGS_MUSIC_DISC);
            event.accept(ModItems.BCG_BEGINNING_OF_INFINITY_MUSIC_DISC);
            event.accept(ModItems.BCG_PLANES_IN_SPACE_MUSIC_DISC);
            event.accept(ModItems.BCG_JOE_THEME_MUSIC_DISC);
            event.accept(ModItems.BCG_VOYAGERS_MUSIC_DISC);
            event.accept(ModItems.BCG_DEPARTURE_MUSIC_DISC);
            event.accept(ModItems.BCG_ARRIVAL_MUSIC_DISC);
            event.accept(ModItems.MAYVIEW_THEME_MUSIC_DISC);
            event.accept(ModItems.MAYVIEW_JUNG_MUSIC_DISC);
            event.accept(ModItems.MAYVIEW_IMPROVISATION_MUSIC_DISC);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event){ }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {

        }
    }
}
