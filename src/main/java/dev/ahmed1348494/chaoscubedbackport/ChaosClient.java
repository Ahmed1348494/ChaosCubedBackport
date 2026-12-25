package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.SlimeEntityRenderer;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class ChaosClient implements ClientModInitializer {
    private static KeyBinding openMenuKey;

    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        EntityRendererFactories.register(
                ModEntities.SULFUR_CUBE,
                context -> (EntityRenderer<SulfurCubeEntity>) (EntityRenderer<?>)
                        new SlimeEntityRenderer(context)
        );

        KeyBinding.Category category = KeyBinding.Category.create(
                Identifier.of("chaoscubedbackport", "main")
        );
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chaoscubedbackport.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new ChaosMenuScreen());
                }
            }
        });
    }
}
