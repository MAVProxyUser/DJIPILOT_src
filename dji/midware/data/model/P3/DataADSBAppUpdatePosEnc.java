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

public class DataADSBAppUpdatePosEnc extends DataBase implements DJIDataSyncListener {
    public static class AppLocationUploadInfo {
        public int altitude;
        public byte khZ;
        public byte kia;
        public int latitude;
        public int longitude;
        public long timestamp;

        public byte[] toBytes() {
        }
    }

    public static final String APP_LOCATION_UPLOAD_LOGIC_KEY;
    public static final byte[] IV;
    private AppLocationUploadInfo appLocationUploadInfo;

    static {
    }

    public DataADSBAppUpdatePosEnc() {
        this.appLocationUploadInfo = null;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataADSBAppUpdatePosEnc setAppLocationUploadInfo(AppLocationUploadInfo dataADSBAppUpdatePosEnc$AppLocationUploadInfo0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.iYL = 3000;
        sendPack0.cmdSet = CmdSet.ADS_B.value();
        sendPack0.cmdId = CmdIdType.AppUpdatePosEnc.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

