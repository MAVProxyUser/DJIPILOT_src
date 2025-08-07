package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcRequestGimbalCtrPermission extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcGimbalError extends Enum {
        private static final RcGimbalError[] $VALUES;
        public static final enum RcGimbalError Getted;
        public static final enum RcGimbalError OTHER;
        public static final enum RcGimbalError Refused;
        public static final enum RcGimbalError TimeOut;
        private int data;

        static {
        }

        private RcGimbalError(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static RcGimbalError find(int v) {
            RcGimbalError dataRcRequestGimbalCtrPermission$RcGimbalError0 = RcGimbalError.OTHER;
            for(int v1 = 0; v1 < RcGimbalError.values().length; ++v1) {
                if(RcGimbalError.values()[v1]._equals(v)) {
                    return RcGimbalError.values()[v1];
                }
            }
            return dataRcRequestGimbalCtrPermission$RcGimbalError0;
        }

        public int value() {
        }

        public static RcGimbalError valueOf(String s) {
        }

        public static RcGimbalError[] values() {
        }
    }

    private static DataRcRequestGimbalCtrPermission instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RcGimbalError getError(Ccode ccode0) {
    }

    public static DataRcRequestGimbalCtrPermission getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

