package cool.furry.mc.neoforge.projectexpansion.gui.container.slots;

import com.yaskulsky.equivox.gameObjs.container.inventory.TransmutationInventory;
import com.yaskulsky.equivox.gameObjs.container.slots.transmutation.SlotOutput;

public class PXOutputSlot extends SlotOutput {
    protected final TransmutationInventory inv;
    public PXOutputSlot(TransmutationInventory inv, int index, int x, int y) {
        super(inv, index, x, y);
        this.inv = inv;
    }
}
