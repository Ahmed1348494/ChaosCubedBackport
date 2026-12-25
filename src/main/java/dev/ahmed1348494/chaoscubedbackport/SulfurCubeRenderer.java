package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SlimeEntityRenderer;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.util.Identifier;

public final class SulfurCubeRenderer extends SlimeEntityRenderer {
    private static final Identifier TEXTURE =
            Identifier.of("chaoscubedbackport", "textures/entity/sulfur_cube.png");
    private static final int FULL_BRIGHT = 0x00F000F0;

    public SulfurCubeRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(SlimeEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public SlimeEntityRenderState createRenderState() {
        return new SulfurCubeRenderState();
    }

    @Override
    public void updateRenderState(SlimeEntity entity, SlimeEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        if (state instanceof SulfurCubeRenderState cubeState && entity instanceof SulfurCubeEntity sulfurCube) {
            cubeState.heldBlock = sulfurCube.getAbsorbedBlock().getDefaultState();
        }
    }

    @Override
    public void render(SlimeEntityRenderState state, MatrixStack matrices,
                       OrderedRenderCommandQueue queue, CameraRenderState cameraState) {
        super.render(state, matrices, queue, cameraState);
        if (!(state instanceof SulfurCubeRenderState cubeState) || cubeState.heldBlock.isAir()) {
            return;
        }

        // Submit the carried block just above the cube, centered and scaled down.
        matrices.push();
        matrices.translate(0.0, 1.05, 0.0);
        matrices.scale(0.36F, 0.36F, 0.36F);
        matrices.translate(-0.5, 0.0, -0.5);
        queue.submitBlock(matrices, cubeState.heldBlock, FULL_BRIGHT, 0, 0);
        matrices.pop();
    }

    private static final class SulfurCubeRenderState extends SlimeEntityRenderState {
        private BlockState heldBlock = Blocks.AIR.getDefaultState();
    }
}
