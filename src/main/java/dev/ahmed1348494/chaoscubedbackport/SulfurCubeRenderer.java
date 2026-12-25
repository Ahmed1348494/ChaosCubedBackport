package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SlimeEntityRenderer;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.util.Identifier;

public final class SulfurCubeRenderer extends SlimeEntityRenderer {
    private static final Identifier TEXTURE =
            Identifier.of("chaoscubedbackport", "textures/entity/sulfur_cube.png");
    private final BlockRenderManager blockRenderManager;

    public SulfurCubeRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.blockRenderManager = context.getBlockRenderManager();
    }

    @Override
    public Identifier getTexture(SlimeEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public void render(SlimeEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
        if (entity instanceof SulfurCubeEntity cube && cube.hasAbsorbedBlock()) {
            BlockState state = cube.getAbsorbedBlock().getDefaultState();
            matrices.push();
            matrices.translate(0.0, 1.05, 0.0);
            matrices.scale(0.45F, 0.45F, 0.45F);
            blockRenderManager.renderBlockAsEntity(
                    state, matrices, vertexConsumers, light, OverlayTexture.DEFAULT_UV
            );
            matrices.pop();
        }
    }
}
