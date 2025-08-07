package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraSetResendFiles extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataCameraSetResendFiles kmG;

    static {
    }

    public DataCameraSetResendFiles Ks(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(this.index), this._sendData);
    }

    public static DataCameraSetResendFiles getInstance() {
        DataCameraSetResendFiles dataCameraSetResendFiles0;
        Class class0 = DataCameraSetResendFiles.class;
        synchronized(class0) {
            if(DataCameraSetResendFiles.kmG == null) {
                DataCameraSetResendFiles.kmG = new DataCameraSetResendFiles();
            }
            dataCameraSetResendFiles0 = DataCameraSetResendFiles.kmG;
        }
        return dataCameraSetResendFiles0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

