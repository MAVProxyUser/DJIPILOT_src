package com.amap.api.maps.model.particle;

import com.autonavi.base.amap.mapcore.AMapNativeParticleSystem;
import java.util.Random;

public class RandomColorBetWeenTwoConstants extends ColorGenerate {
    private float a;
    private float a1;
    private float b;
    private float b1;
    private float[] color;
    private float g;
    private float g1;
    private float r;
    private float r1;
    private Random random;

    public RandomColorBetWeenTwoConstants(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.color = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.random = new Random();
        this.r = f / 255.0f;
        this.g = f1 / 255.0f;
        this.b = f2 / 255.0f;
        this.a = f3 / 255.0f;
        this.r1 = f4 / 255.0f;
        this.g1 = f5 / 255.0f;
        this.b1 = f6 / 255.0f;
        this.a1 = f7 / 255.0f;
        this.createNativeInstace();
        this.type = 0;
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateRandomColorBetWeenTwoConstants(this.r, this.g, this.b, this.a, this.r1, this.g1, this.b1, this.a1);
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override  // com.amap.api.maps.model.particle.ColorGenerate
    public float[] getColor() {
    }
}

