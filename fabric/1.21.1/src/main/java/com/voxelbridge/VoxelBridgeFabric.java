package com.voxelbridge;

import com.voxelbridge.adapter.Adapters;
import com.voxelbridge.adapter.FabricBlockEntityRenderBridge;
import com.voxelbridge.adapter.FabricEntityRenderBridge;
import com.voxelbridge.adapter.FabricFluidSpriteResolver;
import com.voxelbridge.adapter.FabricModHandlerBridge;
import com.voxelbridge.adapter.FabricRenderAdapter;
import com.voxelbridge.adapter.FabricSelectionRenderBridge;
import com.voxelbridge.adapter.FabricWorldAdapter;
import com.voxelbridge.platform.FabricPlatformBootstrap;
import com.voxelbridge.platform.PlatformBootstrap;
import com.voxelbridge.platform.client.ClientAccessHolder;
import com.voxelbridge.platform.client.MinecraftClientAccess;
import net.fabricmc.api.ClientModInitializer;

public final class VoxelBridgeFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientAccessHolder.set(new MinecraftClientAccess());
        Adapters.init(
            new FabricWorldAdapter(),
            new FabricRenderAdapter(),
            new FabricEntityRenderBridge(),
            new FabricBlockEntityRenderBridge(),
            new FabricSelectionRenderBridge(),
            new FabricFluidSpriteResolver(),
            new FabricModHandlerBridge()
        );
        PlatformBootstrap platform = new FabricPlatformBootstrap();
        platform.init();
    }
}
