package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetFileParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamsType extends Enum {
        private static final ParamsType[] $VALUES;
        public static final enum ParamsType CLIP;
        public static final enum ParamsType DCF;
        private int value;

        static {
        }

        private ParamsType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static ParamsType valueOf(String s) {
        }

        public static ParamsType[] values() {
        }
    }

    private static DataCameraGetFileParams instance;
    private ParamsType paramsType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.paramsType.value();
    }

    public int getFolderId() {
    }

    public static DataCameraGetFileParams getInstance() {
    }

    public int getMaxFileNum() {
    }

    public int getMaxFolderNum() {
    }

    public DataCameraGetFileParams setType(ParamsType dataCameraGetFileParams$ParamsType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

