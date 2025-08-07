package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdGimbal.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSetAngle extends DataBase implements DJIDataSyncListener {
    int knN;
    int knO;
    int knP;
    private static DataGimbalSetAngle kwL;
    int kwM;
    int kwN;
    int kwO;

    static {
    }

    public DataGimbalSetAngle NE(int v) {
    }

    public DataGimbalSetAngle NF(int v) {
    }

    public DataGimbalSetAngle NG(int v) {
    }

    public DataGimbalSetAngle NH(int v) {
    }

    public DataGimbalSetAngle NI(int v) {
    }

    public DataGimbalSetAngle NJ(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.GIMBAL.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.GIMBAL.value();
        sendPack0.cmdId = CmdIdType.SetAngle.value();
        sendPack0.iYL = v;
        sendPack0.repeatTimes = v1;
        this.start(sendPack0, dJIDataCallBack0);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalSetAngle getInstance() {
        DataGimbalSetAngle dataGimbalSetAngle0;
        Class class0 = DataGimbalSetAngle.class;
        synchronized(class0) {
            if(DataGimbalSetAngle.kwL == null) {
                DataGimbalSetAngle.kwL = new DataGimbalSetAngle();
            }
            dataGimbalSetAngle0 = DataGimbalSetAngle.kwL;
        }
        return dataGimbalSetAngle0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

