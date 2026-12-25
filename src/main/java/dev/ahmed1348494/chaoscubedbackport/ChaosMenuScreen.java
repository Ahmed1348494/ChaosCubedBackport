package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class ChaosMenuScreen extends Screen {
    public ChaosMenuScreen() {
        super(Text.translatable("screen.chaoscubedbackport.menu.title"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu.flight"),
                button -> {
                    if (this.client != null && this.client.player != null
                            && this.client.isInSingleplayer()) {
                        this.client.player.networkHandler.sendChatCommand("gamemode creative");
                        button.setMessage(Text.translatable("screen.chaoscubedbackport.menu.flight_sent"));
                    } else {
                        button.setMessage(Text.translatable("screen.chaoscubedbackport.menu.flight_singleplayer"));
                    }
                }
        ).dimensions(centerX - 110, centerY - 30, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu.training"),
                button -> {
                    if (this.client != null && this.client.player != null
                            && this.client.isInSingleplayer()) {
                        this.client.player.networkHandler.sendChatCommand(
                                "effect give @s minecraft:speed 60 1 true");
                        this.client.player.networkHandler.sendChatCommand(
                                "effect give @s minecraft:jump_boost 60 1 true");
                        button.setMessage(Text.translatable("screen.chaoscubedbackport.menu.training_enabled"));
                    } else {
                        button.setMessage(Text.translatable("screen.chaoscubedbackport.menu.training_singleplayer"));
                    }
                }
        ).dimensions(centerX - 110, centerY, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu.close"),
                button -> this.close()
        ).dimensions(centerX - 110, centerY + 35, 220, 20).build());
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
