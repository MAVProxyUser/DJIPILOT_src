package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSDKAgentGetRouteStatus extends DataBase implements DJIDataSyncListener {
    private static DataSDKAgentGetRouteStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSDKAgentGetRouteStatus getInstance() {
        DataSDKAgentGetRouteStatus dataSDKAgentGetRouteStatus0;
        Class class0 = DataSDKAgentGetRouteStatus.class;
        synchronized(class0) {
            if(DataSDKAgentGetRouteStatus.instance == null) {
                DataSDKAgentGetRouteStatus.instance = new DataSDKAgentGetRouteStatus();
            }
            dataSDKAgentGetRouteStatus0 = DataSDKAgentGetRouteStatus.instance;
        }
        return dataSDKAgentGetRouteStatus0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

