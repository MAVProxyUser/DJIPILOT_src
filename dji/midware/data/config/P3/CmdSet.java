package dji.midware.data.config.P3;

import android.util.SparseArray;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CmdSet extends Enum {
    public static final enum CmdSet ADS_B;
    public static final enum CmdSet BATTERY;
    public static final enum CmdSet CAMERA;
    public static final enum CmdSet CENTER;
    public static final enum CmdSet COMMON;
    public static final enum CmdSet DM368;
    public static final enum CmdSet EYE;
    public static final enum CmdSet FLYC;
    public static final enum CmdSet FLYC2;
    public static final enum CmdSet Flight;
    public static final enum CmdSet GIMBAL;
    public static final enum CmdSet Glass;
    public static final enum CmdSet HMS;
    public static final enum CmdSet Module4G;
    public static final enum CmdSet NarrowBand;
    public static final enum CmdSet OSD;
    public static final enum CmdSet OTHER;
    public static final enum CmdSet OnboardSDK;
    public static final enum CmdSet PERCEPTION;
    public static final enum CmdSet PayloadSDK;
    public static final enum CmdSet RC;
    public static final enum CmdSet RECOGNIZE;
    public static final enum CmdSet RTK;
    public static final enum CmdSet Radar;
    public static final enum CmdSet SDKAgent;
    public static final enum CmdSet SIMULATOR;
    public static final enum CmdSet SMARTBATTERY;
    public static final enum CmdSet SMART_FUNCTION;
    public static final enum CmdSet SPECIAL;
    private static final String TAG;
    public static final enum CmdSet WIFI;
    private DJICmdSetBase cls;
    private int data;
    private static CmdSet[] kdV;
    private static SparseArray kdW;
    private static final CmdSet[] kdX;

    static {
    }

    private CmdSet(String s, int v, int v1) {
    }

    private CmdSet(String s, int v, int v1, DJICmdSetBase dJICmdSetBase0) {
    }

    private DJICmdSetBase Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICmdSetBase dJICmdSetBase0) {
    }

    public boolean _equals(int v) {
    }

    public DJICmdSetBase cmdIdClass() {
    }

    public static CmdSet find(int v) {
    }

    public int value() {
    }

    public static CmdSet valueOf(String s) {
    }

    public static CmdSet[] values() {
    }
}

