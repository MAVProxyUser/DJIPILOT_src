package com.dji.industry.pilot.flightbase.setting.onboard;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OnBoardProductType extends Enum {
    public static final enum OnBoardProductType M210;
    public static final enum OnBoardProductType PM420;
    private static final OnBoardProductType[] eff;
    private int value;

    static {
    }

    private OnBoardProductType(String s, int v, int v1) {
    }

    public static OnBoardProductType find(int v) {
        OnBoardProductType[] arr_onBoardProductType = OnBoardProductType.values();
        for(int v1 = 0; v1 < arr_onBoardProductType.length; ++v1) {
            OnBoardProductType onBoardProductType0 = arr_onBoardProductType[v1];
            if(onBoardProductType0.value() == v) {
                return onBoardProductType0;
            }
        }
        return OnBoardProductType.PM420;
    }

    public int value() {
    }

    public static OnBoardProductType valueOf(String s) {
    }

    public static OnBoardProductType[] values() {
    }
}

