package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataWifiConnectMasterWithIdAuthCode extends DataBase implements DJIDataSyncListener {
    private static DataWifiConnectMasterWithIdAuthCode kGH;
    private String mAuthCode;
    private String mMasterId;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = BytesUtil.eh((this.mMasterId + this.mAuthCode));
    }

    public static DataWifiConnectMasterWithIdAuthCode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWifiConnectMasterWithIdAuthCode yv(String s) {
    }

    public DataWifiConnectMasterWithIdAuthCode yw(String s) {
    }
}

