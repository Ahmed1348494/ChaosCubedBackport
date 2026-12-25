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
        int buttonWidth = Math.min(140, (this.width - 30) / 2);
        int leftX = (this.width - (buttonWidth * 2 + 10)) / 2;
        int rightX = leftX + buttonWidth + 10;
        int firstY = this.height / 2 - 42;

        addCommandButton(leftX, firstY, buttonWidth, "flight", "chaosflight");
        addCommandButton(rightX, firstY, buttonWidth, "survival", "gamemode survival");
        addTrainingButton(leftX, firstY + 25, buttonWidth);
        addCommandButton(rightX, firstY + 25, buttonWidth, "night_vision",
                "effect give @s minecraft:night_vision 999999 0 true");
        addCommandButton(leftX, firstY + 50, buttonWidth, "fire_resistance",
                "effect give @s minecraft:fire_resistance 999999 0 true");
        addCommandButton(rightX, firstY + 50, buttonWidth, "heal",
                "effect give @s minecraft:instant_health 1 1 true");
        addCommandButton(leftX, firstY + 75, buttonWidth, "clear_effects",
                "effect clear @s");
        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu.close"),
                button -> this.close()
        ).dimensions(rightX, firstY + 75, buttonWidth, 20).build());
    }

    private void addCommandButton(int x, int y, int width, String key, String command) {
        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu." + key),
                button -> {
                    if (this.client != null && this.client.player != null
                            && this.client.isInSingleplayer()) {
                        this.client.player.networkHandler.sendChatCommand(command);
                        button.setMessage(Text.translatable(
                                "screen.chaoscubedbackport.menu.command_sent"));
                    } else {
                        button.setMessage(Text.translatable(
                                "screen.chaoscubedbackport.menu.singleplayer_only"));
                    }
                }
        ).dimensions(x, y, width, 20).build());
    }

    private void addTrainingButton(int x, int y, int width) {
        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("screen.chaoscubedbackport.menu.training"),
                button -> {
                    if (this.client != null && this.client.player != null
                            && this.client.isInSingleplayer()) {
                        this.client.player.networkHandler.sendChatCommand(
                                "effect give @s minecraft:speed 60 1 true");
                        this.client.player.networkHandler.sendChatCommand(
                                "effect give @s minecraft:jump_boost 60 1 true");
                        button.setMessage(Text.translatable(
                                "screen.chaoscubedbackport.menu.command_sent"));
                    } else {
                        button.setMessage(Text.translatable(
                                "screen.chaoscubedbackport.menu.singleplayer_only"));
                    }
                }
        ).dimensions(x, y, width, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title,
                this.width / 2, this.height / 2 - 72, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
