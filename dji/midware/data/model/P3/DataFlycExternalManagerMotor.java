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
import java.util.List;

public class DataFlycExternalManagerMotor extends DataBase implements DJIDataSyncListener {
    private static DataFlycExternalManagerMotor ktl;
    private List ktm;
    private long requestId;
    private boolean success;

    static {
    }

    public DataFlycExternalManagerMotor T(long v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataFlycExternalManagerMotor fV(List list0) {
    }

    public static DataFlycExternalManagerMotor getInstance() {
        DataFlycExternalManagerMotor dataFlycExternalManagerMotor0;
        Class class0 = DataFlycExternalManagerMotor.class;
        synchronized(class0) {
            if(DataFlycExternalManagerMotor.ktl == null) {
                DataFlycExternalManagerMotor.ktl = new DataFlycExternalManagerMotor();
            }
            dataFlycExternalManagerMotor0 = DataFlycExternalManagerMotor.ktl;
        }
        return dataFlycExternalManagerMotor0;
    }

    public boolean isSuccess() {
        return this.success;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.ExternalManagerMotor.value();
        super.start(sendPack0, dJIDataCallBack0);
    }
}

