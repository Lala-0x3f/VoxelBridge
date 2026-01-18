package com.voxelbridge.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SpriteContents.class)
public abstract class SpriteContentsMixin {
    @Shadow
    @Final
    private NativeImage originalImage;

    public NativeImage getOriginalImage() {
        return this.originalImage;
    }
}
