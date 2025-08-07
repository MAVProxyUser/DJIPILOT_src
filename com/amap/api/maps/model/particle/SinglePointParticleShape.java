package com.amap.api.maps.model.particle;

public class SinglePointParticleShape extends ParticleShapeModule {
    private float[] point_3;

    public SinglePointParticleShape(float f, float f1, float f2) {
    }

    public SinglePointParticleShape(float f, float f1, float f2, boolean z) {
        this.point_3 = new float[3];
        float[] arr_f = this.point_3;
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        this.isUseRatio = z;
        this.createNativeInstace();
        this.type = 0;
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
    }

    @Override  // com.amap.api.maps.model.particle.ParticleShapeModule
    public float[] getPoint() {
    }
}

