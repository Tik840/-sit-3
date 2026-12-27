package de.sitmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;

public class SitMod implements ClientModInitializer {
    public static boolean sitting = false;
    private static Vec3 sitPos;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) ->
            dispatcher.register(ClientCommandManager.literal("sit").executes(ctx -> {
                sitting = !sitting;
                sitPos = ctx.getSource().getPlayer().position();
                ctx.getSource().sendFeedback(Component.literal(sitting ? "Du sitzt jetzt." : "Du stehst wieder."));
                return 1;
            })));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!sitting) return;
            if (client.player == null || client.player.isShiftKeyDown()
                    || client.player.position().distanceToSqr(sitPos) > 0.01) {
                sitting = false;
            }
        });
    }
}
