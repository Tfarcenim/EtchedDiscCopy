package tfar.etcheddisccopy;


import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(EtchedDiscCopy.MOD_ID)
public class EtchedDiscCopyNeoForge {

    public EtchedDiscCopyNeoForge(IEventBus eventBus) {
        eventBus.addListener(this::register);
        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        EtchedDiscCopy.init();

    }

    void register(RegisterEvent event) {
        if (event.getRegistry() == BuiltInRegistries.RECIPE_SERIALIZER) {
            Registry.register(BuiltInRegistries.RECIPE_SERIALIZER,
                    ResourceLocation.fromNamespaceAndPath(EtchedDiscCopy.MOD_ID,"crafting_special_disccloning"),
                    DiscCopyRecipe.SERIALIZER);
        }
    }
}