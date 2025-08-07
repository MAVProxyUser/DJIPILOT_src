package dji.midware.liveview;

import java.util.HashMap;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class VideoDataSource extends Enum {
    public static final enum VideoDataSource CHANNEL_NUM_IP0;
    public static final enum VideoDataSource CHANNEL_NUM_IP1;
    public static final enum VideoDataSource CHANNEL_NUM_IP2;
    public static final enum VideoDataSource CHANNEL_NUM_IP3;
    public static final enum VideoDataSource CHANNEL_NUM_IP4;
    public static final enum VideoDataSource CHANNEL_NUM_IP5;
    public static final enum VideoDataSource CHANNEL_NUM_IP_MOP;
    public static final enum VideoDataSource CHANNEL_NUM_LTE0;
    public static final enum VideoDataSource CHANNEL_NUM_MA0;
    public static final enum VideoDataSource CHANNEL_NUM_MA1;
    public static final enum VideoDataSource CHANNEL_NUM_MA2;
    public static final enum VideoDataSource UNKNOWN;
    static HashMap kMl;
    private static final VideoDataSource[] kMm;
    final int value;

    static {
    }

    private VideoDataSource(String s, int v, int v1) {
    }

    public static VideoDataSource find(int v) {
    }

    public int value() {
        return this.value;
    }

    public static VideoDataSource valueOf(String s) {
    }

    public static VideoDataSource[] values() {
    }
}

