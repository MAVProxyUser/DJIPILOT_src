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

public class DataRcSetMCU407 extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        public static final enum MODE GET;
        public static final enum MODE SET;
        private byte data;
        private static final MODE[] kDl;

        static {
        }

        private MODE(String s, int v, int v1) {
        }

        static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMCU407$MODE0) {
        }

        public static MODE valueOf(String s) {
            return (MODE)Enum.valueOf(MODE.class, s);
        }

        public static MODE[] values() {
        }
    }

    private byte[] data;
    private MODE kDk;
    private int len;
    private int offset;

    public void Wwww(short v) {
    }

    public void Wwwww(short v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMCU407$MODE0) {
        this.kDk = dataRcSetMCU407$MODE0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] dwP() {
    }

    public String dwQ() {
    }

    public String dwR() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.RC.value();
        sendPack0.receiverId = 4;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.SetMCU407.value();
        sendPack0.data = this.getSendData();
        sendPack0.doPack();
        return "";
    }

    public byte[] dwS() {
    }

    public void setData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

