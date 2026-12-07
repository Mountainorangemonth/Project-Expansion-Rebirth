package cool.furry.mc.neoforge.projectexpansion.item;

import cool.furry.mc.neoforge.projectexpansion.util.ItemProps;
import cool.furry.mc.neoforge.projectexpansion.gui.container.ContainerArcaneTransmutationTablet;
import cool.furry.mc.neoforge.projectexpansion.util.ContainerData;
import cool.furry.mc.neoforge.projectexpansion.util.ITransmutationTablet;
import cool.furry.mc.neoforge.projectexpansion.util.Lang;
import com.yaskulsky.equivox.api.capabilities.IKnowledgeProvider;
import com.yaskulsky.equivox.api.capabilities.PECapabilities;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ItemArcaneTransmutationTablet extends Item implements ITransmutationTablet {
    public ItemArcaneTransmutationTablet() {
        super(ItemProps.current().rarity(Rarity.RARE).stacksTo(1).fireResistant());
    }

    
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, net.minecraft.world.item.component.TooltipDisplay display, java.util.function.Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, display, consumer, tooltipFlag);
        consumer.accept(Lang.Items.ARCANE_TRANSMUTATION_TABLET_TOOLTIP.translateColored(ChatFormatting.GRAY));
        consumer.accept(Lang.SEE_WIKI.translateColored(ChatFormatting.AQUA));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            openContainer(player, hand, player.getInventory().getSelectedSlot());
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void openContainer(Player player, InteractionHand hand, int selected) {
        player.openMenu(new Provider(hand), (buf) -> ContainerData.inHand(buf, hand, selected));
    }

    @Override
    public void openContainer(Player player) {
        player.openMenu(new Provider(null), ContainerData::noHand);
    }

    private record Provider(@Nullable InteractionHand hand) implements MenuProvider {
        @Nullable
        @Override
        public AbstractContainerMenu createMenu(int windowId, Inventory inventory, Player player) {
            IKnowledgeProvider provider = player.getCapability(PECapabilities.KNOWLEDGE_CAPABILITY);
            if (provider == null) return null;
            return new ContainerArcaneTransmutationTablet(windowId, inventory, provider, hand, inventory.getSelectedSlot());
        }

        @Override
        public Component getDisplayName() {
            return Lang.GUI.ARCANE_TRANSMUTATION_TABLET.translate();
        }

    }
}
