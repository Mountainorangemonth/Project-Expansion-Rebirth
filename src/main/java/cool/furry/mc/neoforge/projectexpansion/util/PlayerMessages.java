package cool.furry.mc.neoforge.projectexpansion.util;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

/**
 * Bridges the removed Player#displayClientMessage(Component, boolean) API (MC 26.1)
 * onto sendOverlayMessage (action bar, overlay=true) / sendSystemMessage (chat).
 */
public final class PlayerMessages {
	private PlayerMessages() {
	}

	public static void display(Player player, Component message, boolean overlay) {
		if (overlay) {
			player.sendOverlayMessage(message);
		} else {
			player.sendSystemMessage(message);
		}
	}
}
