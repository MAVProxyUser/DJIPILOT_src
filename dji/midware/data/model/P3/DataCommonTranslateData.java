package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonTranslateData extends DataBase implements DJIDataSyncListener {
    private static DataCommonTranslateData instance;
    private byte[] mDatas;
    private int mEncrypt;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private int mSequence;
    private int mSize;

    static {
    }

    public DataCommonTranslateData() {
        this.mEncrypt = 0;
        this.mReceiveType = DeviceType.RC;
        this.mReceiveId = 0;
        this.mDatas = null;
        this.mSequence = 0;
        this.mSize = 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFailSequence() {
    }

    public static DataCommonTranslateData getInstance() {
    }

    public int getSequence() {
        int v = this.mSequence;
        if(this._recData != null && this._recData.length >= 4) {
            return (int)(((Integer)this.get(0, 4, Integer.class)));
        }
        return v <= 0 ? 0 : v - 1;
    }

    public DataCommonTranslateData setData(byte[] arr_b) {
        this.mDatas = arr_b;
        return this;
    }

    public DataCommonTranslateData setData(byte[] arr_b, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public DataCommonTranslateData setReceiveId(int v) {
        this.mReceiveId = v;
        return this;
    }

    public DataCommonTranslateData setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonTranslateData setSequence(int v) {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

