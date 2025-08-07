package com.autonavi.base.amap.mapcore;

public class AMapNativeParticleSystem {
    public static native int getCurrentParticleNum(long arg0) {
    }

    public static native long nativeCreate() {
    }

    public static native long nativeCreateConstantRotationOverLife(float arg0) {
    }

    public static native long nativeCreateCurveSizeOverLife(float arg0, float arg1, float arg2) {
    }

    public static native long nativeCreateParticleEmissionModule(int arg0, int arg1) {
    }

    public static native long nativeCreateParticleOverLifeModule() {
    }

    public static native long nativeCreateRandomColorBetWeenTwoConstants(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
    }

    public static native long nativeCreateRandomVelocityBetweenTwoConstants(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
    }

    public static native long nativeCreateRectParticleShape(float arg0, float arg1, float arg2, float arg3, boolean arg4) {
    }

    public static native long nativeCreateSinglePointParticleShape(float arg0, float arg1, float arg2, boolean arg3) {
    }

    public static native long nativeDestroy(long arg0) {
    }

    public static native void nativeReleaseColorGenerate(long arg0) {
    }

    public static native void nativeReleaseParticleEmissonModule(long arg0) {
    }

    public static native void nativeReleaseParticleOverLifeModule(long arg0) {
    }

    public static native void nativeReleaseParticleShapeModule(long arg0) {
    }

    public static native void nativeReleaseRotationOverLife(long arg0) {
    }

    public static native void nativeReleaseSizeOverLife(long arg0) {
    }

    public static native void nativeReleaseVelocityOverLife(long arg0) {
    }

    public static native void nativeRender(long arg0, float[] arg1, float[] arg2, int arg3, int arg4, float arg5, float arg6, float arg7) {
    }

    public static native void nativeSetGLShaderManager(long arg0, long arg1) {
    }

    public static native void nativeSetOverLifeItem(long arg0, long arg1, int arg2) {
    }

    public static native void nativeSetTextureId(long arg0, int arg1) {
    }

    public static native void setDuration(long arg0, long arg1) {
    }

    public static native void setLoop(long arg0, boolean arg1) {
    }

    public static native void setMaxParticles(long arg0, int arg1) {
    }

    public static native void setParticleEmission(long arg0, long arg1) {
    }

    public static native void setParticleLifeTime(long arg0, long arg1) {
    }

    public static native void setParticleOverLifeModule(long arg0, long arg1) {
    }

    public static native void setParticleShapeModule(long arg0, long arg1) {
    }

    public static native void setParticleStartSpeed(long arg0, long arg1) {
    }

    public static native void setPreWram(long arg0, boolean arg1) {
    }

    public static native void setStartColor(long arg0, long arg1) {
    }

    public static native void setStartParticleSize(long arg0, float arg1, float arg2) {
    }
}

