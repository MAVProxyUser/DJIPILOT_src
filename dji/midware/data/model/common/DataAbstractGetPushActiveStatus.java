package dji.midware.data.model.common;

import dji.log.DJILogHelper;
import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataAbstractGetPushActiveStatus extends DJICommonDataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIActiveVersion extends Enum {
        public static final enum DJIActiveVersion OTHER;
        public static final enum DJIActiveVersion Ver1_0;
        public static final enum DJIActiveVersion Ver1_1;
        public static final enum DJIActiveVersion Ver1_2;
        public static final enum DJIActiveVersion Ver1_3;
        private int data;
        private static final DJIActiveVersion[] kHr;

        static {
        }

        private DJIActiveVersion(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static DJIActiveVersion find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DJIActiveVersion valueOf(String s) {
        }

        public static DJIActiveVersion[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        public static final enum TYPE EagleGet;
        public static final enum TYPE EagleModuleNum;
        public static final enum TYPE EaglePush;
        public static final enum TYPE EagleRestart;
        public static final enum TYPE EagleSet;
        public static final enum TYPE EagleUserInfo;
        public static final enum TYPE FAIL;
        public static final enum TYPE GET;
        public static final enum TYPE GetVer;
        public static final enum TYPE OTHER;
        public static final enum TYPE PUSH;
        public static final enum TYPE SET;
        private int data;
        private int data1;
        private int data2;
        private static final TYPE[] kHs;

        static {
        }

        private TYPE(String s, int v, int v1) {
        }

        private TYPE(String s, int v, int v1, int v2) {
            super(s, v);
            this.data = v1;
            this.data1 = v2;
        }

        private TYPE(String s, int v, int v1, int v2, int v3) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
            TYPE dataAbstractGetPushActiveStatus$TYPE0 = TYPE.OTHER;
            for(int v1 = 0; v1 < TYPE.values().length; ++v1) {
                if(TYPE.values()[v1]._equals(v)) {
                    return TYPE.values()[v1];
                }
            }
            return dataAbstractGetPushActiveStatus$TYPE0;
        }

        public static TYPE findV3(int v) {
        }

        public int value() {
        }

        public int value(DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0) {
        }

        public static TYPE valueOf(String s) {
        }

        public static TYPE[] values() {
        }
    }

    protected String TAG;
    protected String ac;
    protected int activeStatus;
    protected int day;
    protected String getSN;
    protected int hour;
    protected int min;
    protected int month;
    protected String pushSN;
    protected int second;
    protected String sn;
    protected int snLen;
    protected int timeOffset;
    protected TYPE type;
    protected DJIActiveVersion version;
    protected int year;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        if(this.type == TYPE.GET) {
            this._sendData = new byte[1];
            this._sendData[0] = (byte)this.type.value(this.version);
            return;
        }
        int v = 10;
        if(this.type == TYPE.SET) {
            byte[] arr_b = BytesUtil.getBytes(this.sn);
            DJILogHelper.getInstance().LOGD("", "active set sn=" + this.sn, true, true);
            DJILogHelper.getInstance().LOGD("", "active set sn len=" + arr_b.length, true, true);
            if(this.version == DJIActiveVersion.Ver1_0) {
                this._sendData = new byte[19];
            }
            else {
                this._sendData = new byte[arr_b.length + 10];
                DJILogHelper.getInstance().LOGD("", "active set sn2 len=" + this._sendData.length, true, true);
            }
            this._sendData[0] = (byte)this.type.value(this.version);
            this._sendData[1] = (byte)this.activeStatus;
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.Rr(this.year), this._sendData, 2);
            this._sendData[4] = (byte)this.month;
            this._sendData[5] = (byte)this.day;
            this._sendData[6] = (byte)this.hour;
            this._sendData[7] = (byte)this.min;
            this._sendData[8] = (byte)this.second;
            if(this.version != DJIActiveVersion.Ver1_0) {
                int v1 = arr_b.length >= 16 ? 16 : arr_b.length;
                DJILogHelper.getInstance().LOGD("", "active set len=" + v1, false, true);
                this._sendData[9] = (byte)v1;
                if(arr_b.length > 0) {
                    System.arraycopy(arr_b, 0, this._sendData, 10, v1);
                    return;
                }
            }
            else if(arr_b.length > 0) {
                byte[] arr_b1 = this._sendData;
                if(arr_b.length < 10) {
                    v = arr_b.length;
                }
                System.arraycopy(arr_b, 0, arr_b1, 9, v);
                return;
            }
        }
        else if(this.type == TYPE.FAIL) {
            byte[] arr_b2 = BytesUtil.getBytes(this.sn);
            if(this.version == DJIActiveVersion.Ver1_0) {
                this._sendData = new byte[11];
                this._sendData[0] = (byte)this.type.value(this.version);
                System.arraycopy(arr_b2, 0, this._sendData, 1, 10);
                return;
            }
            this._sendData = new byte[arr_b2.length + 2];
            this._sendData[0] = (byte)this.type.value(this.version);
            this._sendData[1] = (byte)arr_b2.length;
            System.arraycopy(arr_b2, 0, this._sendData, 2, arr_b2.length);
        }
    }

    public boolean getActiveStatus() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }

    public int getDay() {
    }

    public int getHour() {
    }

    protected String getInvertSn(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder(v1);
        if(this._recData != null) {
            int v2 = v1 + v;
            if(v2 <= this._recData.length) {
                for(int v3 = v2 - 1; v3 >= v && 0xFF != this._recData[v3]; --v3) {
                    if(BytesUtil.Wwww(this._recData[v3])) {
                        stringBuilder0.append(((char)this._recData[v3]));
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    protected String getInvertSnOld(int v, int v1) {
    }

    public int getMin() {
    }

    public int getMonth() {
    }

    public String getPushSN() {
        if(this.pushSN.equals("")) {
            this.pushSN = this.getSN();
        }
        return this.pushSN;
    }

    public static String getRevertSn(byte[] arr_b, int v, int v1) {
    }

    protected String getRevertSn(int v, int v1) {
    }

    @Deprecated
    protected String getRevertSnOld(int v, int v1) {
        return this._recData == null || v + v1 > this._recData.length ? "" : this.get(v, v1);
    }

    public String getSN() {
    }

    public int getSecond() {
    }

    public long getTime() {
    }

    public TYPE getType() {
        return TYPE.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public DJIActiveVersion getVersion() {
    }

    public int getYear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isGetted() {
    }

    public boolean isPushSnAvailable() {
    }

    public DataAbstractGetPushActiveStatus setAc(String s) {
    }

    public DataAbstractGetPushActiveStatus setActiveStatus(boolean z) {
    }

    public DataAbstractGetPushActiveStatus setDay(int v) {
    }

    public DataAbstractGetPushActiveStatus setHour(int v) {
    }

    public DataAbstractGetPushActiveStatus setMin(int v) {
    }

    public DataAbstractGetPushActiveStatus setMonth(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    public DataAbstractGetPushActiveStatus setSN(String s) {
        this.sn = s;
        return this;
    }

    public DataAbstractGetPushActiveStatus setSecond(int v) {
    }

    public DataAbstractGetPushActiveStatus setType(TYPE dataAbstractGetPushActiveStatus$TYPE0) {
    }

    public DataAbstractGetPushActiveStatus setVersion(DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0) {
    }

    public DataAbstractGetPushActiveStatus setYear(int v) {
        this.year = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.common.DataAbstractGetPushActiveStatus.1 {
        static final int[] kHq;

        static {
        }
    }

}

