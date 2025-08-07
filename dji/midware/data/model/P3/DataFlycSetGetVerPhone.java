package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycSetGetVerPhone extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlycPhoneStatus extends Enum {
        private static final FlycPhoneStatus[] $VALUES;
        public static final enum FlycPhoneStatus BindOk;
        public static final enum FlycPhoneStatus NeedBind;
        public static final enum FlycPhoneStatus NotBind;
        public static final enum FlycPhoneStatus Unknown;
        int data;

        static {
        }

        private FlycPhoneStatus(String s, int v, int v1) {
        }

        public static FlycPhoneStatus find(int v) {
        }

        public static FlycPhoneStatus valueOf(String s) {
            return (FlycPhoneStatus)Enum.valueOf(FlycPhoneStatus.class, s);
        }

        public static FlycPhoneStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VerPhoneCmdType extends Enum {
        private static final VerPhoneCmdType[] $VALUES;
        public static final enum VerPhoneCmdType GET;
        public static final enum VerPhoneCmdType SET;
        public int data;

        static {
        }

        private VerPhoneCmdType(String s, int v, int v1) {
        }

        public static VerPhoneCmdType valueOf(String s) {
            return (VerPhoneCmdType)Enum.valueOf(VerPhoneCmdType.class, s);
        }

        public static VerPhoneCmdType[] values() {
        }
    }

    private VerPhoneCmdType mCmdType;
    private static DataFlycSetGetVerPhone mInstance;
    private String phone;
    private int phoneFlag;
    private int time;

    static {
    }

    private boolean checkCrc() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFlagTime() {
        return (int)(((Integer)this.get(1, 4, Integer.class)));
    }

    public static DataFlycSetGetVerPhone getInstance() {
    }

    public String getPhone() {
    }

    private byte[] getPhoneByte() {
        long v;
        try {
            v = Long.parseLong(this.phone);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            v = 0L;
        }
        byte[] arr_b = new byte[6];
        System.arraycopy(BytesUtil.Kkkkkkkkkk(v), 0, arr_b, 0, 6);
        return arr_b;
    }

    public FlycPhoneStatus getPhoneFlag() {
    }

    public void setCmdType(VerPhoneCmdType dataFlycSetGetVerPhone$VerPhoneCmdType0) {
        this.mCmdType = dataFlycSetGetVerPhone$VerPhoneCmdType0;
    }

    public void setCmdTypeGet() {
    }

    public void setCmdTypeSet() {
        this.mCmdType = VerPhoneCmdType.SET;
    }

    public void setFlagTime(int v) {
    }

    public void setPhone(String s) {
    }

    public void setPhoneFlag(FlycPhoneStatus dataFlycSetGetVerPhone$FlycPhoneStatus0) {
        this.phoneFlag = dataFlycSetGetVerPhone$FlycPhoneStatus0.data;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void syncStart() {
    }
}

