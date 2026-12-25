package dev.ahmed1348494.chaoscubedbackport;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class ChaosFlightCommand {
    private ChaosFlightCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("chaosflight")
                        .executes(context -> {
                            if (!(context.getSource().getEntity() instanceof ServerPlayerEntity player)) {
                                return 0;
                            }

                            var abilities = player.getAbilities();
                            boolean enableFlight = !abilities.allowFlying;
                            abilities.allowFlying = enableFlight;
                            abilities.flying = enableFlight;
                            player.sendAbilitiesUpdate();

                            context.getSource().sendFeedback(
                                    () -> Text.translatable(enableFlight
                                            ? "message.chaoscubedbackport.flight_enabled"
                                            : "message.chaoscubedbackport.flight_disabled"),
                                    false
                            );
                            return Command.SINGLE_SUCCESS;
                        })));
    }
}
