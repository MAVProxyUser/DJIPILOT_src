package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonSetLogExportStatus extends DataBase implements DJIDataSyncListener {
    private int deviceType;
    private int receiverId;
    private int status;

    public DataCommonSetLogExportStatus LB(int v) {
    }

    public DataCommonSetLogExportStatus cz(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsu() {
    }

    public String getPath() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

