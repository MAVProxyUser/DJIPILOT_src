package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushRawNewParam extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIShootingMode extends Enum {
        private static final DJIShootingMode[] $VALUES;
        public static final enum DJIShootingMode EI_OFF;
        public static final enum DJIShootingMode EI_ON;
        public static final enum DJIShootingMode RESERVED;
        private int cmd;

        static {
            DJIShootingMode.RESERVED = new DJIShootingMode("RESERVED", 0, 0);
            DJIShootingMode.EI_OFF = new DJIShootingMode("EI_OFF", 1, 1);
            DJIShootingMode.EI_ON = new DJIShootingMode("EI_ON", 2, 2);
            DJIShootingMode.$VALUES = new DJIShootingMode[]{DJIShootingMode.RESERVED, DJIShootingMode.EI_OFF, DJIShootingMode.EI_ON};
        }

        private DJIShootingMode(String s, int v, int v1) {
        }

        public static DJIShootingMode find(int v) {
            DJIShootingMode[] arr_dataCameraGetPushRawNewParam$DJIShootingMode = DJIShootingMode.values();
            for(int v1 = 0; v1 < arr_dataCameraGetPushRawNewParam$DJIShootingMode.length; ++v1) {
                DJIShootingMode dataCameraGetPushRawNewParam$DJIShootingMode0 = arr_dataCameraGetPushRawNewParam$DJIShootingMode[v1];
                if(dataCameraGetPushRawNewParam$DJIShootingMode0.getCmd() == v) {
                    return dataCameraGetPushRawNewParam$DJIShootingMode0;
                }
            }
            return DJIShootingMode.RESERVED;
        }

        public int getCmd() {
        }

        public static DJIShootingMode valueOf(String s) {
        }

        public static DJIShootingMode[] values() {
        }
    }

    private static DataCameraGetPushRawNewParam instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getEIState() {
    }

    public int getEIValue() {
    }

    public static DataCameraGetPushRawNewParam getInstance() {
        DataCameraGetPushRawNewParam dataCameraGetPushRawNewParam0;
        Class class0 = DataCameraGetPushRawNewParam.class;
        synchronized(class0) {
            if(DataCameraGetPushRawNewParam.instance == null) {
                DataCameraGetPushRawNewParam.instance = new DataCameraGetPushRawNewParam();
            }
            dataCameraGetPushRawNewParam0 = DataCameraGetPushRawNewParam.instance;
        }
        return dataCameraGetPushRawNewParam0;
    }

    public int getProxyLooksInt() {
    }

    public DJIShootingMode getShootingMode() {
    }

    public int getYScalerMax() {
    }

    public int getYScalerMin() {
    }
}

