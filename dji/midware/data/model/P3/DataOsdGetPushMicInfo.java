package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushMicInfo extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MIC_TYPE extends Enum {
        private static final MIC_TYPE[] $VALUES;
        public static final enum MIC_TYPE IN;
        public static final enum MIC_TYPE OTHER;
        public static final enum MIC_TYPE OUT;
        private int data;

        static {
        }

        private MIC_TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MIC_TYPE find(int v) {
        }

        public int value() {
        }

        public static MIC_TYPE valueOf(String s) {
        }

        public static MIC_TYPE[] values() {
        }
    }

    private static DataOsdGetPushMicInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushMicInfo getInstance() {
    }

    public MIC_TYPE getMicType() {
    }

    public int getMicVolume() {
        return ((short)(((Short)this.get(0, 1, Short.class)))) >> 1;
    }
}

