package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetSimFlyStatus extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlySimStatus extends Enum {
        private static final FlySimStatus[] $VALUES;
        public static final enum FlySimStatus FLY_SIM;
        public static final enum FlySimStatus NORMAL;
        private int mData;

        static {
        }

        private FlySimStatus(String s, int v, int v1) {
        }

        private boolean belongsTo(int v) {
        }

        public static FlySimStatus ofData(int v) {
        }

        public int value() {
        }

        public static FlySimStatus valueOf(String s) {
        }

        public static FlySimStatus[] values() {
        }
    }

    private static DataRcGetSimFlyStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FlySimStatus getFlySimStatus() {
    }

    public static DataRcGetSimFlyStatus getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.GetSimFlyStatus.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

