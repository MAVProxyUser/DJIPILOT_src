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

public class DataCameraSetCameraVideoStreamSource extends DataBase implements DJIDataSyncListener {
    private int kjT;
    private static DataCameraSetCameraVideoStreamSource kjU;

    static {
    }

    public DataCameraSetCameraVideoStreamSource Jy(int v) {
        this.kjT = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetCameraVideoStreamSource getInstance() {
        DataCameraSetCameraVideoStreamSource dataCameraSetCameraVideoStreamSource0;
        Class class0 = DataCameraSetCameraVideoStreamSource.class;
        synchronized(class0) {
            if(DataCameraSetCameraVideoStreamSource.kjU == null) {
                DataCameraSetCameraVideoStreamSource.kjU = new DataCameraSetCameraVideoStreamSource();
            }
            dataCameraSetCameraVideoStreamSource0 = DataCameraSetCameraVideoStreamSource.kjU;
        }
        return dataCameraSetCameraVideoStreamSource0;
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
        sendPack0.cmdId = CmdIdType.SetCameraVideoStreamSource.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

