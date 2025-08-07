package com.google.firebase.heartbeatinfo;

public interface HeartBeatInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HeartBeat extends Enum {
        private static final HeartBeat[] $VALUES;
        public static final enum HeartBeat COMBINED;
        public static final enum HeartBeat GLOBAL;
        public static final enum HeartBeat NONE;
        public static final enum HeartBeat SDK;
        private final int code;

        static {
        }

        private HeartBeat(String s, int v, int v1) {
        }

        public int getCode() {
        }

        public static HeartBeat valueOf(String s) {
        }

        public static HeartBeat[] values() {
        }
    }

    HeartBeat getHeartBeatCode(String arg1);
}

