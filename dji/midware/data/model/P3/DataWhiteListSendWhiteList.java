package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdADS_B.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWhiteListSendWhiteList extends DataBase implements DJIDataSyncListener {
    private byte[] data;
    private int index;
    private static DataWhiteListSendWhiteList jAV;
    private int kGA;
    private int mDataLength;

    public DataWhiteListSendWhiteList Ooooooooooo(byte[] arr_b) {
    }

    public DataWhiteListSendWhiteList Qe(int v) {
    }

    public DataWhiteListSendWhiteList Qf(int v) {
    }

    public DataWhiteListSendWhiteList Qg(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dxN() {
    }

    public static DataWhiteListSendWhiteList getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.ADS_B.value();
        sendPack0.cmdId = CmdIdType.SendWhiteList.value();
        sendPack0.repeatTimes = 3;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

