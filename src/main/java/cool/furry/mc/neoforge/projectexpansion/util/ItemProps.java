package cool.furry.mc.neoforge.projectexpansion.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/**
 * Supplies {@link Item.Properties} that already carry the registry key of the item being created.
 * <p>
 * Since Minecraft 26.1 an {@link Item} must know its own id while it is being constructed, so every item
 * has to receive properties created through {@link #current()} instead of a bare {@code new Item.Properties()}.
 * The registries push the key for the entry they are about to build and pop it afterwards.
 */
public final class ItemProps {
    private static final ThreadLocal<ResourceKey<Item>> CURRENT = new ThreadLocal<>();

    private ItemProps() {
    }

    /**
     * @return new item properties bound to the item currently being registered, or plain properties when
     * the item is built outside of registration.
     */
    public static Item.Properties current() {
        ResourceKey<Item> key = CURRENT.get();
        return key == null ? new Item.Properties() : new Item.Properties().setId(key);
    }

    /**
     * Properties for a {@link net.minecraft.world.item.BlockItem}.
     * <p>
     * Block items no longer default to the {@code block.} translation prefix, so a BlockItem built
     * without {@code useBlockDescriptionPrefix()} shows its raw translation key instead of a name.
     */
    public static Item.Properties block() {
        return current().useBlockDescriptionPrefix();
    }

    public static void push(ResourceKey<Item> key) {
        CURRENT.set(key);
    }

    public static void pop() {
        CURRENT.remove();
    }

    public static ResourceKey<Item> key(Identifier identifier) {
        return ResourceKey.create(Registries.ITEM, identifier);
    }
}
