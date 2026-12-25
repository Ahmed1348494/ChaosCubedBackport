package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SlimeEntityRenderer;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import net.minecraft.util.Identifier;

public final class SulfurCubeRenderer extends SlimeEntityRenderer {
    private static final Identifier TEXTURE =
            Identifier.of("chaoscubedbackport", "textures/entity/sulfur_cube.png");

    public SulfurCubeRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(SlimeEntityRenderState state) {
        return TEXTURE;
    }
}
