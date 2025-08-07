package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWiFiSetWiFiCountryCode extends DataBase implements DJIDataSyncListener {
    private String codeFor2Point4G;
    private static DataWiFiSetWiFiCountryCode kGE;
    private String kGF;
    private boolean kGG;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[10];
        if(this.codeFor2Point4G != null && this.codeFor2Point4G.length() >= 2) {
            this._sendData[0] = (byte)this.codeFor2Point4G.charAt(0);
            this._sendData[1] = (byte)this.codeFor2Point4G.charAt(1);
        }
        else {
            this._sendData[0] = 0;
            this._sendData[1] = 0;
        }
        this._sendData[2] = 0;
        this._sendData[3] = 0;
        if(this.kGF != null && this.kGF.length() >= 2) {
            this._sendData[4] = (byte)this.kGF.charAt(0);
            this._sendData[5] = (byte)this.kGF.charAt(1);
        }
        else {
            this._sendData[4] = 0;
            this._sendData[5] = 0;
        }
        this._sendData[6] = 0;
        this._sendData[7] = 0;
        this._sendData[8] = (byte)this.kGG;
    }

    public boolean dxQ() {
    }

    public static DataWiFiSetWiFiCountryCode getInstance() {
        DataWiFiSetWiFiCountryCode dataWiFiSetWiFiCountryCode0;
        Class class0 = DataWiFiSetWiFiCountryCode.class;
        synchronized(class0) {
            if(DataWiFiSetWiFiCountryCode.kGE == null) {
                DataWiFiSetWiFiCountryCode.kGE = new DataWiFiSetWiFiCountryCode();
            }
            dataWiFiSetWiFiCountryCode0 = DataWiFiSetWiFiCountryCode.kGE;
        }
        return dataWiFiSetWiFiCountryCode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWiFiSetWiFiCountryCode uk(boolean z) {
    }

    public DataWiFiSetWiFiCountryCode yt(String s) {
    }

    public DataWiFiSetWiFiCountryCode yu(String s) {
    }
}

