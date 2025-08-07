package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycRTKSwitch extends DataBase implements DJIDataSyncListener {
    private static DataFlycRTKSwitch ktG;
    private boolean ktH;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[]{3, ((byte)this.ktH)};
    }

    public static DataFlycRTKSwitch getInstance() {
        DataFlycRTKSwitch dataFlycRTKSwitch0;
        Class class0 = DataFlycRTKSwitch.class;
        synchronized(class0) {
            if(DataFlycRTKSwitch.ktG == null) {
                DataFlycRTKSwitch.ktG = new DataFlycRTKSwitch();
            }
            dataFlycRTKSwitch0 = DataFlycRTKSwitch.ktG;
        }
        return dataFlycRTKSwitch0;
    }

    public DataFlycRTKSwitch sl(boolean z) {
        this.ktH = z;
        return this;
    }

    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.NO.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.RTKSwitch.value();
        super.start(sendPack0);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

