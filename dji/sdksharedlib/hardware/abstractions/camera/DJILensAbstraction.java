package dji.sdksharedlib.hardware.abstractions.camera;

import dji.common.camera.SettingsDefinitions.LensType;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public abstract class DJILensAbstraction extends DJISubComponentHWAbstraction {
    protected int lIJ;
    public static final String lSv;
    public static final String lSw;
    public static final String lSx;
    protected static final int lSy;
    protected static final int lSz;

    public DJILensAbstraction() {
        this.lIJ = 0;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.lIJ = v1;
    }

    protected boolean cXN() {
    }

    protected boolean cXO() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
    }

    protected String dTG() {
    }

    protected LensType dTH() {
    }

    protected int dTr() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
    }

    protected int getExpectedSenderIdByIndex() {
    }

    protected boolean isAFCSupported() {
    }

    protected boolean isAdjustableApertureSupported() {
    }

    protected boolean isAdjustableFocalPointSupported() {
    }

    protected boolean isDigitalZoomSupported() {
    }

    protected boolean isHybridZoomSupported() {
        return false;
    }

    protected boolean isMechanicalShutterSupported() {
    }

    protected boolean isOpticalZoomSupported() {
    }

    protected boolean isTapZoomSupported() {
    }

    protected boolean isThermalLens() {
    }
}

