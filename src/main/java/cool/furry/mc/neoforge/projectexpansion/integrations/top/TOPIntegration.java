package cool.furry.mc.neoforge.projectexpansion.integrations.top;

import com.yaskulsky.equivox.integration.IntegrationHelper;
import net.neoforged.fml.InterModComms;
import net.neoforged.fml.event.lifecycle.InterModEnqueueEvent;

public class TOPIntegration {
    public static void sendIMC(@SuppressWarnings("unused") InterModEnqueueEvent event) {
        InterModComms.sendTo(IntegrationHelper.TOP_MODID, "getTheOneProbe", ProbeInfoProvider::new);
    }
}