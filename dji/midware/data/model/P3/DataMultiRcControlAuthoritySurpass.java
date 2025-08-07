package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataMultiRcControlAuthoritySurpass extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCAuthSurpassError extends Enum {
        public static final enum RCAuthSurpassError DEVICE_LOCKED;
        public static final enum RCAuthSurpassError DEVICE_OFFLINE;
        public static final enum RCAuthSurpassError IS_OWNER;
        public static final enum RCAuthSurpassError OTHER;
        public static final enum RCAuthSurpassError OWNER_OFFLINE;
        public static final enum RCAuthSurpassError SUCCESS;
        private static final RCAuthSurpassError[] kxM;
        private int value;

        static {
        }

        private RCAuthSurpassError(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static RCAuthSurpassError find(int v) {
        }

        public static RCAuthSurpassError valueOf(String s) {
        }

        public static RCAuthSurpassError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCAuthority extends Enum {
        public static final enum RCAuthority FlightControlAuth;
        public static final enum RCAuthority Gimbal1ControlAuth;
        public static final enum RCAuthority Gimbal2ControlAuth;
        public static final enum RCAuthority Gimbal3ControlAuth;
        public static final enum RCAuthority Unknown;
        private static final RCAuthority[] kxN;
        private int value;

        static {
        }

        private RCAuthority(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static RCAuthority find(int v) {
        }

        public int value() {
        }

        public static RCAuthority valueOf(String s) {
        }

        public static RCAuthority[] values() {
        }
    }

    static class SingletonHolder {
        private static final DataMultiRcControlAuthoritySurpass kxO;

        static {
        }

        static DataMultiRcControlAuthoritySurpass dvh() {
        }
    }

    private boolean kxI;
    private boolean kxJ;
    private boolean kxK;
    private boolean kxL;

    public DataMultiRcControlAuthoritySurpass Www(ArrayList arrayList0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int dvg() {
        int v = this.kxI ? 1 : 0;
        if(this.kxJ) {
            ++v;
        }
        if(this.kxK) {
            ++v;
        }
        return this.kxL ? v + 1 : v;
    }

    public static DataMultiRcControlAuthoritySurpass getInstance() {
        return SingletonHolder.dvh();
    }

    public void sG(boolean z) {
        this.kxJ = z;
    }

    public void sH(boolean z) {
    }

    public void sI(boolean z) {
    }

    public void setControlFlight(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

