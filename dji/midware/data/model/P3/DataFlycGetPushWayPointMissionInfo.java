package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushWayPointMissionInfo extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RunningStatus extends Enum {
        private static final RunningStatus[] $VALUES;
        public static final enum RunningStatus NotRunning;
        public static final enum RunningStatus Paused;
        public static final enum RunningStatus Running;
        private int data;

        static {
        }

        private RunningStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static RunningStatus find(int v) {
        }

        public int value() {
        }

        public static RunningStatus valueOf(String s) {
        }

        public static RunningStatus[] values() {
        }
    }

    private static DataFlycGetPushWayPointMissionInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCurrentHeight() {
    }

    public int getCurrentStatus() {
    }

    public int getErrorNotification() {
    }

    public int getFollowMeDistance() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public int getFollowMeGpsLevel() {
    }

    public int getFollowMeReason() {
    }

    public int getFollowMeStatus() {
        return ((int)(((Integer)this.get(1, 1, Integer.class)))) & 15;
    }

    public int getHotPointMissionStatus() {
    }

    public int getHotPointRadius() {
    }

    public int getHotPointReason() {
    }

    public int getHotPointSpeed() {
    }

    public static DataFlycGetPushWayPointMissionInfo getInstance() {
    }

    public int getLastMissionType() {
    }

    public int getLimitedHeight() {
    }

    public float getMaxHotPointSpeed() {
    }

    public int getMissionStatus() {
    }

    public int getMissionType() {
    }

    public int getReserved() {
    }

    public RunningStatus getRunningStatus() {
    }

    public int getTargetWayPoint() {
    }

    public int getWayPointStatus() {
    }

    public int getWaypointMissionVelocity() {
    }

    public boolean isBroken() {
        return this.getMissionType() == 6 && (((int)(((Integer)this.get(2, 1, Integer.class)))) & 1) != 0;
    }

    public boolean isCameraTrackingEnabled() {
        return ((int)(((Integer)this.get(6, 1, Integer.class)))) == 1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isClockwise() {
    }

    public boolean isHotPointClockwise() {
    }

    public boolean isPositionValid() {
    }

    public int isTrackingEnabled() {
    }

    public boolean isVelocityControl() {
    }
}

