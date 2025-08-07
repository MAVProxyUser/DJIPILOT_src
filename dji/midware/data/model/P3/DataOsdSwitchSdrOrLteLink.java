package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSwitchSdrOrLteLink extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LinkMode extends Enum {
        public static final enum LinkMode LTE;
        public static final enum LinkMode NONE;
        public static final enum LinkMode SDR;
        public static final enum LinkMode UNKNOWN;
        private static final LinkMode[] kAD;
        byte value;

        static {
        }

        private LinkMode(String s, int v, int v1) {
        }

        public static LinkMode find(int v) {
        }

        public static LinkMode valueOf(String s) {
        }

        public static LinkMode[] values() {
        }
    }

    private LinkMode kAB;
    private boolean kAC;
    private MODE kqz;
    private boolean kxz;

    public DataOsdSwitchSdrOrLteLink Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMaster$MODE0) {
    }

    public DataOsdSwitchSdrOrLteLink Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkMode dataOsdSwitchSdrOrLteLink$LinkMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataOsdSwitchSdrOrLteLink tc(boolean z) {
        this.kxz = z;
        return this;
    }

    public DataOsdSwitchSdrOrLteLink td(boolean z) {
    }
}

