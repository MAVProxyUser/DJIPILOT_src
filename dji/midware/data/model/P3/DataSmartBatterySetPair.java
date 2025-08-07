package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdSmartBattery.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatterySetPair extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatterySetPair kFG;
    private byte[] kFH;

    static {
    }

    public DataSmartBatterySetPair() {
        this.index = 0;
    }

    public DataSmartBatterySetPair PU(int v) {
    }

    public void Ss(byte[] arr_b) {
        this.kFH = arr_b;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        int v = this.kFH.length;
        this._sendData = new byte[v + 2];
        this._sendData[0] = (byte)this.index;
        this._sendData[1] = (byte)v;
        System.arraycopy(this.kFH, 0, this._sendData, 2, v);
    }

    public static DataSmartBatterySetPair getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.BATTERY.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SMARTBATTERY.value();
        sendPack0.cmdId = CmdIdType.SetPair.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

