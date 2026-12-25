package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class ChaosMenuScreen extends Screen {
    public ChaosMenuScreen() {
        super(Text.literal("Chaos Menu"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Flight: use Creative Mode"),
                button -> {
                    if (this.client != null && this.client.player != null
                            && this.client.isInSingleplayer()) {
                        this.client.player.networkHandler.sendChatCommand("gamemode creative");
                        button.setMessage(Text.literal("Flight enabled - Creative Mode"));
                    } else {
                        button.setMessage(Text.literal("Flight is available in your own singleplayer world"));
                    }
                }
        ).dimensions(centerX - 105, centerY - 30, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Training: coming soon"),
                button -> button.setMessage(Text.literal("Practice targets are planned for a later update"))
        ).dimensions(centerX - 105, centerY, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                button -> this.close()
        ).dimensions(centerX - 105, centerY + 35, 210, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title,
                this.width / 2, this.height / 2 - 65, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
