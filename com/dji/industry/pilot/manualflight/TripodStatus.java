package com.dji.industry.pilot.manualflight;

public class TripodStatus {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TRIPOD_STATUS extends Enum {
        public static final enum TRIPOD_STATUS FOLD_COMPELTE;
        public static final enum TRIPOD_STATUS FOLOING;
        public static final enum TRIPOD_STATUS STOP_DEFORMATION;
        public static final enum TRIPOD_STATUS STRETCHING;
        public static final enum TRIPOD_STATUS STRETCH_COMPLETE;
        public static final enum TRIPOD_STATUS UNKNOWN;
        private byte _value;
        private static volatile TRIPOD_STATUS[] eVE;
        private static final TRIPOD_STATUS[] eVF;

        static {
        }

        private TRIPOD_STATUS(String s, int v, byte b) {
            super(s, v);
            this._value = 0;
            this._value = b;
        }

        private boolean belongsTo(byte b) {
        }

        public static TRIPOD_STATUS ofValue(byte b) {
        }

        public byte value() {
        }

        public static TRIPOD_STATUS valueOf(String s) {
        }

        public static TRIPOD_STATUS[] values() {
        }
    }

}

