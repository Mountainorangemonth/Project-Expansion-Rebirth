package cool.furry.mc.neoforge.projectexpansion.rendering;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import cool.furry.mc.neoforge.projectexpansion.Main;
import cool.furry.mc.neoforge.projectexpansion.block.BlockAdvancedAlchemicalChest;
import cool.furry.mc.neoforge.projectexpansion.block.BlockCondenserMK3;
import cool.furry.mc.neoforge.projectexpansion.util.IChestLike;
import com.yaskulsky.equivox.PECore;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

// lovingly "lifted" from ProjectE
// https://github.com/sinkillerj/ProjectE/blob/98aee771bdb09beecf51b5608938d93de6f1afb6/src/main/java/moze_intel/projecte/rendering/ChestRenderer.java
public class ChestRenderer<BE extends BlockEntity & IChestLike> implements BlockEntityRenderer<BE, ChestRenderer.ChestRenderState> {
	private final ModelPart lid;
	private final ModelPart bottom;
	private final ModelPart lock;

	private final BlockEntityType<BE> type;

	public ChestRenderer(BlockEntityRendererProvider.Context context, BlockEntityType<BE> type) {
		this.type = type;
		ModelPart modelpart = context.bakeLayer(ModelLayers.CHEST);
		this.bottom = modelpart.getChild("bottom");
		this.lid = modelpart.getChild("lid");
		this.lock = modelpart.getChild("lock");
	}

	public static class ChestRenderState extends BlockEntityRenderState {
		public float facing;
		public float open;
		public @Nullable Identifier texture;
	}

	@Override
	public ChestRenderState createRenderState() {
		return new ChestRenderState();
	}

	@Override
	public void extractRenderState(BE blockEntity, ChestRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
		if (blockEntity.getLevel() == null || blockEntity.isRemoved()) return;
		var blockState = blockEntity.getLevel().getBlockState(blockEntity.getBlockPos());
		if (!blockEntity.getType().equals(this.type)) return;
		state.facing = -blockState.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot();
		state.open = blockEntity.getOpenNess(partialTicks);
		state.texture = getTexture(blockState.getBlock());
	}

	@Override
	public void submit(ChestRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
		if (state.texture == null) return;
		poseStack.pushPose();
		poseStack.translate(0.5D, 0.5D, 0.5D);
		poseStack.mulPose(Axis.YP.rotationDegrees(state.facing));
		poseStack.translate(-0.5D, -0.5D, -0.5D);
		float lidAngle = 1.0F - state.open;
		lidAngle = 1.0F - lidAngle * lidAngle * lidAngle;
		var renderType = RenderTypes.entityCutout(state.texture);
		lid.xRot = -(lidAngle * ((float) Math.PI / 2F));
		lock.xRot = lid.xRot;
		collector.submitModelPart(lid, poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);
		collector.submitModelPart(lock, poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);
		collector.submitModelPart(bottom, poseStack, renderType, state.lightCoords, OverlayTexture.NO_OVERLAY, null);
		lid.xRot = 0.0F;
		lock.xRot = 0.0F;
		poseStack.popPose();
	}

	private @Nullable Identifier getTexture(Block block) {
		return switch (block) {
			case BlockAdvancedAlchemicalChest chest -> Main.rl(String.format("textures/block/advanced_alchemical_chest/%s.png", chest.getColor().getName()));
			case BlockCondenserMK3 ignored -> PECore.rl("textures/block/condenser_mk1.png");
			default -> null;
		};
	}
}
