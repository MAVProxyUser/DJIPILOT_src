package com.dji.industry.pilot.domain.model;

public class FlightLogState {
    public static final int aYB;
    public static final int bKv;
    private String dmA;
    public static final int dmw;
    public static final int dmx;
    public static final int dmy;
    private String dmz;
    private int mState;

    public FlightLogState(int v) {
    }

    public String apI() {
        return this.dmz;
    }

    public String apJ() {
    }

    public int getState() {
    }

    public FlightLogState gy(String s) {
        this.dmz = s;
        return this;
    }

    public FlightLogState gz(String s) {
    }
}

