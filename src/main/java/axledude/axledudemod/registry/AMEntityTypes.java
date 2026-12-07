package axledude.axledudemod.registry;

import axledude.axledudemod.Axledudemod;
import axledude.axledudemod.content.entities.ExampleAnimalEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Animal;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AMEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Axledudemod.MODID);

    public static final Supplier<EntityType<ExampleAnimalEntity>> EXAMPLE_ENTITY = ENTITY_TYPES.register("example_animal_entity", () ->
            EntityType.Builder.of(ExampleAnimalEntity::new, MobCategory.CREATURE)
                    .sized(2,2)
                    .build("example_animal_entity"));
}
