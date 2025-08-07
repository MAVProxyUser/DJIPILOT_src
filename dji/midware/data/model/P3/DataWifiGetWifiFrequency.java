package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdWifi.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiGetWifiFrequency extends DataBase implements DJIDataSyncListener {
    private static DataWifiGetWifiFrequency instance;
    private boolean isFromLongan;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataWifiGetWifiFrequency getInstance() {
    }

    public int getResult() {
    }

    public DataWifiGetWifiFrequency setFromLongan(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.isFromLongan ? DeviceType.WIFI_G.value() : DeviceType.WIFI.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.WIFI.value();
        sendPack0.cmdId = CmdIdType.GetWifiFrequency.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

