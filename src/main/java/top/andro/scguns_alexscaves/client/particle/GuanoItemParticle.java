package top.andro.scguns_alexscaves.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public class GuanoItemParticle extends TextureSheetParticle {
    private final SpriteSet sprites;
    private final float initialSize;
    private final float initialAlpha;

    protected GuanoItemParticle(ClientLevel pLevel, double pX, double pY, double pZ,
                                SpriteSet spriteSet, double pXSpeed, double pYSpeed, double pZSpeed) {
        super(pLevel, pX, pY, pZ, 0.0, 0.0, 0.0);
        this.lifetime = 5 + this.random.nextInt(3);
        this.initialSize = 0.3F + this.random.nextFloat() * 0.4F;
        this.quadSize = this.initialSize;
        this.sprites = spriteSet;
        this.setSpriteFromAge(spriteSet);
        this.xd = 0.0;
        this.yd = 0.0;
        this.zd = 0.0;

        this.xd = pXSpeed + (this.random.nextDouble() - 0.5) * 0.1;
        this.yd = pYSpeed + (this.random.nextDouble() - 0.5) * 0.1;
        this.zd = pZSpeed + (this.random.nextDouble() - 0.5) * 0.1;

        this.initialAlpha = 0.9F + this.random.nextFloat() * 0.1F;
        this.alpha = this.initialAlpha;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    protected int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(this.sprites);

        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if(this.age++ >= this.lifetime) {
            this.remove();
            return;
        }
        float progress = (float) this.age / this.lifetime;
        if (progress > 0.65F) {
            float fadeProgress = (progress - 0.7F) / 0.3F;
            this.alpha = 1.0F - fadeProgress * fadeProgress;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType pType, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            GuanoItemParticle particle = new GuanoItemParticle(pLevel, pX, pY, pZ, this.spriteSet, pXSpeed, pYSpeed, pZSpeed);
            particle.setLifetime(5);
            return particle;
        }
    }
}
