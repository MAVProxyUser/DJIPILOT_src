package com.nineoldandroids.animation;

public class ArgbEvaluator implements TypeEvaluator {
    @Override  // com.nineoldandroids.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
        int v = (int)(((Integer)object0));
        int v1 = v >> 16 & 0xFF;
        int v2 = v >> 8 & 0xFF;
        int v3 = (int)(((Integer)object1));
        return (int)((v >> 24) + ((int)(((float)((v3 >> 24) - (v >> 24))) * f)) << 24 | v1 + ((int)(((float)((v3 >> 16 & 0xFF) - v1)) * f)) << 16 | v2 + ((int)(((float)((v3 >> 8 & 0xFF) - v2)) * f)) << 8 | (v & 0xFF) + ((int)(f * ((float)((v3 & 0xFF) - (v & 0xFF))))));
    }
}

