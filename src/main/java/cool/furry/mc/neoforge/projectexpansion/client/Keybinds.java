package cool.furry.mc.neoforge.projectexpansion.client;

import com.yaskulsky.equivox.utils.text.PELang;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

public class Keybinds {
    public static boolean REGISTERED = false;
    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath("projectexpansion", "main"));
    public static KeyMapping OPEN_TRANSMUTATION_TABLET;

    public static void register(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        OPEN_TRANSMUTATION_TABLET = new KeyMapping(
                "key.projecte.curios.open_transmutation_tablet",
                GLFW.GLFW_KEY_K,
                CATEGORY
        );
        event.register(OPEN_TRANSMUTATION_TABLET);
        REGISTERED = true;
    }
}
