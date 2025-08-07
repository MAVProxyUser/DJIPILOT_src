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

public class DataCameraSetNDFilter extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NDFilterMode extends Enum {
        public static final enum NDFilterMode Auto;
        public static final enum NDFilterMode Off;
        public static final enum NDFilterMode On;
        public static final enum NDFilterMode UNKNOWN;
        private int cmd;
        private static final NDFilterMode[] klP;

        static {
        }

        private NDFilterMode(String s, int v, int v1) {
        }

        public static NDFilterMode find(int v) {
        }

        public int getCMD() {
            return this.cmd;
        }

        public static NDFilterMode valueOf(String s) {
        }

        public static NDFilterMode[] values() {
        }
    }

    private static DataCameraSetNDFilter klN;
    private NDFilterMode klO;

    static {
    }

    public DataCameraSetNDFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NDFilterMode dataCameraSetNDFilter$NDFilterMode0) {
        this.klO = dataCameraSetNDFilter$NDFilterMode0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetNDFilter getInstance() {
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
        sendPack0.cmdId = CmdIdType.SetNDFilter.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

