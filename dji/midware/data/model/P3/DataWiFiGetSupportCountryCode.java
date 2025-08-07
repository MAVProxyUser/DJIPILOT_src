package dji.midware.data.model.P3;

import android.text.TextUtils;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWiFiGetSupportCountryCode extends DataBase implements DJIDataSyncListener {
    private String codeFor2Point4G;
    private static DataWiFiGetSupportCountryCode instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        if(!TextUtils.isEmpty(this.codeFor2Point4G) && this.codeFor2Point4G.length() >= 2) {
            this._sendData[0] = (byte)this.codeFor2Point4G.charAt(0);
            this._sendData[1] = (byte)this.codeFor2Point4G.charAt(1);
        }
    }

    public static DataWiFiGetSupportCountryCode getInstance() {
    }

    public DataWiFiGetSupportCountryCode set2Point4GCountryCode(String s) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

