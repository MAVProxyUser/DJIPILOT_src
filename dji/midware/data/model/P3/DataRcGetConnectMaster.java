package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataRcGetConnectMaster extends DataBase implements DJIDataSyncListener {
    private static DataRcGetConnectMaster instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetConnectMaster getInstance() {
    }

    public RcModel getMaster() {
        RcModel dataRcGetSlaveList$RcModel0 = new RcModel();
        dataRcGetSlaveList$RcModel0.id = (int)(((Integer)this.get(0, 4, Integer.class)));
        dataRcGetSlaveList$RcModel0.name = BytesUtil.Kkkkkkkkkkkkkkkkkkk(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(this._recData, 4, 6));
        dataRcGetSlaveList$RcModel0.password = (int)(((Integer)this.get(10, 2, Integer.class)));
        return dataRcGetSlaveList$RcModel0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

