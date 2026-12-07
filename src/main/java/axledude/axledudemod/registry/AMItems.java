package axledude.axledudemod.registry;

import axledude.axledudemod.Axledudemod;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.SpawnData;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AMItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Axledudemod.MODID);


    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", new Item.Properties().food(new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f).build()));

    public static final DeferredItem<SpawnEggItem> EXAMPLE_SPAWN_EGG = ITEMS.registerSimpleItem("example_spawn_egg", () -> new SpawnEggItem(AMEntityTypes.EXAMPLE_ENTITY.get(), , , new Item.Properties()));

    //==================================================================================================================================================================
    //      Block Items:
    //==================================================================================================================================================================

    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", AMBlocks.EXAMPLE_BLOCK);
}
