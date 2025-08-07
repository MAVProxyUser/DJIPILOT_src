package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OnBoardEnableState extends Enum {
    public static final enum OnBoardEnableState BATTERY_NOT_READY;
    public static final enum OnBoardEnableState ERROR;
    public static final enum OnBoardEnableState SUCCESS;
    public static final enum OnBoardEnableState UNKNOWN;
    int data;
    private static final OnBoardEnableState[] dnE;

    static {
        OnBoardEnableState.BATTERY_NOT_READY = new OnBoardEnableState("BATTERY_NOT_READY", 0, 3);
        OnBoardEnableState.SUCCESS = new OnBoardEnableState("SUCCESS", 1, 0);
        OnBoardEnableState.ERROR = new OnBoardEnableState("ERROR", 2, -1);
        OnBoardEnableState.UNKNOWN = new OnBoardEnableState("UNKNOWN", 3, 0xFF);
        OnBoardEnableState.dnE = new OnBoardEnableState[]{OnBoardEnableState.BATTERY_NOT_READY, OnBoardEnableState.SUCCESS, OnBoardEnableState.ERROR, OnBoardEnableState.UNKNOWN};
    }

    private OnBoardEnableState(String s, int v, int v1) {
    }

    public static OnBoardEnableState find(int v) {
    }

    public int value() {
    }

    public static OnBoardEnableState valueOf(String s) {
    }

    public static OnBoardEnableState[] values() {
    }
}

