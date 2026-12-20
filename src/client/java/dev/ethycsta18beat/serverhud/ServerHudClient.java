package dev.ethycsta18beat.serverhud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class ServerHudClient implements ClientModInitializer {
    private static final Identifier HUD_ID =
            Identifier.fromNamespaceAndPath("serverhud", "server_ip");

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(HUD_ID, (graphics, deltaTracker) -> {
            Minecraft minecraft = Minecraft.getInstance();
            var server = minecraft.getCurrentServer();

            if (minecraft.player == null || server == null) {
                return;
            }

            String address = server.ip;
            if (address == null || address.isBlank()) {
                return;
            }

            int x = graphics.guiWidth() - minecraft.font.width(address) - 5;
            graphics.text(minecraft.font, address, x, 5, 0xFFFFFFFF);
        });
    }
}
