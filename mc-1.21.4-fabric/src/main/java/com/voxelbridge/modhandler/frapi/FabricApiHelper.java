package com.voxelbridge.modhandler.frapi;

import net.fabricmc.fabric.api.renderer.v1.Renderer;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadView;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBakedModel;
import net.fabricmc.fabric.api.renderer.v1.model.SpriteFinder;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;

import java.util.ArrayList;
import java.util.List;

/**
 * Fabric Rendering API helper for extracting quads from FabricBakedModel.
 * Handles CTM models that require Fabric API for proper quad emission.
 */
public final class FabricApiHelper {

    private FabricApiHelper() {}

    /**
     * Extracts quads from a FabricBakedModel using Fabric Rendering API.
     * This is required for CTM/connected textures support.
     */
    public static List<BakedQuad> extractQuads(
        FabricBakedModel model,
        BlockRenderView level,
        BlockState state,
        BlockPos pos,
        Random rand,
        SpriteFinder spriteFinder
    ) {
        try {
            Renderer renderer = Renderer.get();
            if (renderer == null) return new ArrayList<>();

            var mesh = renderer.mutableMesh();
            mesh.clear();

            var emitter = mesh.emitter();
            model.emitBlockQuads(emitter, level, state, pos, () -> rand, face -> true);

            List<BakedQuad> result = new ArrayList<>();
            mesh.forEachMutable(q -> {
                var sprite = spriteFinder.find(q);
                if (sprite != null) {
                    result.add(q.toBakedQuad(sprite));
                }
            });

            mesh.clear();
            return result;
        } catch (Throwable t) {
            // Fabric API extraction failed, fall back to vanilla
            return new ArrayList<>();
        }
    }
}
