package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycFunctionControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FLYC_COMMAND extends Enum {
        private static final FLYC_COMMAND[] $VALUES;
        public static final enum FLYC_COMMAND AUTO_FLY;
        public static final enum FLYC_COMMAND AUTO_LANDING;
        public static final enum FLYC_COMMAND Calibration;
        public static final enum FLYC_COMMAND DeformProtecClose;
        public static final enum FLYC_COMMAND DeformProtecOpen;
        public static final enum FLYC_COMMAND DownDeform;
        public static final enum FLYC_COMMAND DropCalibration;
        public static final enum FLYC_COMMAND DropGohome;
        public static final enum FLYC_COMMAND DropLanding;
        public static final enum FLYC_COMMAND DropTakeOff;
        public static final enum FLYC_COMMAND DynamicHomePointClose;
        public static final enum FLYC_COMMAND DynamicHomePointOpen;
        public static final enum FLYC_COMMAND EXIT_MASS_CENTER_CALI;
        public static final enum FLYC_COMMAND EnterManaualMode;
        public static final enum FLYC_COMMAND FollowFunctionClose;
        public static final enum FLYC_COMMAND FollowFunctioonOpen;
        public static final enum FLYC_COMMAND ForceLanding;
        public static final enum FLYC_COMMAND ForceLanding2;
        public static final enum FLYC_COMMAND GOHOME;
        public static final enum FLYC_COMMAND HOMEPOINT_HOT;
        public static final enum FLYC_COMMAND HOMEPOINT_LOC;
        public static final enum FLYC_COMMAND HOMEPOINT_NOW;
        public static final enum FLYC_COMMAND IOCClose;
        public static final enum FLYC_COMMAND IOCOpen;
        public static final enum FLYC_COMMAND MASS_CENTER_CALI;
        public static final enum FLYC_COMMAND OTHER;
        public static final enum FLYC_COMMAND PRECISION_TAKE_OFF;
        public static final enum FLYC_COMMAND PackMode;
        public static final enum FLYC_COMMAND START_MOTOR;
        public static final enum FLYC_COMMAND STOP_MOTOR;
        public static final enum FLYC_COMMAND StopDeform;
        public static final enum FLYC_COMMAND UnPackMode;
        public static final enum FLYC_COMMAND UpDeform;
        private int data;

        static {
        }

        private FLYC_COMMAND(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FLYC_COMMAND find(int v) {
        }

        public int value() {
        }

        public static FLYC_COMMAND valueOf(String s) {
        }

        public static FLYC_COMMAND[] values() {
        }
    }

    private static DataFlycFunctionControl instance;
    private FLYC_COMMAND type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.type.value();
    }

    public static DataFlycFunctionControl getInstance() {
    }

    public DataFlycFunctionControl setCommand(FLYC_COMMAND dataFlycFunctionControl$FLYC_COMMAND0) {
        this.type = dataFlycFunctionControl$FLYC_COMMAND0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

