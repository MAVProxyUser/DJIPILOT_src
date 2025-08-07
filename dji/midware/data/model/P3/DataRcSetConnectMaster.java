package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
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
import dji.midware.util.BytesUtil;

public class DataRcSetConnectMaster extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcConnectError extends Enum {
        public static final enum RcConnectError Exceed;
        public static final enum RcConnectError OTHER;
        public static final enum RcConnectError Refused;
        public static final enum RcConnectError TimeOut;
        public static final enum RcConnectError WrongPwd;
        private int data;
        private static final RcConnectError[] kCK;

        static {
        }

        private RcConnectError(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static RcConnectError find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static RcConnectError valueOf(String s) {
            return (RcConnectError)Enum.valueOf(RcConnectError.class, s);
        }

        public static RcConnectError[] values() {
        }
    }

    private static DataRcSetConnectMaster kCI;
    private RcModel kCJ;

    static {
    }

    public RcConnectError Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
        return RcConnectError.find(ccode0.relValue());
    }

    public DataRcSetConnectMaster Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcModel dataRcGetSlaveList$RcModel0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[12];
        System.arraycopy(BytesUtil.getBytes(this.kCJ.id), 0, this._sendData, 0, 4);
        byte[] arr_b = BytesUtil.getBytes(this.kCJ.name);
        System.arraycopy(arr_b, 0, this._sendData, 4, arr_b.length);
        System.arraycopy(BytesUtil.Rr(this.kCJ.password), 0, this._sendData, 10, 2);
    }

    public static DataRcSetConnectMaster getInstance() {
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
        sendPack0.cmdId = CmdIdType.SetConnectMaster.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

