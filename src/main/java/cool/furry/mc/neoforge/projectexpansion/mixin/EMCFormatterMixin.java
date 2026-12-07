package cool.furry.mc.neoforge.projectexpansion.mixin;

import cool.furry.mc.neoforge.projectexpansion.util.EMCFormat;
import com.yaskulsky.equivox.utils.EMCHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// This mixin changes ProjectE's formatting to ours. 26.1: the formatter field is private in EMCHelper,
// so instead of shadowing it we replace the results of the three formatEmc overloads.
@SuppressWarnings("unused")
@Mixin(value = EMCHelper.class, remap = false)
public class EMCFormatterMixin {
    @Inject(at = @At("HEAD"), method = "formatEmc(Ljava/lang/Number;)Ljava/lang/String;", cancellable = true)
    private static void pe$formatNumber(Number emc, CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(EMCFormat.INSTANCE.format(emc));
    }

    @Inject(at = @At("HEAD"), method = "formatEmc(D)Ljava/lang/String;", cancellable = true)
    private static void pe$formatDouble(double emc, CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(EMCFormat.INSTANCE.format(emc));
    }

    @Inject(at = @At("HEAD"), method = "formatEmc(J)Ljava/lang/String;", cancellable = true)
    private static void pe$formatLong(long emc, CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(EMCFormat.INSTANCE.format(emc));
    }
}
