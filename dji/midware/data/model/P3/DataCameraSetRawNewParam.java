package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetRawNewParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CMD_TYPE extends Enum {
        public static final enum CMD_TYPE EIValue;
        public static final enum CMD_TYPE ProxyLook;
        public static final enum CMD_TYPE ShootMode;
        private int id;
        private static final CMD_TYPE[] kmo;

        static {
        }

        private CMD_TYPE(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CMD_TYPE dataCameraSetRawNewParam$CMD_TYPE0) {
        }

        public static CMD_TYPE valueOf(String s) {
            return (CMD_TYPE)Enum.valueOf(CMD_TYPE.class, s);
        }

        public static CMD_TYPE[] values() {
        }
    }

    private static DataCameraSetRawNewParam kmi;
    private CMD_TYPE kmj;
    private DJIShootingMode kmk;
    private int kml;
    private int kmm;

    static {
    }

    public DataCameraSetRawNewParam Kh(int v) {
        this.kml = v;
        return this;
    }

    public DataCameraSetRawNewParam Ki(int v) {
        this.kmm = v;
        return this;
    }

    public DataCameraSetRawNewParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIShootingMode dataCameraGetPushRawNewParam$DJIShootingMode0) {
    }

    public DataCameraSetRawNewParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CMD_TYPE dataCameraSetRawNewParam$CMD_TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetRawNewParam getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataCameraSetRawNewParam.1 {
        static final int[] kmn;

        static {
        }
    }

}

