package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPOIParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType HEIGHT;
        public static final enum ParamType ORIENTATION;
        public static final enum ParamType RADIUS;
        public static final enum ParamType VELOCITY;
        Class classType;
        private static final ParamType[] krz;
        int length;
        int type;

        static {
        }

        private ParamType(String s, int v, int v1, int v2, Class class0) {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
        }
    }

    private int id;
    private ParamType krx;
    private static DataEyeSetPOIParams kry;
    private int length;
    private Number value;

    static {
    }

    public DataEyeSetPOIParams LV(int v) {
    }

    public DataEyeSetPOIParams Wwwwwwwwwww(Number number0) {
    }

    public DataEyeSetPOIParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType dataEyeSetPOIParams$ParamType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetPOIParams getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

