package com.dji.scan.qr.camera;

public class CameraSettings {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FocusMode extends Enum {
        public static final enum FocusMode AUTO;
        public static final enum FocusMode CONTINUOUS;
        public static final enum FocusMode INFINITY;
        public static final enum FocusMode MACRO;
        private static final FocusMode[] hmb;

        static {
        }

        private FocusMode(String s, int v) {
            super(s, v);
        }

        public static FocusMode valueOf(String s) {
        }

        public static FocusMode[] values() {
        }
    }

    private int hlS;
    private boolean hlT;
    private boolean hlU;
    private boolean hlV;
    private boolean hlW;
    private boolean hlX;
    private boolean hlY;
    private boolean hlZ;
    private FocusMode hma;

    public CameraSettings() {
        this.hlS = -1;
        this.hlT = false;
        this.hlU = false;
        this.hlV = false;
        this.hlW = true;
        this.hlX = false;
        this.hlY = false;
        this.hlZ = false;
        this.hma = FocusMode.AUTO;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode cameraSettings$FocusMode0) {
    }

    public int cbo() {
    }

    public boolean cbp() {
        return this.hlT;
    }

    public boolean cbq() {
    }

    public boolean cbr() {
    }

    public boolean cbs() {
    }

    public boolean cbt() {
    }

    public boolean cbu() {
        return this.hlX;
    }

    public FocusMode cbv() {
        return this.hma;
    }

    public boolean cbw() {
    }

    public void mJ(boolean z) {
    }

    public void mK(boolean z) {
    }

    public void mL(boolean z) {
    }

    public void mM(boolean z) {
        this.hlV = z;
    }

    public void mN(boolean z) {
    }

    public void mO(boolean z) {
        this.hlX = z;
        if(z) {
            this.hma = FocusMode.CONTINUOUS;
            return;
        }
        if(this.hlW) {
            this.hma = FocusMode.AUTO;
            return;
        }
        this.hma = null;
    }

    public void mP(boolean z) {
    }

    public void zf(int v) {
    }
}

