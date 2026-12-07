package cool.furry.mc.neoforge.projectexpansion.gui;

import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.gui.container.ContainerCondenserMK3Output;
import com.yaskulsky.equivox.gameObjs.gui.PEContainerScreen;
import com.yaskulsky.equivox.gameObjs.gui.PEGuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class GUICondenserMK3Output extends PEContainerScreen<ContainerCondenserMK3Output> {
    public GUICondenserMK3Output(ContainerCondenserMK3Output container, Inventory playerInventory, Component title) {
        super(container, playerInventory, title, 382, 252);
    }

    protected Identifier getTexture() {
        return Main.rl("textures/gui/condenser_mk3_output.png");
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {}

    @Override
    protected void peExtractBackground(GuiGraphicsExtractor graphics, float partialTicks, int x, int y) {
        PEGuiGraphics.blit(graphics, getTexture(), leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
    }
}
