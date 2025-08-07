package com.amap.api.maps.model.particle;

import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.BaseOverlay;
import com.autonavi.amap.api.mapcore.overlays.IParticleLatyer;
import java.lang.ref.WeakReference;

public class ParticleOverlay extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private ParticleOverlayOptions options;
    private IParticleLatyer overlayDelegate;

    public ParticleOverlay(IGlOverlayLayer iGlOverlayLayer0, ParticleOverlayOptions particleOverlayOptions0) {
        this.glOverlayLayerRef = new WeakReference(iGlOverlayLayer0);
        this.options = particleOverlayOptions0;
        this.overlayName = "";
    }

    public ParticleOverlay(IParticleLatyer iParticleLatyer0) {
    }

    private void a() {
    }

    public void destroy() {
    }

    public int getCurrentParticleNum() {
    }

    public void setDuration(long v) {
    }

    public void setLoop(boolean z) {
        try {
            if(this.overlayDelegate != null) {
                this.overlayDelegate.setLoop(z);
                return;
            }
            if(this.options != null) {
                this.options.setLoop(z);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setMaxParticles(int v) {
    }

    public void setParticleEmission(ParticleEmissionModule particleEmissionModule0) {
    }

    public void setParticleLifeTime(long v) {
    }

    public void setParticleOverLifeModule(ParticleOverLifeModule particleOverLifeModule0) {
    }

    public void setParticleShapeModule(ParticleShapeModule particleShapeModule0) {
    }

    public void setParticleStartSpeed(VelocityGenerate velocityGenerate0) {
    }

    public void setStartColor(ColorGenerate colorGenerate0) {
    }

    public void setStartParticleSize(int v, int v1) {
    }

    public void setVisible(boolean z) {
    }
}

