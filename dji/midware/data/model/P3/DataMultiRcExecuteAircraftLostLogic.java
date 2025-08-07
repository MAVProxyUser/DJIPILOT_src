package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataMultiRcExecuteAircraftLostLogic extends DataBase implements DJIDataSyncListener {
    static class SingletonHolder {
        private static final DataMultiRcExecuteAircraftLostLogic kxP;

        static {
        }

        static DataMultiRcExecuteAircraftLostLogic dvi() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataMultiRcExecuteAircraftLostLogic getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

