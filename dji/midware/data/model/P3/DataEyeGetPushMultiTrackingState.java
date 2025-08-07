package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushMultiTrackingState extends DJICommonDataBase {
    private static final int LENGTH_OF_PROTOCOL;
    private static DataEyeGetPushMultiTrackingState instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushMultiTrackingState getInstance() {
    }

    public int getMaximumTrackingSpeed() {
    }

    public int getNumberOfDetectedTargets() {
    }

    public int getOverallTrackingMode() {
    }

    public int getOverallTrackingState() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public TrackException getTrackingException() {
    }

    public int getTrackingSpeedThreshold() {
    }

    public boolean isHighSpeedEnabled() {
    }

    public boolean isInSingleTracking() {
    }

    public boolean isInTracking() {
    }

    private boolean isPM430() {
    }

    public boolean isSpotlightTracking() {
    }

    public boolean isStandby() {
    }

    public boolean isSurroundTracking() {
    }

    public boolean isTrackingExecuting() {
    }

    public boolean isUsingGPS() {
        return ((int)(((Integer)this.get(7, 1, Integer.class)))) == 1;
    }

    public boolean isWaitForConfirmTarget() {
    }

    public boolean isWaitForSelectTarget() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 1;
    }

    public int takeControlError() {
        return (int)(((Integer)this.get(8, 1, Integer.class)));
    }
}

