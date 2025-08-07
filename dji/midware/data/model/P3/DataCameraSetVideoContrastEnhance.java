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

public class DataCameraSetVideoContrastEnhance extends DataBase implements DJIDataSyncListener {
    private int degree;
    private static DataCameraSetVideoContrastEnhance knC;

    static {
    }

    public DataCameraSetVideoContrastEnhance KF(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetVideoContrastEnhance getInstance() {
        DataCameraSetVideoContrastEnhance dataCameraSetVideoContrastEnhance0;
        Class class0 = DataCameraSetVideoContrastEnhance.class;
        synchronized(class0) {
            if(DataCameraSetVideoContrastEnhance.knC == null) {
                DataCameraSetVideoContrastEnhance.knC = new DataCameraSetVideoContrastEnhance();
            }
            dataCameraSetVideoContrastEnhance0 = DataCameraSetVideoContrastEnhance.knC;
        }
        return dataCameraSetVideoContrastEnhance0;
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
        sendPack0.cmdId = CmdIdType.SetVideoContrastEnhance.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

