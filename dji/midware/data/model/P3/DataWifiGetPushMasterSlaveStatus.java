package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataWifiGetPushMasterSlaveStatus extends DataBase {
    private String mAuthCode;
    private String mConnectState;
    private String mFreqPoint;
    private static DataWifiGetPushMasterSlaveStatus mInstance;
    private String mMasterId;
    private String mRecStatus;
    private String mRecvFreq;
    private String mRssi;
    private String mSendFreq;
    private String mSlaveId;
    private String mStatusMode;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private void extractInfo() {
    }

    public String getAuthCode() {
    }

    public String getConnectState() {
        return this.mConnectState;
    }

    public String getFreqPoint() {
    }

    public static DataWifiGetPushMasterSlaveStatus getInstance() {
        DataWifiGetPushMasterSlaveStatus dataWifiGetPushMasterSlaveStatus0;
        Class class0 = DataWifiGetPushMasterSlaveStatus.class;
        synchronized(class0) {
            if(DataWifiGetPushMasterSlaveStatus.mInstance == null) {
                DataWifiGetPushMasterSlaveStatus.mInstance = new DataWifiGetPushMasterSlaveStatus();
            }
            dataWifiGetPushMasterSlaveStatus0 = DataWifiGetPushMasterSlaveStatus.mInstance;
        }
        return dataWifiGetPushMasterSlaveStatus0;
    }

    public String getMasterId() {
    }

    public String getRecvFreq() {
    }

    public String getRssi() {
    }

    public String getSendFreq() {
    }

    public String getSlaveId() {
    }

    public MODE getStatusMode() {
    }

    private String getStatusString() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
    }
}

