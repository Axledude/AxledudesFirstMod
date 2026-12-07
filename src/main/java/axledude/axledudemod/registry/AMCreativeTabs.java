package axledude.axledudemod.registry;

import axledude.axledudemod.Axledudemod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AMCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Axledudemod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AXLEDUDE_ITEMS = CREATIVE_MODE_TABS.register("axledude_items", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.axledudemod"))
        .icon(() -> AMItems.EXAMPLE_ITEM.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            output.accept(AMItems.EXAMPLE_ITEM.get());
    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AXLEDUDE_BLOCKS = CREATIVE_MODE_TABS.register("axledude_blocks", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.axledudemod"))
        .icon(() -> AMItems.EXAMPLE_BLOCK_ITEM.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            output.accept(AMItems.EXAMPLE_BLOCK_ITEM.get());
    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AXLEDUDE_SPAWN_EGGS = CREATIVE_MODE_TABS.register("axledude_spawn_eggs", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.axledudemod"))
        .icon(() -> AMItems.EXAMPLE_SPAWN_EGG.get().getDefaultInstance())
        .displayItems((parameters, output) -> {
            output.accept(AMItems.EXAMPLE_BLOCK_ITEM.get());
    }).build());

}
