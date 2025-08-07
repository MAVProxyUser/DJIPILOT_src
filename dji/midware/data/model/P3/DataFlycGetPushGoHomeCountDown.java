package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetPushGoHomeCountDown extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GoHomePushActionType extends Enum {
        private static final GoHomePushActionType[] $VALUES;
        public static final enum GoHomePushActionType FORCE_LANDING;
        public static final enum GoHomePushActionType INTELLIGENT_LANDING;
        public static final enum GoHomePushActionType LOSE_SATELLITE_RESTORE;
        public static final enum GoHomePushActionType OTHER;
        private final int data;

        static {
            GoHomePushActionType.LOSE_SATELLITE_RESTORE = new GoHomePushActionType("LOSE_SATELLITE_RESTORE", 0, 0);
            GoHomePushActionType.FORCE_LANDING = new GoHomePushActionType("FORCE_LANDING", 1, 3);
            GoHomePushActionType.INTELLIGENT_LANDING = new GoHomePushActionType("INTELLIGENT_LANDING", 2, 4);
            GoHomePushActionType.OTHER = new GoHomePushActionType("OTHER", 3, 100);
            GoHomePushActionType.$VALUES = new GoHomePushActionType[]{GoHomePushActionType.LOSE_SATELLITE_RESTORE, GoHomePushActionType.FORCE_LANDING, GoHomePushActionType.INTELLIGENT_LANDING, GoHomePushActionType.OTHER};
        }

        private GoHomePushActionType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GoHomePushActionType find(int v) {
        }

        public int value() {
        }

        public static GoHomePushActionType valueOf(String s) {
        }

        public static GoHomePushActionType[] values() {
        }
    }

    private static DataFlycGetPushGoHomeCountDown instance;
    private int mCmdType;
    private int mSendAction;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public GoHomePushActionType getActionType() {
    }

    public int getCmdType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int getCountDownSec() {
    }

    public static DataFlycGetPushGoHomeCountDown getInstance() {
    }

    public int getNewCountingInSec() {
    }

    public DataFlycGetPushGoHomeCountDown setCmdType(int v) {
    }

    public DataFlycGetPushGoHomeCountDown setSendAction(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

