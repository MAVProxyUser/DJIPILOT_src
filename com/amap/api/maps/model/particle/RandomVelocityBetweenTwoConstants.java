package com.amap.api.maps.model.particle;

import com.autonavi.base.amap.mapcore.AMapNativeParticleSystem;
import java.util.Random;

public class RandomVelocityBetweenTwoConstants extends VelocityGenerate {
    private Random random;
    private float x1;
    private float x2;
    private float y1;
    private float y2;
    private float z1;
    private float z2;

    public RandomVelocityBetweenTwoConstants(float f, float f1, float f2, float f3, float f4, float f5) {
        this.x1 = f;
        this.y1 = f1;
        this.z1 = f2;
        this.x2 = f3;
        this.y2 = f4;
        this.z2 = f5;
        this.random = new Random();
        this.createNativeInstace();
        this.type = 0;
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateRandomVelocityBetweenTwoConstants(this.x1, this.y1, this.z1, this.x2, this.y2, this.z2);
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override  // com.amap.api.maps.model.particle.VelocityGenerate
    public float getX() {
    }

    @Override  // com.amap.api.maps.model.particle.VelocityGenerate
    public float getY() {
    }

    @Override  // com.amap.api.maps.model.particle.VelocityGenerate
    public float getZ() {
    }
}

