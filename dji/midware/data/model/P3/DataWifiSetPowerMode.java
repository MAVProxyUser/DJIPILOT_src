package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiSetPowerMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIWifiPowerMode extends Enum {
        public static final enum DJIWifiPowerMode CE;
        public static final enum DJIWifiPowerMode FCC;
        public static final enum DJIWifiPowerMode OTHER;
        private int data;
        private static final DJIWifiPowerMode[] kGX;

        static {
        }

        private DJIWifiPowerMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIWifiPowerMode find(int v) {
            DJIWifiPowerMode dataWifiSetPowerMode$DJIWifiPowerMode0 = DJIWifiPowerMode.OTHER;
            for(int v1 = 0; v1 < DJIWifiPowerMode.values().length; ++v1) {
                if(DJIWifiPowerMode.values()[v1]._equals(v)) {
                    return DJIWifiPowerMode.values()[v1];
                }
            }
            return dataWifiSetPowerMode$DJIWifiPowerMode0;
        }

        public int value() {
        }

        public static DJIWifiPowerMode valueOf(String s) {
        }

        public static DJIWifiPowerMode[] values() {
        }
    }

    private static DataWifiSetPowerMode kGV;
    private DJIWifiPowerMode kGW;

    static {
    }

    public DataWifiSetPowerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiPowerMode dataWifiSetPowerMode$DJIWifiPowerMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiSetPowerMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

