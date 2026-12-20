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

            if (minecraft.player == null || minecraft.getCurrentServer() == null) {
                return;
            }

            String address = minecraft.getCurrentServer().ip;
            if (address == null || address.isBlank()) {
                return;
            }

            int textWidth = minecraft.font.width(address);
            int x = graphics.guiWidth() - textWidth - 5;
            graphics.text(minecraft.font, address, x, 5, 0xFFFFFFFF, true);
        });
    }
}
