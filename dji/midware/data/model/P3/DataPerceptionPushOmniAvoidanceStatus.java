package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataPerceptionPushOmniAvoidanceStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OmniAvoidanceState extends Enum {
        public static final enum OmniAvoidanceState Close;
        public static final enum OmniAvoidanceState Disable;
        public static final enum OmniAvoidanceState Working;
        private static final OmniAvoidanceState[] kAZ;

        static {
        }

        private OmniAvoidanceState(String s, int v) {
            super(s, v);
        }

        public static OmniAvoidanceState valueOf(String s) {
        }

        public static OmniAvoidanceState[] values() {
        }
    }

    static class SingletonHolder {
        private static final DataPerceptionPushOmniAvoidanceStatus kBa;

        static {
            SingletonHolder.kBa = new DataPerceptionPushOmniAvoidanceStatus(true, null);
        }

        static DataPerceptionPushOmniAvoidanceStatus dwr() {
        }
    }

    private static final String TAG;

    private DataPerceptionPushOmniAvoidanceStatus(boolean z) {
    }

    DataPerceptionPushOmniAvoidanceStatus(boolean z, dji.midware.data.model.P3.DataPerceptionPushOmniAvoidanceStatus.1 dataPerceptionPushOmniAvoidanceStatus$10) {
        this(z);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dwb() {
    }

    public boolean dwc() {
    }

    public boolean dwd() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 4) != 0;
    }

    public boolean dwe() {
    }

    public boolean dwf() {
    }

    public boolean dwg() {
    }

    public boolean dwh() {
    }

    public boolean dwi() {
    }

    public boolean dwj() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 0x100) != 0;
    }

    public boolean dwk() {
    }

    public boolean dwl() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 0x400) != 0;
    }

    public boolean dwm() {
    }

    public boolean dwn() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 0x1000) != 0;
    }

    public boolean dwo() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 0x2000) != 0;
    }

    public boolean dwp() {
    }

    public boolean dwq() {
    }

    public static DataPerceptionPushOmniAvoidanceStatus getInstance() {
    }

    class dji.midware.data.model.P3.DataPerceptionPushOmniAvoidanceStatus.1 {
    }

}

