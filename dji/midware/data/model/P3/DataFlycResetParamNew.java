package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycResetParamNew extends DataBase implements DJIDataSyncListener {
    private String[] indexs;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataFlycResetParamNew setInfos(String[] arr_s) {
        this.indexs = arr_s;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

