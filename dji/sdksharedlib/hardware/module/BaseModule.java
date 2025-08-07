package dji.sdksharedlib.hardware.module;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public abstract class BaseModule {
    protected static final int FULL_SERIAL_NUM;
    protected static final int LEGACY_SERIAL_NUM;
    protected static final int SHORT_SERIAL_NUM;
    private static final String TAG;
    public int componentIndex;
    protected int lIJ;
    protected static final int lMX;
    protected DJISDKCacheKey lMY;
    protected DJISDKCacheHWAbstraction mfn;
    protected OnValueChangeListener onValueChangeListener;
    protected DJISDKCacheStoreLayer storeLayer;

    static {
    }

    protected DJISDKCacheKey AY(String s) {
        return this.lMY.Bp(s);
    }

    protected boolean Gn(int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected void dSh() {
    }

    protected abstract int dTr();

    public void dej() {
    }

    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    protected abstract int getExpectedSenderIdByIndex();

    public String getHashSerialNum(String s, int v) {
        switch(v) {
            case 0: {
                return s;
            }
            case 1: {
                return this.getMD5Legacy(s);
            }
            default: {
                return this.getMD5Full(s);
            }
        }
    }

    private String getMD5Full(String s) {
    }

    private String getMD5Legacy(String s) {
    }

    @Override
    public int hashCode() {
    }
}

