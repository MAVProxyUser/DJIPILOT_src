package com.amap.api.maps.model.particle;

public class RectParticleShape extends ParticleShapeModule {
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    public RectParticleShape(float f, float f1, float f2, float f3, boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
    }

    @Override  // com.amap.api.maps.model.particle.ParticleShapeModule
    public float[] getPoint() {
        return null;
    }
}

