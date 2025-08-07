package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushNavigationOSD extends DJICommonDataBase {
    private static DataEyeGetPushNavigationOSD instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAPAS() {
    }

    public NavigationMode getCurrentNavigationMode() {
    }

    public int getFunctionException() {
    }

    public int getGoHomeMode() {
        return ((int)(((Integer)this.get(8, 1, Integer.class)))) >> 1;
    }

    public int getHyperLapseMode() {
    }

    public static DataEyeGetPushNavigationOSD getInstance() {
    }

    public int getPOIMode() {
    }

    public PseudoCameraMode getPanoramaMode() {
    }

    public int getPreciseLandingState() {
        return ((int)(((Integer)this.get(9, 1, Integer.class)))) >> 1;
    }

    public int getQuickShotMode() {
        return ((int)(((Integer)this.get(13, 1, Integer.class)))) >> 1;
    }

    public int getSmartEyeMode() {
    }

    public long getVersion() {
    }

    public boolean isGoHomeExecuting() {
    }

    public boolean isHyperLapseExecuting() {
    }

    public boolean isInAPAS() {
        return (((int)(((Integer)this.get(14, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isInPOI() {
    }

    public boolean isInPanorama() {
        return (((int)(((Integer)this.get(12, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isInPreciseLanding() {
        return (((int)(((Integer)this.get(9, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isInQuickShot() {
    }

    public boolean isNavigationExecuting() {
    }

    public boolean isSmartEyeExecuting() {
    }

    public boolean isWaiting() {
    }
}

