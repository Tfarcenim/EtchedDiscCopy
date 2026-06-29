package tfar.etcheddisccopy.mixin;

import tfar.etcheddisccopy.EtchedDiscCopy;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    
    @Inject(at = @At("TAIL"), method = "<init>")
    private void init(CallbackInfo info) {
        
        EtchedDiscCopy.LOG.info("This line is printed by an example mod common mixin!");
        EtchedDiscCopy.LOG.info("MC Version: {}", Minecraft.getInstance().getVersionType());
    }
}