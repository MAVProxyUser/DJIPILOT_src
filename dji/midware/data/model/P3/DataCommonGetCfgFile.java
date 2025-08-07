package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCommonGetCfgFile extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIUpgradeFileType extends Enum {
        private static final DJIUpgradeFileType[] $VALUES;
        public static final enum DJIUpgradeFileType CFG;
        public static final enum DJIUpgradeFileType LICENSE;
        public static final enum DJIUpgradeFileType LOG;
        public static final enum DJIUpgradeFileType OTHER;
        public static final enum DJIUpgradeFileType PACKAGE_VERSION;
        private int data;

        static {
        }

        private DJIUpgradeFileType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIUpgradeFileType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DJIUpgradeFileType valueOf(String s) {
        }

        public static DJIUpgradeFileType[] values() {
        }
    }

    private static DataCommonGetCfgFile instance;
    private long length;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private long offset;
    private DJIUpgradeFileType type;

    static {
    }

    public DataCommonGetCfgFile() {
        this.offset = 0L;
        this.length = 0L;
        this.mReceiveType = DeviceType.DM368;
        this.mReceiveId = 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[9];
        this._sendData[0] = (byte)this.type.value();
        System.arraycopy(BytesUtil.am(this.offset), 0, this._sendData, 1, 4);
        System.arraycopy(BytesUtil.am(this.length), 0, this._sendData, 5, 4);
    }

    public int getBuffer(byte[] arr_b) {
    }

    public byte[] getDataByte() {
    }

    public static DataCommonGetCfgFile getInstance() {
        DataCommonGetCfgFile dataCommonGetCfgFile0;
        Class class0 = DataCommonGetCfgFile.class;
        synchronized(class0) {
            if(DataCommonGetCfgFile.instance == null) {
                DataCommonGetCfgFile.instance = new DataCommonGetCfgFile();
            }
            dataCommonGetCfgFile0 = DataCommonGetCfgFile.instance;
        }
        return dataCommonGetCfgFile0;
    }

    public long getRelLength() {
    }

    public long getRemainLength() {
    }

    public DataCommonGetCfgFile setLength(long v) {
    }

    public DataCommonGetCfgFile setOffset(long v) {
    }

    public DataCommonGetCfgFile setReceiveId(int v) {
    }

    public DataCommonGetCfgFile setReceiveType(DeviceType deviceType0) {
    }

    public DataCommonGetCfgFile setType(DJIUpgradeFileType dataCommonGetCfgFile$DJIUpgradeFileType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

