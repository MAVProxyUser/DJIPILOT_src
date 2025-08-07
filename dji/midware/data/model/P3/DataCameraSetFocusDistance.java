package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraSetFocusDistance extends DataBase implements DJIDataSyncListener {
    private static DataCameraSetFocusDistance kkS;
    private int kkT;
    private int mRepeatTimes;

    static {
    }

    public DataCameraSetFocusDistance() {
        this.kkT = 0;
        this.mRepeatTimes = 2;
    }

    public DataCameraSetFocusDistance JQ(int v) {
    }

    public DataCameraSetFocusDistance JR(int v) {
        this.mRepeatTimes = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        System.arraycopy(BytesUtil.Rr(this.kkT), 0, this._sendData, 0, 2);
    }

    public static DataCameraSetFocusDistance getInstance() {
        DataCameraSetFocusDistance dataCameraSetFocusDistance0;
        Class class0 = DataCameraSetFocusDistance.class;
        synchronized(class0) {
            if(DataCameraSetFocusDistance.kkS == null) {
                DataCameraSetFocusDistance.kkS = new DataCameraSetFocusDistance();
            }
            dataCameraSetFocusDistance0 = DataCameraSetFocusDistance.kkS;
        }
        return dataCameraSetFocusDistance0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

