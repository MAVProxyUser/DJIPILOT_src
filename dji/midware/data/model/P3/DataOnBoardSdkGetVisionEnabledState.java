package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkGetVisionEnabledState extends DataBase implements DJIDataSyncListener {
    private static DataOnBoardSdkGetVisionEnabledState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnBoardSdkGetVisionEnabledState getInstance() {
        DataOnBoardSdkGetVisionEnabledState dataOnBoardSdkGetVisionEnabledState0;
        Class class0 = DataOnBoardSdkGetVisionEnabledState.class;
        synchronized(class0) {
            if(DataOnBoardSdkGetVisionEnabledState.instance == null) {
                DataOnBoardSdkGetVisionEnabledState.instance = new DataOnBoardSdkGetVisionEnabledState();
            }
            dataOnBoardSdkGetVisionEnabledState0 = DataOnBoardSdkGetVisionEnabledState.instance;
        }
        return dataOnBoardSdkGetVisionEnabledState0;
    }

    public boolean isPowerOn() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

