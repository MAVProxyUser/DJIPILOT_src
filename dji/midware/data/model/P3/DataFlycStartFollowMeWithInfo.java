package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycStartFollowMeWithInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FOLLOWMODE extends Enum {
        private static final FOLLOWMODE[] $VALUES;
        public static final enum FOLLOWMODE Relative_mode;
        public static final enum FOLLOWMODE Route_mode;
        public static final enum FOLLOWMODE Smart_mode;
        private int data;

        static {
        }

        private FOLLOWMODE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static FOLLOWMODE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FOLLOWMODE valueOf(String s) {
        }

        public static FOLLOWMODE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class YAWMODE extends Enum {
        private static final YAWMODE[] $VALUES;
        public static final enum YAWMODE Point_To_Target;
        public static final enum YAWMODE Use_Remote_Controll;
        private int data;

        static {
            YAWMODE.Point_To_Target = new YAWMODE("Point_To_Target", 0, 0);
            YAWMODE.Use_Remote_Controll = new YAWMODE("Use_Remote_Controll", 1, 1);
            YAWMODE.$VALUES = new YAWMODE[]{YAWMODE.Point_To_Target, YAWMODE.Use_Remote_Controll};
        }

        private YAWMODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static YAWMODE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static YAWMODE valueOf(String s) {
        }

        public static YAWMODE[] values() {
        }
    }

    private FOLLOWMODE followMode;
    private static DataFlycStartFollowMeWithInfo instance;
    private short mAltitude;
    private int mAppSource;
    private short mHeading;
    private int mSensitivity;
    private double mUserLatitude;
    private double mUserLongitude;
    private YAWMODE yawMode;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[23];
        this._sendData[0] = (byte)this.followMode.value();
        this._sendData[1] = (byte)this.yawMode.value();
        System.arraycopy(BytesUtil.Sssssssss(this.mUserLatitude), 0, this._sendData, 2, 8);
        System.arraycopy(BytesUtil.Sssssssss(this.mUserLongitude), 0, this._sendData, 10, 8);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mAltitude), 0, this._sendData, 18, 2);
        System.arraycopy(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mHeading), 0, this._sendData, 20, 2);
        this._sendData[22] = (byte)(this.mSensitivity & 0x3F | this.mAppSource << 6);
    }

    public static DataFlycStartFollowMeWithInfo getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public DataFlycStartFollowMeWithInfo setAltitude(short v) {
    }

    public DataFlycStartFollowMeWithInfo setFollowMode(FOLLOWMODE dataFlycStartFollowMeWithInfo$FOLLOWMODE0) {
        this.followMode = dataFlycStartFollowMeWithInfo$FOLLOWMODE0;
        return this;
    }

    public DataFlycStartFollowMeWithInfo setHeading(short v) {
    }

    public DataFlycStartFollowMeWithInfo setSensitivity(int v) {
        this.mSensitivity = v;
        return this;
    }

    public DataFlycStartFollowMeWithInfo setUserLatitude(double f) {
    }

    public DataFlycStartFollowMeWithInfo setUserLongitude(double f) {
    }

    public DataFlycStartFollowMeWithInfo setYawMode(YAWMODE dataFlycStartFollowMeWithInfo$YAWMODE0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

