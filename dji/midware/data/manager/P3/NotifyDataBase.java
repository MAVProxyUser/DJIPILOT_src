package dji.midware.data.manager.P3;

import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.interfaces.DJIDataSyncNotifyListener;

public abstract class NotifyDataBase extends DataBase implements DJIDataSyncListener, DJIDataSyncNotifyListener {
    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

