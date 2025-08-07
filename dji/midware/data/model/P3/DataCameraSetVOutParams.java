package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetVOutParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LCDFormat extends Enum {
        public static final enum LCDFormat AUTO;
        public static final enum LCDFormat AUTO_GLASS_CONNECTED;
        public static final enum LCDFormat AUTO_NO_GLASS_CONNECTED;
        public static final enum LCDFormat HD_FORMAT;
        public static final enum LCDFormat OTHER;
        public static final enum LCDFormat R1280x720_FPS30;
        public static final enum LCDFormat R1280x720_FPS60;
        public static final enum LCDFormat R1920x1080_FPS30;
        public static final enum LCDFormat R1920x1080_FPS60;
        private final int data;
        private static final LCDFormat[] knA;

        static {
        }

        private LCDFormat(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static LCDFormat find(int v) {
            LCDFormat dataCameraSetVOutParams$LCDFormat0 = LCDFormat.AUTO_NO_GLASS_CONNECTED;
            LCDFormat[] arr_dataCameraSetVOutParams$LCDFormat = LCDFormat.values();
            for(int v1 = 0; v1 < arr_dataCameraSetVOutParams$LCDFormat.length; ++v1) {
                LCDFormat dataCameraSetVOutParams$LCDFormat1 = arr_dataCameraSetVOutParams$LCDFormat[v1];
                if(dataCameraSetVOutParams$LCDFormat1._equals(v)) {
                    return dataCameraSetVOutParams$LCDFormat1;
                }
            }
            return dataCameraSetVOutParams$LCDFormat0;
        }

        public int value() {
        }

        public static LCDFormat valueOf(String s) {
            return (LCDFormat)Enum.valueOf(LCDFormat.class, s);
        }

        public static LCDFormat[] values() {
        }
    }

    private static DataCameraSetVOutParams knt;
    private boolean knu;
    private boolean knv;
    private boolean knw;
    private boolean knx;
    private LCDFormat kny;
    private int knz;

    static {
    }

    public DataCameraSetVOutParams KE(int v) {
    }

    public DataCameraSetVOutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LCDFormat dataCameraSetVOutParams$LCDFormat0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[6];
        this._sendData[0] = 0;
        if(this.knu) {
            this._sendData[0] = 1;
        }
        if(this.knv) {
            this._sendData[0] = (byte)(this._sendData[0] | 2);
        }
        if(this.knw) {
            this._sendData[0] = (byte)(this._sendData[0] | 4);
        }
        if(this.knx) {
            this._sendData[0] = (byte)(this._sendData[0] | 8);
        }
        this._sendData[1] = this.knu ? ((byte)this.kny.ordinal()) : 0;
        this._sendData[2] = 0;
        if(this.knw) {
            this._sendData[3] = (byte)this.knz;
            return;
        }
        this._sendData[3] = 0;
    }

    public static DataCameraSetVOutParams getInstance() {
    }

    public DataCameraSetVOutParams rC(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

