package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SlimeEntityRenderer;
import net.minecraft.util.Identifier;

/**
 * Uses Minecraft's standard slime rendering path.
 *
 * Keeping this renderer on the vanilla path avoids the extra block render-command
 * submission used by the carried-block visual. The Sulfur Cube still absorbs and
 * stores blocks; only the optional carried-block overlay is omitted for now.
 */
public final class SulfurCubeRenderer extends SlimeEntityRenderer {
    private static final Identifier TEXTURE =
            Identifier.of("chaoscubedbackport", "textures/entity/sulfur_cube.png");

    public SulfurCubeRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(net.minecraft.client.render.entity.state.SlimeEntityRenderState state) {
        return TEXTURE;
    }
}
