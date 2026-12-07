package cool.furry.mc.neoforge.projectexpansion.registries;

import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.capability.CapabilityAlchemicalBookLocations.AlchemicalBookLocationData;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class AttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> Registry = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Main.MOD_ID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<AlchemicalBookLocationData>> ALCHEMICAL_BOOK_LOCATIONS = Registry.register("alchemical_book_locations",
            () -> AttachmentType.builder(AlchemicalBookLocationData::new)
                    .serialize(new net.neoforged.neoforge.attachment.IAttachmentSerializer<AlchemicalBookLocationData>() {
                        @Override
                        public AlchemicalBookLocationData read(net.neoforged.neoforge.attachment.IAttachmentHolder holder, net.minecraft.world.level.storage.ValueInput input) {
                            return input.read("data", AlchemicalBookLocationData.CODEC).orElseGet(AlchemicalBookLocationData::new);
                        }

                        @Override
                        public boolean write(AlchemicalBookLocationData data, net.minecraft.world.level.storage.ValueOutput output) {
                            output.store("data", AlchemicalBookLocationData.CODEC, data);
                            return true;
                        }
                    })
                    .copyHandler(AlchemicalBookLocationData::copy)
                    .copyOnDeath()
                    .build()
    );
}
