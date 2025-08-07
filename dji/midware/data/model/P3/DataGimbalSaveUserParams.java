package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSaveUserParams extends DataBase implements DJIDataSyncListener {
    private static DataGimbalSaveUserParams kwK;
    private int modelId;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalSaveUserParams getInstance() {
        DataGimbalSaveUserParams dataGimbalSaveUserParams0;
        Class class0 = DataGimbalSaveUserParams.class;
        synchronized(class0) {
            if(DataGimbalSaveUserParams.kwK == null) {
                DataGimbalSaveUserParams.kwK = new DataGimbalSaveUserParams();
            }
            dataGimbalSaveUserParams0 = DataGimbalSaveUserParams.kwK;
        }
        return dataGimbalSaveUserParams0;
    }

    public int getModelId() {
    }

    public void setModelId(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

