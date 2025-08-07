package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycWayPointMissionPauseOrResume extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CMD extends Enum {
        private static final CMD[] $VALUES;
        public static final enum CMD PAUSE;
        public static final enum CMD RESUME;
        private int data;

        static {
            CMD.PAUSE = new CMD("PAUSE", 0, 0);
            CMD.RESUME = new CMD("RESUME", 1, 1);
            CMD.$VALUES = new CMD[]{CMD.PAUSE, CMD.RESUME};
        }

        private CMD(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CMD find(int v) {
        }

        public int value() {
        }

        public static CMD valueOf(String s) {
        }

        public static CMD[] values() {
            return (CMD[])CMD.$VALUES.clone();
        }
    }

    private CMD cmd;
    private static DataFlycWayPointMissionPauseOrResume instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycWayPointMissionPauseOrResume getInstance() {
    }

    public int getResult() {
    }

    public DataFlycWayPointMissionPauseOrResume setCMD(CMD dataFlycWayPointMissionPauseOrResume$CMD0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

