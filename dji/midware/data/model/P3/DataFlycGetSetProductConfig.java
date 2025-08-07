package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.HashMap;

public class DataFlycGetSetProductConfig extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubCmdType extends Enum {
        private static final SubCmdType[] $VALUES;
        public static final enum SubCmdType GET_AREA_CODE;
        public static final enum SubCmdType SET_AREA_CODE;
        int cmd;

        static {
        }

        private SubCmdType(String s, int v, int v1) {
        }

        public static SubCmdType valueOf(String s) {
            return (SubCmdType)Enum.valueOf(SubCmdType.class, s);
        }

        public static SubCmdType[] values() {
            return (SubCmdType[])SubCmdType.$VALUES.clone();
        }
    }

    private static HashMap data;
    private static DataFlycGetSetProductConfig instance;
    private long mAreaCode;
    private SubCmdType mSubCmdType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getAreaCode() {
    }

    public String getAreaCodeString() {
    }

    public static DataFlycGetSetProductConfig getInstance() {
    }

    public DataFlycGetSetProductConfig setAreaCode(String s) {
        this.mSubCmdType = SubCmdType.SET_AREA_CODE;
        this.mAreaCode = this.transIsoA2To3166(s);
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.GetAreaCode.value();
        sendPack0.iYL = 1000;
        sendPack0.repeatTimes = 3;
        this.start(sendPack0, dJIDataCallBack0);
    }

    private long transIsoA2To3166(String s) {
    }
}

