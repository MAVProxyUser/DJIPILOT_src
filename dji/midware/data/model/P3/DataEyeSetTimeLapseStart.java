package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataEyeSetTimeLapseStart extends DataBase implements DJIDataSyncListener {
    private int direction;
    private int duration;
    private static DataEyeSetTimeLapseStart ksg;
    private int ksh;
    private int ksi;
    private int ksj;
    private long trajId;

    static {
    }

    public DataEyeSetTimeLapseStart Mc(int v) {
    }

    public DataEyeSetTimeLapseStart Md(int v) {
    }

    public DataEyeSetTimeLapseStart Me(int v) {
    }

    public DataEyeSetTimeLapseStart Mf(int v) {
    }

    public DataEyeSetTimeLapseStart Mg(int v) {
    }

    public DataEyeSetTimeLapseStart R(long v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[16];
        this._sendData[0] = (byte)this.ksh;
        System.arraycopy(BytesUtil.getBytes(this.duration), 0, this._sendData, 1, 2);
        System.arraycopy(BytesUtil.getBytes(this.ksi), 0, this._sendData, 3, 2);
        System.arraycopy(BytesUtil.Kkkkkkkkkk(this.trajId), 0, this._sendData, 5, 8);
        this._sendData[13] = (byte)this.direction;
        this._sendData[14] = (byte)this.ksj;
    }

    public static DataEyeSetTimeLapseStart getInstance() {
        DataEyeSetTimeLapseStart dataEyeSetTimeLapseStart0;
        Class class0 = DataEyeSetTimeLapseStart.class;
        synchronized(class0) {
            if(DataEyeSetTimeLapseStart.ksg == null) {
                DataEyeSetTimeLapseStart.ksg = new DataEyeSetTimeLapseStart();
            }
            dataEyeSetTimeLapseStart0 = DataEyeSetTimeLapseStart.ksg;
        }
        return dataEyeSetTimeLapseStart0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

