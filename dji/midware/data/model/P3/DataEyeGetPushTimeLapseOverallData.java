package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushTimeLapseOverallData extends DataBase {
    private static DataEyeGetPushTimeLapseOverallData instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getCurGimbalAltitude() {
        return (float)(((Float)this.get(38, 4, Float.class)));
    }

    public int getCurrentState() {
    }

    public int getDeltTime() {
    }

    public int getDirection() {
    }

    public int getDuration() {
    }

    public int getException() {
    }

    public int getExecutedTime() {
    }

    public int getFinishedNumberOfShooting() {
    }

    public int getFramesNumber() {
    }

    public static DataEyeGetPushTimeLapseOverallData getInstance() {
    }

    public float getMaxGimbalAltitude() {
    }

    public int getMaxSuggestTime() {
        return (int)(((Integer)this.get(0x30, 4, Integer.class)));
    }

    public float getMinGimbalAltitude() {
    }

    public int getMinSuggestTime() {
    }

    public int getProgress() {
    }

    public int getPrompt() {
    }

    public int getSubModeType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getTotalShot() {
        return (int)(((Integer)this.get(1, 2, Integer.class)));
    }

    public int getTotalTime() {
    }

    public long getTrajId() {
    }

    public boolean isInfiniteSupported() {
    }

    public boolean isSpeedLockAvailable() {
    }

    public boolean isSpeedLocked() {
        return (((int)(((Integer)this.get(52, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isTimeLapseExecuting() {
    }

    public boolean isTimeLapsePaused() {
    }
}

