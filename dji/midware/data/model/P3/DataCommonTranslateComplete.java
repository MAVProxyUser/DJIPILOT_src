package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonTranslateComplete extends DataBase implements DJIDataSyncListener {
    private static DataCommonTranslateComplete instance;
    private int mEncrypt;
    private byte[] mMd5;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private int mTimeOut;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonTranslateComplete getInstance() {
        DataCommonTranslateComplete dataCommonTranslateComplete0;
        Class class0 = DataCommonTranslateComplete.class;
        synchronized(class0) {
            if(DataCommonTranslateComplete.instance == null) {
                DataCommonTranslateComplete.instance = new DataCommonTranslateComplete();
            }
            dataCommonTranslateComplete0 = DataCommonTranslateComplete.instance;
        }
        return dataCommonTranslateComplete0;
    }

    public DataCommonTranslateComplete setMD5(byte[] arr_b) {
        this.mMd5 = arr_b;
        return this;
    }

    public DataCommonTranslateComplete setReceiveId(int v) {
    }

    public DataCommonTranslateComplete setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonTranslateComplete setTimeOut(int v) {
        this.mTimeOut = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

