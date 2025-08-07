package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetRTC extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataRcGetRTC INSTANCE;

        static {
        }

        static DataRcGetRTC access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetRTC getInstance() {
        return Holder.access$000();
    }

    public long getTime() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

