package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCommonRequestReceiveData extends DataBase implements DJIDataSyncListener {
    private DJIUpgradeFileMethod fileMethod;
    private static DataCommonRequestReceiveData instance;
    private long mDataLength;
    private int mEncrypt;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private DJIUpgradeTranMethod tranMethod;

    static {
    }

    public DataCommonRequestReceiveData() {
        this.mEncrypt = 0;
        this.mReceiveType = DeviceType.RC;
        this.mReceiveId = 0;
        this.mDataLength = 0L;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getDir() {
    }

    public String getFtpIP() {
        return this._recData == null || this._recData.length < 2 ? "0.0.0.0" : BytesUtil.Wwwwwwww(this._recData[3]) + "." + BytesUtil.Wwwwwwww(this._recData[2]) + "." + BytesUtil.Wwwwwwww(this._recData[1]) + "." + BytesUtil.Wwwwwwww(this._recData[0]);
    }

    public int getFtpPort() {
    }

    public static DataCommonRequestReceiveData getInstance() {
    }

    public int getReceiveDataLength() {
    }

    public DataCommonRequestReceiveData setDataLength(long v) {
    }

    public DataCommonRequestReceiveData setFileMethod(DJIUpgradeFileMethod dataCommonRequestUpgrade$DJIUpgradeFileMethod0) {
    }

    public DataCommonRequestReceiveData setReceiveId(int v) {
    }

    public DataCommonRequestReceiveData setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonRequestReceiveData setTranMethod(DJIUpgradeTranMethod dataCommonRequestUpgrade$DJIUpgradeTranMethod0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0, int v, int v1) {
    }
}

