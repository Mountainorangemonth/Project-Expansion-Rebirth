package cool.furry.mc.neoforge.projectexpansion.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.yaskulsky.equivox.api.proxy.IEMCProxy;
import com.yaskulsky.equivox.emc.FuelMapper;
import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.block.BlockEMCLink;
import cool.furry.mc.neoforge.projectexpansion.util.Matter;
import com.yaskulsky.equivox.utils.WorldHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.loading.FMLEnvironment;

import java.util.List;

/**
 * Development-only diagnostics. Used by the 26.1.2 port to sanity-check the EMC bridge,
 * the fuel map and the registry without needing a client.
 */
public class CommandDevTest {
    public static LiteralArgumentBuilder<CommandSourceStack> getArguments() {
        return Commands.literal("devtest").requires(ignore -> !FMLEnvironment.isProduction())
                .executes(CommandDevTest::handle)
                .then(Commands.literal("links").executes(CommandDevTest::handleLinks));
    }

    /**
     * Places one EMC link per matter tier and reports the item capability each one exposes,
     * which is what a hopper or a pipe mod sees.
     */
    private static int handleLinks(CommandContext<CommandSourceStack> ctx) {
        var level = ctx.getSource().getLevel();
        int i = 0;
        for (Matter matter : Matter.VALUES) {
            BlockEMCLink block = matter.getEMCLink();
            if (block == null) {
                line(ctx, "%s: no block", matter);
                continue;
            }
            BlockPos pos = new BlockPos(200 + i * 2, 64, 200);
            level.setBlock(pos, block.defaultBlockState(), 3);
            BlockEntity blockEntity = level.getBlockEntity(pos);
            var handler = WorldHelper.getCapability(level, Capabilities.Item.BLOCK, pos, level.getBlockState(pos), blockEntity, null);
            line(ctx, "%-8s be=%s itemHandler=%s size=%d", matter,
                    blockEntity == null ? "MISSING" : "ok",
                    handler == null ? "MISSING" : "ok",
                    handler == null ? -1 : handler.size());
            i++;
        }
        return 1;
    }

    private static void line(CommandContext<CommandSourceStack> ctx, String format, Object... args) {
        ctx.getSource().sendSystemMessage(Component.literal(String.format(format, args)));
    }

    @SuppressWarnings({"SameReturnValue", "unused"})
    public static int handle(CommandContext<CommandSourceStack> ctx) {
        IEMCProxy proxy = IEMCProxy.INSTANCE;
        HolderSet<Item> fuels = FuelMapper.getFuelMap();
        int tagged = 0;
        for (var ignored : BuiltInRegistries.ITEM.getTagOrEmpty(com.yaskulsky.equivox.gameObjs.PETags.Items.COLLECTOR_FUEL)) {
            tagged++;
        }
        line(ctx, "collector_fuel_tag_size=%d", tagged);
        line(ctx, "fuel_map_size=%d", fuels.size());
        for (int i = 0; i < fuels.size(); i++) {
            Item item = fuels.get(i).value();
            line(ctx, "  fuel[%d]=%s emc=%d", i, BuiltInRegistries.ITEM.getKey(item), proxy.getValue(item));
        }

        List<String> probes = List.of(
                "minecraft:coal",
                "equivox:alchemical_coal",
                "equivox:mobius_fuel",
                "equivox:aeternalis_fuel",
                "equivox:dark_matter",
                "projectexpansion:magenta_matter",
                "projectexpansion:blue_matter",
                "projectexpansion:final_star",
                "projectexpansion:basic_collector",
                "projectexpansion:pink_fuel_block",
                "projectexpansion:magenta_matter_block",
                "projectexpansion:condenser_mk3",
                "projectexpansion:red_advanced_alchemical_chest",
                "minecraft:stone",
                "projectexpansion:arcane_transmutation_tablet");
        for (String id : probes) {
            Identifier key = Identifier.tryParse(id);
            Item item = BuiltInRegistries.ITEM.getValue(key);
            if (item == null || !BuiltInRegistries.ITEM.containsKey(key)) {
                line(ctx, "emc[%s]=MISSING", id);
                continue;
            }
            ItemStack stack = new ItemStack(item);
            line(ctx, "emc[%s]=%d name=\"%s\"", id, proxy.getValue(item), stack.getHoverName().getString());
        }

        int blocks = 0, items = 0;
        for (Identifier key : BuiltInRegistries.BLOCK.keySet()) {
            if (key.getNamespace().equals(Main.MOD_ID)) blocks++;
        }
        for (Identifier key : BuiltInRegistries.ITEM.keySet()) {
            if (key.getNamespace().equals(Main.MOD_ID)) items++;
        }
        line(ctx, "registered blocks=%d items=%d", blocks, items);
        line(ctx, "recipes=%d", ctx.getSource().getServer().getRecipeManager().getRecipes().size());
        line(ctx, "equivalent_emc_total=?");
        return 1;
    }
}
