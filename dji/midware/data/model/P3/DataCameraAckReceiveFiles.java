package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataCameraAckReceiveFiles extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AckCcode extends Enum {
        private static final AckCcode[] $VALUES;
        public static final enum AckCcode NoMemory;
        public static final enum AckCcode NoSupport;
        public static final enum AckCcode OTHER;
        public static final enum AckCcode Success;
        public static final enum AckCcode UnableReceive;
        private int data;

        static {
        }

        private AckCcode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static AckCcode find(int v) {
            AckCcode dataCameraAckReceiveFiles$AckCcode0 = AckCcode.OTHER;
            for(int v1 = 0; v1 < AckCcode.values().length; ++v1) {
                if(AckCcode.values()[v1]._equals(v)) {
                    return AckCcode.values()[v1];
                }
            }
            return dataCameraAckReceiveFiles$AckCcode0;
        }

        public int value() {
        }

        public static AckCcode valueOf(String s) {
        }

        public static AckCcode[] values() {
        }
    }

    private AckCcode ackCcode;
    private static DataCameraAckReceiveFiles instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getCreateTime() {
        return (long)(((Long)this.get(9, 4, Long.class)));
    }

    public String getFileName() {
    }

    public long getFileSize() {
    }

    public int getFileType() {
    }

    public static DataCameraAckReceiveFiles getInstance() {
    }

    public int getIsAllPath() {
    }

    public String getMD5() {
    }

    public DataCameraAckReceiveFiles setAckCcode(AckCcode dataCameraAckReceiveFiles$AckCcode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.ACK.value();
        sendPack0.isNeedAck = NEEDACK.NO.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.AckReceiveFiles.value();
        if(this.pack != null) {
            sendPack0.seq = this.pack.seq;
            sendPack0.senderId = this.pack.receiverId;
            this.start(sendPack0);
        }
    }
}

