package me.kctops6.mossclump;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MossClump.MODID)
public class MossClump {
    public static final String MODID = "mossclump";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MossClump() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Fix: Added "ModItems." before ITEMS
        ModItems.ITEMS.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        // This registers the Shearing logic in your ModEvents class
        MinecraftForge.EVENT_BUS.register(ModEvents.class);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.MOSS_CLUMP);
        }
    }
}