package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetCustomInformation extends DataBase implements DJIDataSyncListener {
    protected int dataFormat;
    protected DataId dataId;
    private static DataCameraGetMediaFileCustomInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getData() {
        return this.getRecData(1, this.getDataSize(), -1);
    }

    public int getDataSize() {
    }

    public static DataCameraGetMediaFileCustomInfo getInstance() {
        DataCameraGetMediaFileCustomInfo dataCameraGetMediaFileCustomInfo0;
        Class class0 = DataCameraGetCustomInformation.class;
        synchronized(class0) {
            if(DataCameraGetCustomInformation.instance == null) {
                DataCameraGetCustomInformation.instance = new DataCameraGetMediaFileCustomInfo();
            }
            dataCameraGetMediaFileCustomInfo0 = DataCameraGetCustomInformation.instance;
        }
        return dataCameraGetMediaFileCustomInfo0;
    }

    public DataCameraGetCustomInformation setDataFormat(int v) {
    }

    public DataCameraGetCustomInformation setDataId(DataId dataCameraSetCustomInformation$DataId0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

