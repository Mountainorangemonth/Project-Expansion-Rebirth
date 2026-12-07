package cool.furry.mc.neoforge.projectexpansion.util;

import org.jetbrains.annotations.Nullable;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

/**
 * Bridges the 26.1 ResourceHandler capability to the legacy IItemHandler view used by this mod.
 */
public final class ItemHandlerCompat {
    private ItemHandlerCompat() {}

    public static @Nullable IItemHandler of(@Nullable ResourceHandler<ItemResource> handler) {
        return handler == null ? null : IItemHandler.of(handler);
    }
}
