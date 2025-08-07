package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalNewResetAndSetMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ReturnCenterCmd extends Enum {
        public static final enum ReturnCenterCmd INVALID;
        public static final enum ReturnCenterCmd PITCH_CENTER;
        public static final enum ReturnCenterCmd PITCH_UP_OR_DOWN;
        public static final enum ReturnCenterCmd PITCH_UP_OR_DOWN_WITH_YAW_CENTER;
        public static final enum ReturnCenterCmd PITCH_YAW_CENTER;
        public static final enum ReturnCenterCmd YAW_CENTER;
        private static final ReturnCenterCmd[] kwB;
        private int value;

        static {
        }

        private ReturnCenterCmd(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ReturnCenterCmd find(int v) {
            ReturnCenterCmd dataGimbalNewResetAndSetMode$ReturnCenterCmd0 = ReturnCenterCmd.INVALID;
            for(int v1 = 0; v1 < ReturnCenterCmd.values().length; ++v1) {
                if(ReturnCenterCmd.values()[v1]._equals(v)) {
                    return ReturnCenterCmd.values()[v1];
                }
            }
            return dataGimbalNewResetAndSetMode$ReturnCenterCmd0;
        }

        public int value() {
        }

        public static ReturnCenterCmd valueOf(String s) {
        }

        public static ReturnCenterCmd[] values() {
        }
    }

    private ReturnCenterCmd kwA;
    private MODE kwz;

    public DataGimbalNewResetAndSetMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataGimbalControl$MODE0) {
    }

    public DataGimbalNewResetAndSetMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnCenterCmd dataGimbalNewResetAndSetMode$ReturnCenterCmd0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

