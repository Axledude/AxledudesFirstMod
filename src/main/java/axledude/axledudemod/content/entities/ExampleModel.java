package axledude.axledudemod.content.entities;

import axledude.axledudemod.Axledudemod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ExampleModel extends GeoModel<ExampleAnimalEntity> {
    @Override
    public ResourceLocation getModelResource(ExampleAnimalEntity anim) {
        return ResourceLocation.fromNamespaceAndPath(Axledudemod.MODID, "geo/entity/example_animal.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ExampleAnimalEntity anim) {
        return ResourceLocation.fromNamespaceAndPath(Axledudemod.MODID, "textures/entity/example_animal.png");
    }

    @Override
    public ResourceLocation getAnimationResource(ExampleAnimalEntity anim) {
        return ResourceLocation.fromNamespaceAndPath(Axledudemod.MODID, "animations/entity/example_animal.animation.json");
    }
}
