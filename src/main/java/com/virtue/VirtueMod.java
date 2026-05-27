package com.virtue;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.virtue.item.VirtueBookItem;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(VirtueMod.MODID)


public class VirtueMod {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "virtue";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> VIRTUE_BOOK =
            ITEMS.register("virtue_book",
                    () -> new VirtueBookItem(new Item.Properties()));



    public VirtueMod(FMLJavaModLoadingContext context)
    {

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
        ITEMS.register(context.getModEventBus());

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

    }
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

        LOGGER.info("Virtue Mod Loaded");
    }
}



