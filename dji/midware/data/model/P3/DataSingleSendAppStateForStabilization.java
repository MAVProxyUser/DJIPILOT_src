package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleSendAppStateForStabilization extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraState extends Enum {
        public static final enum CameraState CHANGING_FOCUS;
        public static final enum CameraState NORMAL;
        public static final enum CameraState OTHER;
        public static final enum CameraState ZOOM_IN;
        public static final enum CameraState ZOOM_OUT;
        private int data;
        private static final CameraState[] kFf;

        static {
        }

        private CameraState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CameraState find(int v) {
        }

        public int value() {
        }

        public static CameraState valueOf(String s) {
        }

        public static CameraState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalState extends Enum {
        public static final enum GimbalState NORMAL;
        public static final enum GimbalState OTHER;
        public static final enum GimbalState START;
        private int data;
        private static final GimbalState[] kFg;

        static {
        }

        private GimbalState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GimbalState find(int v) {
        }

        public int value() {
        }

        public static GimbalState valueOf(String s) {
        }

        public static GimbalState[] values() {
        }
    }

    private GimbalState kFd;
    private CameraState kFe;

    public DataSingleSendAppStateForStabilization Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraState dataSingleSendAppStateForStabilization$CameraState0) {
    }

    public DataSingleSendAppStateForStabilization Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalState dataSingleSendAppStateForStabilization$GimbalState0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = (byte)this.kFd.value();
        this._sendData[1] = (byte)this.kFe.value();
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

