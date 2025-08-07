package com.nineoldandroids.animation;

public class IntEvaluator implements TypeEvaluator {
    public Integer evaluate(float f, Integer integer0, Integer integer1) {
        int v = (int)integer0;
        return (int)(((float)v) + f * ((float)(((int)integer1) - v)));
    }

    @Override  // com.nineoldandroids.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
        return this.evaluate(f, ((Integer)object0), ((Integer)object1));
    }
}

