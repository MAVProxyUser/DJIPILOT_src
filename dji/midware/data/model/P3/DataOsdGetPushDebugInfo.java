package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushDebugInfo extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DebugType extends Enum {
        private static final DebugType[] $VALUES;
        public static final enum DebugType OFDM;
        public static final enum DebugType OFDM_G;
        public static final enum DebugType OTHER;
        public static final enum DebugType SWEEP_G;
        private final int data;

        static {
        }

        private DebugType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DebugType find(int v) {
        }

        public int value() {
        }

        public static DebugType valueOf(String s) {
        }

        public static DebugType[] values() {
        }
    }

    private static DataOsdGetPushDebugInfo instance;

    static {
    }

    public DataOsdGetPushDebugInfo() {
    }

    public DataOsdGetPushDebugInfo(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getData() {
    }

    public static DataOsdGetPushDebugInfo getInstance() {
    }

    public DebugType getType() {
    }
}

