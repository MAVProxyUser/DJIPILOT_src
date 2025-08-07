package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetRawVideoFormat extends DataBase implements DJIDataSyncListener {
    private int kmp;
    private int kmq;
    private int kmr;
    private int kmt;
    private int kmu;
    private int kmv;
    private RawMode kmw;
    private int kmx;
    private int kmy;
    private int videoFrameRate;

    public DataCameraSetRawVideoFormat Kj(int v) {
    }

    public DataCameraSetRawVideoFormat Kl(int v) {
        this.videoFrameRate = v;
        return this;
    }

    public DataCameraSetRawVideoFormat Km(int v) {
    }

    public DataCameraSetRawVideoFormat Kn(int v) {
    }

    public DataCameraSetRawVideoFormat Ko(int v) {
    }

    public DataCameraSetRawVideoFormat Kp(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.iYL = 6000;
        sendPack0.cmdId = CmdIdType.SetRawVideoFormat.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

