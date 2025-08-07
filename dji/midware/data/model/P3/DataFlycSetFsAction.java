package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetFsAction extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetFsAction kuT;
    private FS_ACTION kuU;

    static {
    }

    public DataFlycSetFsAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FS_ACTION dataFlycGetFsAction$FS_ACTION0) {
        this.kuU = dataFlycGetFsAction$FS_ACTION0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FS_ACTION dut() {
    }

    public static DataFlycSetFsAction getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

