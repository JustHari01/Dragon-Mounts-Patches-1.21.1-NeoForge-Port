package dev.muon.dragon_mounts_patches;

import com.github.kay9.dragonmounts.DMLRegistry;
import com.github.kay9.dragonmounts.dragon.DragonBreed;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public final class DMPJEIPlugin implements IModPlugin {
    private static final IIngredientSubtypeInterpreter<ItemStack> BREED_SUBTYPE = (stack, context) -> {
        Holder<DragonBreed> breed = stack.get(DMLRegistry.DRAGON_BREED_COMPONENT.get());
        return breed == null ? IIngredientSubtypeInterpreter.NONE : breed.getRegisteredName();
    };

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(DragonMountsPatches.MODID, "jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(DMLRegistry.SPAWN_EGG.get(), BREED_SUBTYPE);
        registration.registerSubtypeInterpreter(DMLRegistry.EGG_BLOCK_ITEM.get(), BREED_SUBTYPE);
    }
}
