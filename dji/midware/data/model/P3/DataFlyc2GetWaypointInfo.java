package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc2.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlyc2GetWaypointInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        private static final CmdType[] $VALUES;
        public static final enum CmdType UNKNOWN;
        public static final enum CmdType VERSION;
        public static final enum CmdType WAYPOINT_MAX_NUM;
        private int data;

        static {
        }

        private CmdType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CmdType find(int v) {
            CmdType dataFlyc2GetWaypointInfo$CmdType0 = CmdType.UNKNOWN;
            for(int v1 = 0; v1 < CmdType.values().length; ++v1) {
                if(CmdType.values()[v1]._equals(v)) {
                    return CmdType.values()[v1];
                }
            }
            return dataFlyc2GetWaypointInfo$CmdType0;
        }

        public int value() {
            return this.data;
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
        }
    }

    private CmdType type;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CmdType getCmdType() {
    }

    public int getMaxWaypointNum() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getVersion() {
        return this.getCmdType() == CmdType.VERSION ? ((int)(((Integer)this.get(2, 1, Integer.class)))) : -1;
    }

    public DataFlyc2GetWaypointInfo setCmdType(CmdType dataFlyc2GetWaypointInfo$CmdType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC2.value();
        sendPack0.cmdId = CmdIdType.GetWaypointInfo.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

