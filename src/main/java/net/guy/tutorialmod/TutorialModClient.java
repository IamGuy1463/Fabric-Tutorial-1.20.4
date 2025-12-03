package net.guy.tutorialmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class TutorialModClient implements ClientModInitializer {
    private static boolean applied = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (!applied && client.options != null) {
                client.options.getGamma().setValue(0.0);
                applied = true;
            }
        });
    }
}
