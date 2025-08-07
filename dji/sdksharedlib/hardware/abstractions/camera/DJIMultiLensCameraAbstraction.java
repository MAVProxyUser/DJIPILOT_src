package dji.sdksharedlib.hardware.abstractions.camera;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.BaseModule;
import dji.sdksharedlib.keycatalog.CameraKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIMultiLensCameraAbstraction extends DJISDKCacheHWAbstraction {
    public static final String DisplayNameZenmuseH20;
    public static final String DisplayNameZenmuseH20T;
    protected static final int MAIN_CAMERA_INDEX;
    private static final String TAG;
    public static final String lSA;

    static {
        DJIMultiLensCameraAbstraction.TAG = DJIMultiLensCameraAbstraction.class.getSimpleName();
    }

    protected boolean Gn(int v) {
        return v == this.getExpectedSenderIdByIndex();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseModule baseModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected boolean byF() {
    }

    protected boolean cXP() {
    }

    protected boolean dOQ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
    }

    protected boolean dTI() {
    }

    protected int dTr() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(CameraKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    protected String getDisplayName() {
    }

    protected int getExpectedSenderIdByIndex() {
    }

    protected boolean isCaptureInVideoSupported() {
    }

    protected boolean isFlatCameraModeSupported() {
    }

    protected boolean isInternalStorageSupported() {
        return false;
    }

    protected boolean isMediaDownloadModeSupported() {
    }

    protected boolean isMultiLensCameraSupported() {
    }

    protected boolean isMultiVideoStreamSourceSupported() {
    }
}

