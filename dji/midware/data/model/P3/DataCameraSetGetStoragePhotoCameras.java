package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.common.OperationType;
import dji.midware.data.params.P3.InnerStoragePhotoSettings.StoragePhotoCamerasParamBuilder;
import dji.midware.data.params.P3.InnerStoragePhotoSettings;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetGetStoragePhotoCameras extends DataBase implements DJIDataSyncListener {
    static class Holder {
        public static final DataCameraSetGetStoragePhotoCameras INSTANCE;

        static {
        }
    }

    private OperationType mOperationType;
    private InnerStoragePhotoSettings mParam;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetGetStoragePhotoCameras getInstance() {
    }

    public InnerStoragePhotoSettings getParsedData(byte b) {
        return StoragePhotoCamerasParamBuilder.create().uC(this.isNonZero(b & 1)).uB(this.isNonZero(b & 2)).uA(this.isNonZero(b & 4)).uz(this.isNonZero(b & 8)).uy(this.isNonZero(b & 16)).ux(this.isNonZero(b & 0x20)).dys();
    }

    public InnerStoragePhotoSettings getStoragePhotoCamerasParam() {
        return this.getParsedData(((Byte)this.get(0, 1, Byte.class)).byteValue());
    }

    private boolean isNonZero(int v) {
    }

    public DataCameraSetGetStoragePhotoCameras setOperationType(OperationType operationType0) {
    }

    public DataCameraSetGetStoragePhotoCameras setStoragePhotoCamerasParam(InnerStoragePhotoSettings innerStoragePhotoSettings0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

