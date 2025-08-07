package dji.midware.tlv;

import dji.midware.tlv.dataParser.IDJISTLVPackDataParser;

public class DJISTLVPackFactory {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type NONE;
        public static final enum Type VIDEO_POOL_AIRCRAFT_STATUS;
        public static final enum Type VIDEO_POOL_FLIGHT_ANALYTICS;
        public static final enum Type VIDEO_POOL_REMOTE_TIME_TAG;
        private static final Type[] ljL;
        private int type;

        static {
        }

        private Type(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public int _value() {
        }

        public static Type find(int v) {
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
        }
    }

    public static IDJISTLVPackDataParser Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type dJISTLVPackFactory$Type0) {
    }

    public static DJISTLVBasePack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type dJISTLVPackFactory$Type0) {
    }

    class dji.midware.tlv.DJISTLVPackFactory.1 {
        static final int[] ljK;

        static {
        }
    }

}

