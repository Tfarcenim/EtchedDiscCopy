package tfar.etcheddisccopy;

import gg.moonflower.etched.core.registry.EtchedItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

@Mod(value = EtchedDiscCopy.MOD_ID,dist = Dist.CLIENT)
public class EtchedDiscCopyClientNeoForge {
    public EtchedDiscCopyClientNeoForge() {
        NeoForge.EVENT_BUS.addListener(this::onTooltip);
    }

    void onTooltip(ItemTooltipEvent event) {
        List<Component> toolTip = event.getToolTip();
        ItemStack stack = event.getItemStack();
        if (stack.is(EtchedItems.ETCHED_MUSIC_DISC) && stack.has(RegistryItems.GENERATION)) {
            int generation = stack.get(RegistryItems.GENERATION);
            toolTip.add(Component.translatable("book.generation." + generation).withStyle(ChatFormatting.GRAY));
        }
    }
}
