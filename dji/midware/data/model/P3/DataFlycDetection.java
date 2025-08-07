package dji.midware.data.model.P3;

import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.nio.charset.Charset;

public class DataFlycDetection extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubCmdId extends Enum {
        public static final enum SubCmdId GetAllUUID;
        public static final enum SubCmdId GetCustomContent;
        public static final enum SubCmdId GetDJIAppFlag;
        public static final enum SubCmdId GetFlyPlan;
        public static final enum SubCmdId GetIsSetUUID;
        public static final enum SubCmdId GetLicense;
        public static final enum SubCmdId GetSwitch;
        public static final enum SubCmdId GetUUID;
        public static final enum SubCmdId Other;
        public static final enum SubCmdId PushLicense;
        public static final enum SubCmdId PushOsd;
        public static final enum SubCmdId SetAppLocation;
        public static final enum SubCmdId SetCustomContent;
        public static final enum SubCmdId SetDJIAppFlag;
        public static final enum SubCmdId SetFlyPlan;
        public static final enum SubCmdId SetLicense;
        public static final enum SubCmdId SetSwitch;
        public static final enum SubCmdId SetUUID;
        int data;
        private static final SubCmdId[] ktd;

        static {
        }

        private SubCmdId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SubCmdId find(int v) {
        }

        public int value() {
        }

        public static SubCmdId valueOf(String s) {
            return (SubCmdId)Enum.valueOf(SubCmdId.class, s);
        }

        public static SubCmdId[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Switch extends Enum {
        public static final enum Switch APPGPS;
        public static final enum Switch CustomContent;
        public static final enum Switch DroneID;
        public static final enum Switch FlyPlan;
        public static final enum Switch GPS;
        public static final enum Switch HomeGPS;
        public static final enum Switch Sn;
        public static final enum Switch UUID;
        private static final Switch[] kte;

        static {
        }

        private Switch(String s, int v) {
        }

        public static Switch valueOf(String s) {
        }

        public static Switch[] values() {
        }
    }

    private String customContent;
    private byte[][] ksT;
    private boolean[] ksU;
    private SubCmdId ksV;
    private static DataFlycDetection ksW;
    private String ksX;
    private int ksY;
    private int ksZ;
    private static final int kta;
    private int ktb;
    private int ktc;
    private String license;
    String uuid;

    public DataFlycDetection() {
    }

    public DataFlycDetection(SubCmdId dataFlycDetection$SubCmdId0) {
        this.ksT = new byte[SubCmdId.values().length][];
        this.ksU = new boolean[Switch.values().length];
        this.ksV = null;
        this.ksV = dataFlycDetection$SubCmdId0;
    }

    public void Ill(double f, double f1) {
    }

    public String JE() {
    }

    public double Mq(int v) {
    }

    public String Mr(int v) {
    }

    public int OO0(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, double f, double f1) {
    }

    public DataFlycDetection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubCmdId dataFlycDetection$SubCmdId0) {
        this.ksV = dataFlycDetection$SubCmdId0;
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z) {
        this.ksU = arr_z;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String dtO() {
    }

    public boolean[] dtP() {
    }

    public int dtQ() {
    }

    public int dtR() {
    }

    public double dtS() {
    }

    public double dtT() {
    }

    public String dtU() {
    }

    public String dtV() {
    }

    public String dtW() {
    }

    public String dtX() {
        if(this._recData != null && this._recData.length > 1) {
            int v = this._recData[28];
            return v <= 0 ? "" : new String(this._recData, 29, v, Charset.forName("UTF-8"));
        }
        return "";
    }

    public boolean dtY() {
    }

    public boolean dtZ() {
    }

    public String[] dua() {
        String[] arr_s = null;
        if(this._recData != null && this._recData.length > 2) {
            int v = this._recData[2];
            if(v == 0) {
                return null;
            }
            arr_s = new String[v];
            int v1 = 3;
            for(int v2 = 0; v2 < v; ++v2) {
                int v3 = (int)(((Integer)this.get(v1, 2, Integer.class)));
                int v4 = (int)(((Integer)this.get(v1 + 2, 1, Integer.class)));
                int v5 = (int)(((Integer)this.get(v1 + 3, 1, Integer.class)));
                int v6 = (int)(((Integer)this.get(v1 + 4, 1, Integer.class)));
                int v7 = (int)(((Integer)this.get(v1 + 5, 1, Integer.class)));
                int v8 = (int)(((Integer)this.get(v1 + 6, 1, Integer.class)));
                int v9 = (int)(((Integer)this.get(v1 + 7, 1, Integer.class)));
                String s = new String(this._recData, v1 + 8, v9, Charset.forName("UTF-8"));
                v1 = v1 + 8 + v9;
                arr_s[v2] = v3 + " " + v4 + " " + v5 + " " + v6 + " " + v7 + " " + v8 + "@" + s;
            }
        }
        return arr_s;
    }

    public Ccode dub() {
    }

    public String getCustomContent() {
        if(this._recData != null && this._recData.length > 2) {
            int v = this._recData[2];
            DJILog.d("CustomContent", "getCustomContent ：" + BytesUtil.Kkkkkkkkkkkkkkkkkkkk(this._recData), new Object[0]);
            if(v > 0) {
                if(v > this._recData.length - 3) {
                    v = this._recData.length - 3;
                }
                return new String(this._recData, 4, v - 1, Charset.forName("UTF-8"));
            }
        }
        return "";
    }

    public String getDroneId() {
    }

    public DroneType getDroneType() {
    }

    public static DataFlycDetection getInstance() {
        DataFlycDetection dataFlycDetection0;
        Class class0 = DataFlycDetection.class;
        synchronized(class0) {
            if(DataFlycDetection.ksW == null) {
                DataFlycDetection.ksW = new DataFlycDetection(null);
            }
            dataFlycDetection0 = DataFlycDetection.ksW;
        }
        return dataFlycDetection0;
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return ((double)(((Double)this.get(22, 4, Double.class)))) * 180.0 / 3.141593;
    }

    public int getPitch() {
        return (short)(((Short)this.get(40, 2, Short.class)));
    }

    public int getRelativeHeight() {
    }

    public int getRoll() {
    }

    public String getUuid() {
    }

    public int getXSpeed() {
        return (short)(((Short)this.get(34, 2, Short.class)));
    }

    public int getYSpeed() {
    }

    public int getYaw() {
    }

    public int getZSpeed() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void wa(String s) {
    }

    public void xW(String s) {
    }

    public DataFlycDetection xX(String s) {
    }
}

