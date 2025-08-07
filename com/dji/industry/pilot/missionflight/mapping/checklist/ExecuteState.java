package com.dji.industry.pilot.missionflight.mapping.checklist;

public class ExecuteState {
    public static final int STATE_DISCONNECTED;
    public static final int STATE_PAUSED;
    public static final int STATE_STOPPED;
    public static final int aYB;
    public static final int fDv;
    public static final int fDw;
    public static final int fDx;
    private int fDy;
    private int fDz;
    private int fwd;
    private int fwe;
    private int state;

    public int bkv() {
    }

    public int bkw() {
    }

    public int boZ() {
    }

    public int getProgress() {
    }

    public int getState() {
        return this.state;
    }

    public int getTotalPhotoNum() {
        return this.fDz;
    }

    public void setState(int v) {
    }

    public void su(int v) {
    }

    public void sv(int v) {
    }

    public void sw(int v) {
        this.fDy = v;
    }

    public void sx(int v) {
    }
}

