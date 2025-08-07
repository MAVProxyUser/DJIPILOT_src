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

public class DataFlycSubscribePack extends DataBase implements DJIDataSyncListener {
    private int errorCode;
    private int jLj;
    private static final int kvO;
    public static final int kvP;
    private static DataFlycSubscribePack kvQ;
    private int[] kvR;
    private int packId;

    static {
    }

    public DataFlycSubscribePack() {
        this.jLj = 1;
    }

    public DataFlycSubscribePack Kkkkkkkkkkkk(int[] arr_v) {
    }

    public DataFlycSubscribePack MQ(int v) {
        this.packId = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[this.jLj * 4 + 5];
        this._sendData[0] = (byte)(this.packId & 0xFF);
        this._sendData[1] = 5;
        this._sendData[2] = 0;
        this._sendData[4] = (byte)(this.jLj & 0xFF);
        for(int v = 0; v < this.jLj; ++v) {
            this._sendData[v * 4 + 5] = (byte)(this.kvR[v] & 0xFF);
            this._sendData[v * 4 + 6] = (byte)(this.kvR[v] >> 8 & 0xFF);
            this._sendData[v * 4 + 7] = (byte)(this.kvR[v] >> 16 & 0xFF);
            this._sendData[v * 4 + 8] = (byte)(this.kvR[v] >> 24 & 0xFF);
        }
    }

    public int getErrorCode() {
    }

    public static DataFlycSubscribePack getInstance() {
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
        sendPack0.cmdId = CmdIdType.SubscribePack.value();
        super.start(sendPack0, dJIDataCallBack0);
    }
}

