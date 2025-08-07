package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataCameraControlTransCode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlType extends Enum {
        public static final enum ControlType ADD;
        public static final enum ControlType OTHER;
        public static final enum ControlType PAUSE;
        public static final enum ControlType START;
        public static final enum ControlType STOP_All;
        public static final enum ControlType STOP_CUR;
        private int data;
        private static final ControlType[] kiX;

        static {
        }

        private ControlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ControlType find(int v) {
        }

        public int value() {
        }

        public static ControlType valueOf(String s) {
        }

        public static ControlType[] values() {
        }
    }

    public class DJIFragmentModel {
        public int kiY;
        public int kiZ;
        final DataCameraControlTransCode kja;

        public DJIFragmentModel(DataCameraControlTransCode dataCameraControlTransCode0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ToFps extends Enum {
        public static final enum ToFps OTHER;
        private int data;
        public static final enum ToFps fps120;
        public static final enum ToFps fps15;
        public static final enum ToFps fps24;
        public static final enum ToFps fps240;
        public static final enum ToFps fps25;
        public static final enum ToFps fps30;
        public static final enum ToFps fps48;
        public static final enum ToFps fps480;
        public static final enum ToFps fps50;
        public static final enum ToFps fps60;
        private static final ToFps[] kjb;

        static {
        }

        private ToFps(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ToFps find(int v) {
            ToFps dataCameraControlTransCode$ToFps0 = ToFps.OTHER;
            for(int v1 = 0; v1 < ToFps.values().length; ++v1) {
                if(ToFps.values()[v1]._equals(v)) {
                    return ToFps.values()[v1];
                }
            }
            return dataCameraControlTransCode$ToFps0;
        }

        public int value() {
        }

        public static ToFps valueOf(String s) {
        }

        public static ToFps[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ToResolution extends Enum {
        public static final enum ToResolution Default;
        public static final enum ToResolution OTHER;
        public static final enum ToResolution R1280_720_16_9;
        public static final enum ToResolution R1920_1280_16_9;
        public static final enum ToResolution R432_240_16_9;
        public static final enum ToResolution R848_480_16_9;
        private int data;
        private static final ToResolution[] kjc;

        static {
        }

        private ToResolution(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ToResolution find(int v) {
        }

        public int value() {
        }

        public static ToResolution valueOf(String s) {
        }

        public static ToResolution[] values() {
        }
    }

    private int bps;
    private int groupId;
    private static DataCameraControlTransCode kiO;
    private ControlType kiP;
    private int kiQ;
    private int kiR;
    private int kiS;
    private int kiT;
    private ToResolution kiU;
    private ToFps kiV;
    private ArrayList kiW;

    static {
    }

    public DataCameraControlTransCode Jd(int v) {
    }

    public DataCameraControlTransCode Je(int v) {
    }

    public DataCameraControlTransCode Jf(int v) {
    }

    public DataCameraControlTransCode Jg(int v) {
        this.groupId = v;
        return this;
    }

    public DataCameraControlTransCode Jh(int v) {
    }

    public DataCameraControlTransCode Ji(int v) {
    }

    public DataCameraControlTransCode Wwwwwwww(ArrayList arrayList0) {
        this.kiW = arrayList0;
        return this;
    }

    public DataCameraControlTransCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlType dataCameraControlTransCode$ControlType0) {
        this.kiP = dataCameraControlTransCode$ControlType0;
        return this;
    }

    public DataCameraControlTransCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToFps dataCameraControlTransCode$ToFps0) {
    }

    public DataCameraControlTransCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToResolution dataCameraControlTransCode$ToResolution0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraControlTransCode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

