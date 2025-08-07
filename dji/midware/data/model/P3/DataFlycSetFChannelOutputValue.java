package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetFChannelOutputValue extends DataBase implements DJIDataSyncListener {
    private int kuI;
    private int portIndex;

    public DataFlycSetFChannelOutputValue MG(int v) {
    }

    public DataFlycSetFChannelOutputValue MH(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

