package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKGetActivateInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        private static final CmdType[] $VALUES;
        public static final enum CmdType Activate;
        public static final enum CmdType Deactivate;
        public static final enum CmdType GetParam;
        public static final enum CmdType SetParam;
        public static final enum CmdType UNKNOWN;
        int value;

        static {
            CmdType.SetParam = new CmdType("SetParam", 0, 0);
            CmdType.GetParam = new CmdType("GetParam", 1, 1);
            CmdType.Activate = new CmdType("Activate", 2, 2);
            CmdType.Deactivate = new CmdType("Deactivate", 3, 3);
            CmdType.UNKNOWN = new CmdType("UNKNOWN", 4, 0xFF);
            CmdType.$VALUES = new CmdType[]{CmdType.SetParam, CmdType.GetParam, CmdType.Activate, CmdType.Deactivate, CmdType.UNKNOWN};
        }

        private CmdType(String s, int v, int v1) {
        }

        public CmdType find(int v) {
        }

        private CmdType[] getValues() {
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
        }
    }

    private long activationTime;
    private CmdType cmdType;
    private DeviceType receiver;
    private int receiverId;
    private String serialNumber;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getActivationTime() {
    }

    public boolean getActiveStatus() {
    }

    public int getRetCode() {
    }

    public String getSerialNumber() {
        return this.get(1, this.getSerialNumberLength());
    }

    public int getSerialNumberLength() {
    }

    public boolean isReturnSuccessfully() {
    }

    public DataRTKGetActivateInfo setActivationTime(long v) {
    }

    public DataRTKGetActivateInfo setCmdType(CmdType dataRTKGetActivateInfo$CmdType0) {
    }

    public DataRTKGetActivateInfo setReceiver(DeviceType deviceType0, int v) {
    }

    public DataRTKGetActivateInfo setSerialNumber(String s) {
        this.serialNumber = s;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

