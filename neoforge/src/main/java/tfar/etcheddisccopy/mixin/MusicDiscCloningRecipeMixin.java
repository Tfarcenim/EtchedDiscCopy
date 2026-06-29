package tfar.etcheddisccopy.mixin;

import gg.moonflower.etched.common.recipe.MusicDiscCloningRecipe;
import gg.moonflower.etched.core.registry.EtchedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.neoforged.neoforge.common.Tags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import tfar.etcheddisccopy.RegistryItems;

@Mixin(MusicDiscCloningRecipe.class)
public class MusicDiscCloningRecipeMixin {

    /**
     * @author tfar
     * @reason tweak disc recipe
     * @see net.minecraft.world.item.crafting.BookCloningRecipe
     */
    @Overwrite
    public ItemStack assemble(CraftingInput container, HolderLookup.Provider registryAccess) {
        ItemStack base = ItemStack.EMPTY;
        ItemStack copy = ItemStack.EMPTY;

        for(int j = 0; j < container.size(); ++j) {
            ItemStack stack = container.getItem(j);
            if (!stack.isEmpty()) {
                if (stack.is(Tags.Items.MUSIC_DISCS)) {
                    if (!base.isEmpty()) {
                        return ItemStack.EMPTY;
                    }

                    base = stack;
                } else {
                    if (!copy.isEmpty()) {
                        return ItemStack.EMPTY;
                    }

                    if (!stack.is(EtchedItems.BLANK_MUSIC_DISC.get())) {
                        return ItemStack.EMPTY;
                    }

                    copy = stack;
                }
            }
        }

        if (!base.isEmpty() && !copy.isEmpty()) {
            ItemStack crafted = base.copyWithCount(1);
            if (base.is(EtchedItems.ETCHED_MUSIC_DISC.get())) {
                int generation = base.getOrDefault(RegistryItems.GENERATION,0);
                if (generation > 1) {
                    return ItemStack.EMPTY;
                } else {
                    generation++;
                    crafted.set(RegistryItems.GENERATION,generation);
                }
            }
            return crafted;
        } else {
            return ItemStack.EMPTY;
        }
    }
}
