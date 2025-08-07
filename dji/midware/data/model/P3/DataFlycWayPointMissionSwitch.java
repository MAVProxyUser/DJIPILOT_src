package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycWayPointMissionSwitch extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CMD extends Enum {
        private static final CMD[] $VALUES;
        public static final enum CMD CANCEL;
        public static final enum CMD START;
        private int data;

        static {
        }

        private CMD(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CMD find(int v) {
            CMD dataFlycWayPointMissionSwitch$CMD0 = CMD.START;
            for(int v1 = 0; v1 < CMD.values().length; ++v1) {
                if(CMD.values()[v1]._equals(v)) {
                    return CMD.values()[v1];
                }
            }
            return dataFlycWayPointMissionSwitch$CMD0;
        }

        public int value() {
        }

        public static CMD valueOf(String s) {
            return (CMD)Enum.valueOf(CMD.class, s);
        }

        public static CMD[] values() {
        }
    }

    private CMD cmd;
    private static DataFlycWayPointMissionSwitch instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycWayPointMissionSwitch getInstance() {
        DataFlycWayPointMissionSwitch dataFlycWayPointMissionSwitch0;
        Class class0 = DataFlycWayPointMissionSwitch.class;
        synchronized(class0) {
            if(DataFlycWayPointMissionSwitch.instance == null) {
                DataFlycWayPointMissionSwitch.instance = new DataFlycWayPointMissionSwitch();
            }
            dataFlycWayPointMissionSwitch0 = DataFlycWayPointMissionSwitch.instance;
        }
        return dataFlycWayPointMissionSwitch0;
    }

    public int getResult() {
    }

    public DataFlycWayPointMissionSwitch setCMD(CMD dataFlycWayPointMissionSwitch$CMD0) {
        this.cmd = dataFlycWayPointMissionSwitch$CMD0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

