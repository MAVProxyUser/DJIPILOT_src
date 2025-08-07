package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterRestartDrone extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PowerAction extends Enum {
        public static final enum PowerAction POWER_OFF;
        public static final enum PowerAction REBOOT;
        private static final PowerAction[] koH;

        static {
        }

        private PowerAction(String s, int v) {
            super(s, v);
        }

        public static PowerAction valueOf(String s) {
        }

        public static PowerAction[] values() {
        }
    }

    public static final byte[] koD;
    public static final byte[] koE;
    private PowerAction koF;

    static {
        DataCenterRestartDrone.koD = new byte[]{0x72, 101, 98, 0x6F, 0x6F, 0x74};
        DataCenterRestartDrone.koE = new byte[]{0x70, 0x77, 100, 0x6F, 0x77, 110};
    }

    public DataCenterRestartDrone Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PowerAction dataCenterRestartDrone$PowerAction0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataCenterRestartDrone.1 {
        static final int[] koG;

        static {
        }
    }

}

