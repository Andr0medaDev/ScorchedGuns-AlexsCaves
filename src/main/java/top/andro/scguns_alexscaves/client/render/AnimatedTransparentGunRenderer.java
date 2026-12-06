package top.andro.scguns_alexscaves.client.render;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import top.ribs.scguns.client.render.gun.animated.AnimatedGunRenderer;
import top.ribs.scguns.item.animated.AnimatedGunItem;

public class AnimatedTransparentGunRenderer extends AnimatedGunRenderer {
    public AnimatedTransparentGunRenderer(ResourceLocation path) {
        super(path);
    }

    @Override
    public RenderType getRenderType(AnimatedGunItem animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTicks) {
        return RenderType.entityTranslucent(texture);
    }
}
