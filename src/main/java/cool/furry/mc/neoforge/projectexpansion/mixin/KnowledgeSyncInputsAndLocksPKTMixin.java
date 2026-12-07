package cool.furry.mc.neoforge.projectexpansion.mixin;

import cool.furry.mc.neoforge.projectexpansion.gui.container.ContainerArcaneTransmutationTablet;
import com.yaskulsky.equivox.api.capabilities.IKnowledgeProvider;
import com.yaskulsky.equivox.api.capabilities.PECapabilities;
import com.yaskulsky.equivox.gameObjs.container.inventory.TransmutationInventory;
import com.yaskulsky.equivox.network.packets.to_client.knowledge.KnowledgeSyncInputsAndLocksPKT;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KnowledgeSyncInputsAndLocksPKT.class, remap = false)
public class KnowledgeSyncInputsAndLocksPKTMixin {
    @Shadow
    @Final
    private IKnowledgeProvider.TargetUpdateType updateTargets;

    @Inject(at = @At("HEAD"), method = "handle(Lnet/neoforged/neoforge/network/handling/IPayloadContext;)V")
    public void handle(IPayloadContext context, CallbackInfo ci) {
        Player player = context.player();
        IKnowledgeProvider knowledge = player.getCapability(PECapabilities.KNOWLEDGE_CAPABILITY);
        if (knowledge != null) {
            if (updateTargets != IKnowledgeProvider.TargetUpdateType.NONE && player.containerMenu instanceof ContainerArcaneTransmutationTablet container) {
                TransmutationInventory transmutationInventory = container.transmutationInventory;
                if (updateTargets == IKnowledgeProvider.TargetUpdateType.ALL) {
                    transmutationInventory.updateClientTargets(false);
                } else {
                    transmutationInventory.checkForUpdates();
                }
            }
        }
    }
}
