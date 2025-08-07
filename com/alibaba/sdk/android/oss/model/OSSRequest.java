package com.alibaba.sdk.android.oss.model;

public class OSSRequest {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CRC64Config extends Enum {
        public static final enum CRC64Config NO;
        public static final enum CRC64Config NULL;
        public static final enum CRC64Config YES;
        private static final CRC64Config[] bpK;

        static {
            CRC64Config.NULL = new CRC64Config("NULL", 0);
            CRC64Config.YES = new CRC64Config("YES", 1);
            CRC64Config.NO = new CRC64Config("NO", 2);
            CRC64Config.bpK = new CRC64Config[]{CRC64Config.NULL, CRC64Config.YES, CRC64Config.NO};
        }

        private CRC64Config(String s, int v) {
            super(s, v);
        }

        public static CRC64Config valueOf(String s) {
        }

        public static CRC64Config[] values() {
        }
    }

    private boolean boA;
    private Enum bpJ;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Enum enum0) {
    }

    public void Xxxx(boolean z) {
    }

    public boolean yo() {
        return this.boA;
    }

    public Enum zn() {
    }
}

