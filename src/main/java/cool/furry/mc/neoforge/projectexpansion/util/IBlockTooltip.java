package cool.furry.mc.neoforge.projectexpansion.util;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/** Blocks cannot override item tooltips in 26.1; they implement this and the tooltip event dispatches. */
public interface IBlockTooltip {
    void addTooltip(ItemStack stack, Consumer<Component> tooltip);
}
