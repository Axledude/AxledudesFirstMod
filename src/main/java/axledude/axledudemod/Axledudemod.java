package axledude.axledudemod;

import axledude.axledudemod.content.entities.ExampleAnimalEntity;
import axledude.axledudemod.registry.AMBlocks;
import axledude.axledudemod.registry.AMCreativeTabs;
import axledude.axledudemod.registry.AMEntityTypes;
import axledude.axledudemod.registry.AMItems;
import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Axledudemod.MODID)
public class Axledudemod {
    public static final String MODID = "axledudemod";
    private static final Logger LOGGER = LogUtils.getLogger();
    public Axledudemod(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        AMBlocks.BLOCKS.register(modEventBus);
        AMItems.ITEMS.register(modEventBus);
        AMCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        AMEntityTypes.ENTITY_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {}
    private void addCreative(BuildCreativeModeTabContentsEvent event) {}

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {}

    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {}

        @SubscribeEvent
        public static void entityAttributeCreation(EntityAttributeCreationEvent event) {
            event.put(AMEntityTypes.EXAMPLE_ENTITY.get(), ExampleAnimalEntity.createAttributes());
        }
    }
}
