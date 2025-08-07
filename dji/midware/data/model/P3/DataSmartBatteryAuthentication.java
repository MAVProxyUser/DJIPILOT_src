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

public class DataSmartBatteryAuthentication extends DataBase implements DJIDataSyncListener {
    private byte[] data;
    private int index;
    private static DataSmartBatteryAuthentication kFu;
    private boolean kFv;

    static {
    }

    public DataSmartBatteryAuthentication() {
        this.index = 0;
        this.kFv = false;
    }

    public DataSmartBatteryAuthentication PP(int v) {
    }

    public DataSmartBatteryAuthentication Sss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dxo() {
    }

    public byte[] getData() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryAuthentication getInstance() {
        if(DataSmartBatteryAuthentication.kFu == null) {
            DataSmartBatteryAuthentication.kFu = new DataSmartBatteryAuthentication();
        }
        return DataSmartBatteryAuthentication.kFu;
    }

    public int getResult() {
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
        sendPack0.cmdId = CmdIdType.Authentication.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }

    public DataSmartBatteryAuthentication ua(boolean z) {
    }
}

