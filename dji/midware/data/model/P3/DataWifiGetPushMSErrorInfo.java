package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataWifiGetPushMSErrorInfo extends DataBase {
    private static DataWifiGetPushMSErrorInfo mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiGetPushMSErrorInfo getInstance() {
        DataWifiGetPushMSErrorInfo dataWifiGetPushMSErrorInfo0;
        Class class0 = DataWifiGetPushMSErrorInfo.class;
        synchronized(class0) {
            if(DataWifiGetPushMSErrorInfo.mInstance == null) {
                DataWifiGetPushMSErrorInfo.mInstance = new DataWifiGetPushMSErrorInfo();
            }
            dataWifiGetPushMSErrorInfo0 = DataWifiGetPushMSErrorInfo.mInstance;
        }
        return dataWifiGetPushMSErrorInfo0;
    }

    public MODE getRcType() {
    }

    public boolean hasError() {
        return !this.isWifiAuthSuccess() || !this.isWifiMacSetted() || !this.isWifiFreqChannelSetted() || !this.isCountryCodeSetted() || !this.isSupportedMSCurCountry() || !this.isSlaveRelatedMaster();
    }

    public boolean isCountryCodeSetted() {
    }

    public boolean isSlaveRelatedMaster() {
        return (((int)(((Integer)this.get(1, 2, Integer.class)))) & 0x20) == 0;
    }

    public boolean isSupportedMSCurCountry() {
    }

    public boolean isWifiAuthSuccess() {
    }

    public boolean isWifiFreqChannelSetted() {
    }

    public boolean isWifiMacSetted() {
        return (((int)(((Integer)this.get(1, 2, Integer.class)))) & 2) == 0;
    }
}

