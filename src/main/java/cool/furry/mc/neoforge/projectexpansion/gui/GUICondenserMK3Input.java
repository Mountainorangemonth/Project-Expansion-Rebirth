package cool.furry.mc.neoforge.projectexpansion.gui;

import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.gui.container.ContainerCondenserMK3Input;
import com.yaskulsky.equivox.gameObjs.gui.PEContainerScreen;
import com.yaskulsky.equivox.gameObjs.gui.PEGuiGraphics;
import com.yaskulsky.equivox.utils.EMCHelper;
import com.yaskulsky.equivox.utils.TransmutationEMCFormatter;
import com.yaskulsky.equivox.utils.text.PELang;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class GUICondenserMK3Input extends PEContainerScreen<ContainerCondenserMK3Input> {
    public GUICondenserMK3Input(ContainerCondenserMK3Input container, Inventory playerInventory, Component title) {
        super(container, playerInventory, title, 255, 233);
    }

    protected Identifier getTexture() {
        return Main.rl("textures/gui/condenser_mk3_input.png");
    }

    @Override
    protected void peExtractBackground(GuiGraphicsExtractor graphics, float partialTicks, int x, int y) {
        PEGuiGraphics.blit(graphics, getTexture(), leftPos, topPos, 0, 0, imageWidth, imageHeight);
        int progress = menu.getProgressScaled();
        PEGuiGraphics.blit(graphics, getTexture(), leftPos + 33, topPos + 10, 0, 235, progress, 10);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int x, int y) {
        //Don't render title or inventory as we don't have space
        long toDisplay = Math.min(menu.displayEmc.get(), menu.requiredEmc.get());
        Component emc = TransmutationEMCFormatter.formatEMC(toDisplay);
        graphics.text(font, emc, 140, 10, PEGuiGraphics.LABEL_COLOR, false);
    }

    @Override
    protected void extractTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        long toDisplay = Math.min(menu.displayEmc.get(), menu.requiredEmc.get());
        if (toDisplay >= 1e12) {
            int emcLeft = 140 + leftPos;
            int emcRight = emcLeft + 110;
            int emcTop = 6 + topPos;
            int emcBottom = emcTop + 15;
            if (mouseX > emcLeft && mouseX < emcRight && mouseY > emcTop && mouseY < emcBottom) {
                graphics.setTooltipForNextFrame(PELang.EMC_TOOLTIP.translate(EMCHelper.formatEmc(toDisplay)), mouseX, mouseY);
                return;
            }
        }
        super.extractTooltip(graphics, mouseX, mouseY);
    }
}
