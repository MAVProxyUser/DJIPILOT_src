package dji.sdksharedlib.hardware.accessory;

import dji.midware.data.model.P3.DataOnBoardSDKGetPushAccessoryInfo;
import dji.midware.util.BackgroundLooper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class AccessoryAbstraction extends DJISDKCacheHWAbstraction {
    public static final int mer;
    private boolean mes;
    private boolean met;
    private boolean meu;
    private boolean mev;
    protected Runnable mew;
    protected DJISDKCacheStoreLayer storeLayer;

    public AccessoryAbstraction() {
        this.mew = new Runnable() {
            final AccessoryAbstraction mex;

            @Override
            public void run() {
            }
        };
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0) {
        accessoryAbstraction0.dVY();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0, boolean z) {
        return accessoryAbstraction0.vW(z);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0) {
        accessoryAbstraction0.dVW();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAbstraction accessoryAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void dVW() {
    }

    private void dVX() {
    }

    private void dVY() {
    }

    private void dVZ() {
        if(this.mev) {
            RTKDongleAbstraction rTKDongleAbstraction0 = new RTKDongleAbstraction();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKDongleAbstraction0, "RTKDongle", 0, this.storeLayer);
            rTKDongleAbstraction0.dej();
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RTKDongle", this.storeLayer);
    }

    protected void dWa() {
        BackgroundLooper.Wwwwwwwwwwwwwwwwwwww(this.mew);
        BackgroundLooper.postDelayed(this.mew, 5000L);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataOnBoardSDKGetPushAccessoryInfo dataOnBoardSDKGetPushAccessoryInfo0) {
    }

    private boolean vU(boolean z) {
    }

    private boolean vV(boolean z) {
        if(this.met != z) {
            this.met = z;
            return true;
        }
        return false;
    }

    private boolean vW(boolean z) {
    }

    private boolean vX(boolean z) {
    }
}

