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

public class DataSmartBatteryGetSetSelfDischargeDays extends DataBase implements DJIDataSyncListener {
    private int days;
    private int index;
    private static DataSmartBatteryGetSetSelfDischargeDays mInstance;
    private boolean set;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDays() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetSetSelfDischargeDays getInstance() {
        if(DataSmartBatteryGetSetSelfDischargeDays.mInstance == null) {
            DataSmartBatteryGetSetSelfDischargeDays.mInstance = new DataSmartBatteryGetSetSelfDischargeDays();
        }
        return DataSmartBatteryGetSetSelfDischargeDays.mInstance;
    }

    public int getResult() {
    }

    public DataSmartBatteryGetSetSelfDischargeDays setDays(int v) {
    }

    public DataSmartBatteryGetSetSelfDischargeDays setIndex(int v) {
    }

    public DataSmartBatteryGetSetSelfDischargeDays setType(boolean z) {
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
        sendPack0.cmdId = CmdIdType.GetSetSelfDischargeDays.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

