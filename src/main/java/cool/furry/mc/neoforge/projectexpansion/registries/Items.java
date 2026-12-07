package cool.furry.mc.neoforge.projectexpansion.registries;

import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.item.*;
import cool.furry.mc.neoforge.projectexpansion.util.ItemProps;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public class Items {
    public static final DeferredRegister<Item> Registry = DeferredRegister.create(Registries.ITEM, Main.MOD_ID);

    public static final DeferredHolder<Item, ItemFinalStarShard> FINAL_STAR_SHARD = register("final_star_shard", ItemFinalStarShard::new);
    public static final DeferredHolder<Item, ItemFinalStar> FINAL_STAR = register("final_star", ItemFinalStar::new);
    public static final DeferredHolder<Item, ItemMatterUpgrader> MATTER_UPGRADER = register("matter_upgrader", ItemMatterUpgrader::new);
    public static final DeferredHolder<Item, ItemInfiniteFuel> INFINITE_FUEL = register("infinite_fuel", ItemInfiniteFuel::new);
    public static final DeferredHolder<Item, ItemInfiniteSteak> INFINITE_STEAK = register("infinite_steak", ItemInfiniteSteak::new);
    public static final DeferredHolder<Item, BlockItem> TRANSMUTATION_INTERFACE = register("transmutation_interface", () -> new BlockItem(Blocks.TRANSMUTATION_INTERFACE.get(), ItemProps.block().rarity(Rarity.EPIC).fireResistant()));
    public static final DeferredHolder<Item, BlockItem> COMPACT_SUN = register("compact_sun", () -> new BlockItem(Blocks.COMPACT_SUN.get(), ItemProps.block().rarity(Rarity.EPIC).fireResistant()));
    public static final DeferredHolder<Item, ItemKnowledgeSharingBook> KNOWLEDGE_SHARING_BOOK = register("knowledge_sharing_book", ItemKnowledgeSharingBook::new);
    public static final DeferredHolder<Item, ItemAlchemicalBook> BASIC_ALCHEMICAL_BOOK = register("basic_alchemical_book", () -> new ItemAlchemicalBook(ItemAlchemicalBook.Tier.BASIC));
    public static final DeferredHolder<Item, ItemAlchemicalBook> ADVANCED_ALCHEMICAL_BOOK = register("advanced_alchemical_book", () -> new ItemAlchemicalBook(ItemAlchemicalBook.Tier.ADVANCED));
    public static final DeferredHolder<Item, ItemAlchemicalBook> MASTER_ALCHEMICAL_BOOK = register("master_alchemical_book", () -> new ItemAlchemicalBook(ItemAlchemicalBook.Tier.MASTER));
    public static final DeferredHolder<Item, ItemAlchemicalBook> ARCANE_ALCHEMICAL_BOOK = register("arcane_alchemical_book", () -> new ItemAlchemicalBook(ItemAlchemicalBook.Tier.ARCANE));
    public static final DeferredHolder<Item, BlockItem> CONDENSER_MK3 = register("condenser_mk3", () -> new BlockItem(Blocks.CONDENSER_MK3.get(), ItemProps.block().fireResistant()));
    public static final DeferredHolder<Item, ItemArcaneTransmutationTablet> ARCANE_TRANSMUTATION_TABLET = register("arcane_transmutation_tablet", ItemArcaneTransmutationTablet::new);

    /**
     * Registers an item and exposes its registry key to {@link ItemProps} for the duration of construction, so
     * the item classes can build their {@link Item.Properties} through {@link ItemProps#current()}.
     */
    public static <T extends Item> DeferredHolder<Item, T> register(String name, Supplier<T> supplier) {
        return Registry.register(name, identifier -> {
            ItemProps.push(ItemProps.key(identifier));
            try {
                return supplier.get();
            } finally {
                ItemProps.pop();
            }
        });
    }
}
