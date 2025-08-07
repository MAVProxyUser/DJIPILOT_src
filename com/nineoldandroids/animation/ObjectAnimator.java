package com.nineoldandroids.animation;

import com.nineoldandroids.util.Property;
import java.util.Map;

public final class ObjectAnimator extends ValueAnimator {
    private static final boolean DBG;
    private Object afX;
    private String agn;
    private static final Map ixA;
    private Property ixB;

    static {
    }

    public ObjectAnimator() {
    }

    private ObjectAnimator(Object object0, Property property0) {
        this.afX = object0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(property0);
    }

    private ObjectAnimator(Object object0, String s) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public Animator Cccc(long v) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public ValueAnimator Mmmmmmmmmm(long v) {
        return this.Mmmmmmmmmmm(v);
    }

    public ObjectAnimator Mmmmmmmmmmm(long v) {
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Property property0, TypeEvaluator typeEvaluator0, Object[] arr_object) {
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Property property0, float[] arr_f) {
        ObjectAnimator objectAnimator0 = new ObjectAnimator(object0, property0);
        objectAnimator0.setFloatValues(arr_f);
        return objectAnimator0;
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Property property0, int[] arr_v) {
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, TypeEvaluator typeEvaluator0, Object[] arr_object) {
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, float[] arr_f) {
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, int[] arr_v) {
        ObjectAnimator objectAnimator0 = new ObjectAnimator(object0, s);
        objectAnimator0.setIntValues(arr_v);
        return objectAnimator0;
    }

    public static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, PropertyValuesHolder[] arr_propertyValuesHolder) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    void bJ(float f) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public Animator cED() {
    }

    public ObjectAnimator cEO() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public ValueAnimator cEP() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public Object clone() throws CloneNotSupportedException {
    }

    public String getPropertyName() {
    }

    public Object getTarget() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    void initAnimation() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public void setFloatValues(float[] arr_f) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public void setIntValues(int[] arr_v) {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public void setObjectValues(Object[] arr_object) {
    }

    public void setPropertyName(String s) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setTarget(Object object0) {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setupEndValues() {
    }

    @Override  // com.nineoldandroids.animation.Animator
    public void setupStartValues() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public void start() {
    }

    @Override  // com.nineoldandroids.animation.ValueAnimator
    public String toString() {
    }
}

