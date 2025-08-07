package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataWifiGetPushElecSignal extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SIGNAL_STATUS extends Enum {
        private static final SIGNAL_STATUS[] $VALUES;
        public static final enum SIGNAL_STATUS Good;
        public static final enum SIGNAL_STATUS Medium;
        public static final enum SIGNAL_STATUS OTHER;
        public static final enum SIGNAL_STATUS Poor;
        private int data;

        static {
        }

        private SIGNAL_STATUS(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static SIGNAL_STATUS find(int v) {
            SIGNAL_STATUS dataWifiGetPushElecSignal$SIGNAL_STATUS0 = SIGNAL_STATUS.OTHER;
            for(int v1 = 0; v1 < SIGNAL_STATUS.values().length; ++v1) {
                if(SIGNAL_STATUS.values()[v1]._equals(v)) {
                    return SIGNAL_STATUS.values()[v1];
                }
            }
            return dataWifiGetPushElecSignal$SIGNAL_STATUS0;
        }

        public int value() {
        }

        public static SIGNAL_STATUS valueOf(String s) {
            return (SIGNAL_STATUS)Enum.valueOf(SIGNAL_STATUS.class, s);
        }

        public static SIGNAL_STATUS[] values() {
        }
    }

    private static DataWifiGetPushElecSignal mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiGetPushElecSignal getInstance() {
    }

    public SIGNAL_STATUS getSignalStatus() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        super.setPushRecData(arr_b);
    }
}

