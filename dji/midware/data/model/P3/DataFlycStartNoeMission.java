package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycStartNoeMission extends DataBase implements DJIDataSyncListener {
    private float height;
    private static DataFlycStartNoeMission kvM;

    public DataFlycStartNoeMission di(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        System.arraycopy(BytesUtil.O0000(this.height), 0, this._sendData, 0, 4);
    }

    public static DataFlycStartNoeMission getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

