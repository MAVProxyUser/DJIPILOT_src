package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycFollowMeMissionSwitch extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FOLLOWMEMISSIONSWITCH extends Enum {
        private static final FOLLOWMEMISSIONSWITCH[] $VALUES;
        public static final enum FOLLOWMEMISSIONSWITCH PAUSE;
        public static final enum FOLLOWMEMISSIONSWITCH RESUME;
        private int data;

        static {
            FOLLOWMEMISSIONSWITCH.PAUSE = new FOLLOWMEMISSIONSWITCH("PAUSE", 0, 0);
            FOLLOWMEMISSIONSWITCH.RESUME = new FOLLOWMEMISSIONSWITCH("RESUME", 1, 1);
            FOLLOWMEMISSIONSWITCH.$VALUES = new FOLLOWMEMISSIONSWITCH[]{FOLLOWMEMISSIONSWITCH.PAUSE, FOLLOWMEMISSIONSWITCH.RESUME};
        }

        private FOLLOWMEMISSIONSWITCH(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FOLLOWMEMISSIONSWITCH find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FOLLOWMEMISSIONSWITCH valueOf(String s) {
        }

        public static FOLLOWMEMISSIONSWITCH[] values() {
        }
    }

    private static DataFlycFollowMeMissionSwitch instance;
    private FOLLOWMEMISSIONSWITCH missionSwitch;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycFollowMeMissionSwitch getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public DataFlycFollowMeMissionSwitch missionSwitch(FOLLOWMEMISSIONSWITCH dataFlycFollowMeMissionSwitch$FOLLOWMEMISSIONSWITCH0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

