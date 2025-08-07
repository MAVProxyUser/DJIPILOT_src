package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadGetTextParam extends DataBase implements DJIDataSyncListener {
    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getDesc() {
        return this.getUTF8(33, 0x20);
    }

    public String getTitle() {
        return this.getUTF8(1, 0x20);
    }

    public int getVisibility() {
        return (short)(((Short)this.get(0, 1, Short.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

