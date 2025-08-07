package dji.midware.data.model.P3;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;

public class DataFlycGetPushFlightRecord extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        private static final CmdType[] $VALUES;
        public static final enum CmdType AppRequest;
        public static final enum CmdType CreateFile;
        public static final enum CmdType Read;
        public static final enum CmdType Write;
        public static final enum CmdType WriteConfig;
        int data;

        static {
        }

        private CmdType(String s, int v, int v1) {
        }

        public static CmdType find(int v) {
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
            return (CmdType[])CmdType.$VALUES.clone();
        }
    }

    private static DataFlycGetPushFlightRecord instance;
    private CmdType mCmdType;
    private int mReceId;
    private int mReceType;
    private int mSeq;
    private int mSessionIndex;
    public int result;

    public DataFlycGetPushFlightRecord configRequest() {
        if(DJIProductManager.getInstance().dpo() == ProductType.Mammoth) {
            this.mReceType = 8;
            this.mReceId = 1;
        }
        else {
            this.mReceType = 3;
            this.mReceId = 6;
        }
        this.mSeq = 0;
        return this;
    }

    public DataFlycGetPushFlightRecord configRequest1860() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getCompressPackage() {
    }

    public byte[] getConfigPackage() {
        if(this._recData != null && this._recData.length > 10) {
            byte[] arr_b = new byte[this._recData.length - 10];
            System.arraycopy(this._recData, 10, arr_b, 0, this._recData.length - 10);
            return arr_b;
        }
        return null;
    }

    public String getFileName() {
    }

    public byte[] getFirstPackage() {
    }

    public static DataFlycGetPushFlightRecord getInstance() {
    }

    public Pack getPacks() {
    }

    public CmdType getRPCCommandId() {
    }

    public int getSendId() {
    }

    public int getSendType() {
    }

    public int getSeqs() {
    }

    public int getSessionId() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isConfigFinish() {
        return (((int)(((Integer)this.get(9, 1, Integer.class)))) & 1) == 0;
    }

    public DataFlycGetPushFlightRecord setCmdType(CmdType dataFlycGetPushFlightRecord$CmdType0) {
    }

    public DataFlycGetPushFlightRecord setReceId(int v) {
    }

    public DataFlycGetPushFlightRecord setReceType(int v) {
    }

    public DataFlycGetPushFlightRecord setSeqs(int v) {
    }

    public DataFlycGetPushFlightRecord setSessionIndex(int v) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

