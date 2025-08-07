package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalGetUserParams extends DataBase implements DJIDataSyncListener {
    public static final int CONFIG_NAME_SUB_CMDID;
    private String[] indexs;
    private String[] mGimbalNameIndexs;
    private int mRepeatTimes;
    private int mTimeOut;
    private int modelId;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getModelId() {
        return this.modelId;
    }

    public DataGimbalGetUserParams setGimbalNameIndexs(String[] arr_s) {
    }

    public DataGimbalGetUserParams setInfos(String[] arr_s) {
    }

    public void setModelId(int v) {
        this.modelId = v;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public void setRepeatTimes(int v) {
    }

    public DataGimbalGetUserParams setTimeOut(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

