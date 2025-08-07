package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCenter.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterSetBatteryCommon extends DataBase implements DJIDataSyncListener {
    private int iYL;
    private static DataCenterSetBatteryCommon koI;
    private int rate;

    static {
    }

    public DataCenterSetBatteryCommon Lm(int v) {
    }

    public DataCenterSetBatteryCommon Ln(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCenterSetBatteryCommon getInstance() {
        DataCenterSetBatteryCommon dataCenterSetBatteryCommon0;
        Class class0 = DataCenterSetBatteryCommon.class;
        synchronized(class0) {
            if(DataCenterSetBatteryCommon.koI == null) {
                DataCenterSetBatteryCommon.koI = new DataCenterSetBatteryCommon();
            }
            dataCenterSetBatteryCommon0 = DataCenterSetBatteryCommon.koI;
        }
        return dataCenterSetBatteryCommon0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CENTER.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CENTER.value();
        sendPack0.cmdId = CmdIdType.SetBatteryCommon.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

