package com.dji.industry.pilot.domain.event;

public class HDMIDecoderEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HDMIDecoderStatus extends Enum {
        public static final enum HDMIDecoderStatus MASTER_BASED;
        public static final enum HDMIDecoderStatus ONLY_MASTER;
        public static final enum HDMIDecoderStatus ONLY_SLAVE;
        public static final enum HDMIDecoderStatus SLAVE_BASED;
        private static final HDMIDecoderStatus[] djE;
        private int status;

        static {
        }

        private HDMIDecoderStatus(String s, int v, int v1) {
        }

        public static HDMIDecoderStatus find(int v) {
        }

        public int getValue() {
        }

        public static HDMIDecoderStatus valueOf(String s) {
        }

        public static HDMIDecoderStatus[] values() {
        }
    }

    private HDMIDecoderStatus djD;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMIDecoderStatus hDMIDecoderEvent$HDMIDecoderStatus0) {
    }

    public HDMIDecoderStatus anR() {
    }

    public void setStatus(int v) {
    }
}

