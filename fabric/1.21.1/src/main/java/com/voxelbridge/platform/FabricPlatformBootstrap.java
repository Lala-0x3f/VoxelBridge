package com.voxelbridge.platform;

import com.voxelbridge.adapter.Adapters;
import com.voxelbridge.client.HudOverlayRenderer;
import com.voxelbridge.client.KeyBindings;
import com.voxelbridge.client.FabricKeyInputHandler;
import com.voxelbridge.command.FabricVoxelBridgeCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public final class FabricPlatformBootstrap implements PlatformBootstrap {
    @Override
    public void init() {
        KeyBindings.register(KeyBindingHelper::registerKeyBinding);
        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) -> FabricVoxelBridgeCommands.register(dispatcher)
        );
        ClientTickEvents.END_CLIENT_TICK.register(client -> FabricKeyInputHandler.onClientTick());
        HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> HudOverlayRenderer.render(guiGraphics));
        Adapters.getSelectionRender().register(null);
    }
}
