package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetWaypointInterruption extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InterruptionResult extends Enum {
        private static final InterruptionResult[] $VALUES;
        public static final enum InterruptionResult INVALID_BEFORE_FIRST_WAYPOINT;
        public static final enum InterruptionResult INVALID_MISSION_COMPLETED;
        public static final enum InterruptionResult VALID;
        private final int data;

        static {
            InterruptionResult.VALID = new InterruptionResult("VALID", 0, 0);
            InterruptionResult.INVALID_MISSION_COMPLETED = new InterruptionResult("INVALID_MISSION_COMPLETED", 1, 1);
            InterruptionResult.INVALID_BEFORE_FIRST_WAYPOINT = new InterruptionResult("INVALID_BEFORE_FIRST_WAYPOINT", 2, 2);
            InterruptionResult.$VALUES = new InterruptionResult[]{InterruptionResult.VALID, InterruptionResult.INVALID_MISSION_COMPLETED, InterruptionResult.INVALID_BEFORE_FIRST_WAYPOINT};
        }

        private InterruptionResult(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static InterruptionResult find(int v) {
        }

        public int value() {
        }

        public static InterruptionResult valueOf(String s) {
        }

        public static InterruptionResult[] values() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAltitude() {
    }

    public int getCurrentIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return ((double)(((Double)this.get(1, 8, Double.class)))) * 180.0 / 3.141593;
    }

    public int getMissionId() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

