package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdHMS.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataHMSFaultInject extends DataBase implements DJIDataSyncListener {
    static class Inner {
        private static DataHMSFaultInject kxp;

        static {
        }

        static DataHMSFaultInject duJ() {
        }
    }

    public static final short HMS_RECEIVER_ID;
    private int jxU;
    private byte kxo;

    public void NX(int v) {
    }

    public void Wwwwwwww(short v) {
        this.kxo = BytesUtil.Kkkkkkkkkkkkkkkkkkkkk(v);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataHMSFaultInject getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.BLACK_BOX.value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.HMS.value();
        sendPack0.cmdId = CmdIdType.FaultInject.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

