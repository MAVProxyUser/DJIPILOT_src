package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlyc2GetPushRtkAbnormalStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionRequired extends Enum {
        private static final ActionRequired[] $VALUES;
        public static final enum ActionRequired FLY_CAUTIOUSLY;
        public static final enum ActionRequired NO_ACTION_REQUIRED;
        public static final enum ActionRequired RESTART;
        private final int value;

        static {
        }

        private ActionRequired(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ActionRequired find(int v) {
        }

        public int value() {
        }

        public static ActionRequired valueOf(String s) {
        }

        public static ActionRequired[] values() {
        }
    }

    private static DataFlyc2GetPushRtkAbnormalStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getErrorCode() {
        return (int)(((Integer)this.get(0, 4, Integer.class)));
    }

    public static DataFlyc2GetPushRtkAbnormalStatus getInstance() {
    }

    public ActionRequired getOrienteeringActionRequired() {
    }

    public ActionRequired getPositioningActionRequired() {
    }

    public boolean isBaseStationFell() {
    }

    public boolean isBaseStationMoving() {
    }

    public boolean isBaseStationSourceChanged() {
    }

    public boolean isCourseNotMatched() {
    }

    public boolean isDataInvalid() {
    }

    public boolean isDisconnected() {
    }

    public boolean isFrequencyError() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 3 & 1) == 1;
    }

    public boolean isHeightDifferent() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 8 & 1) == 1;
    }

    public boolean isHeightInvalid() {
    }

    public boolean isHorizontalPositionInvalid() {
    }

    public boolean isHorizontalVelocityInvalid() {
    }

    public boolean isNoYawInAir() {
    }

    public boolean isPositionChangeRapidly() {
    }

    public boolean isPositionChangedSlowlyWhenStill() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 12 & 1) == 1;
    }

    public boolean isPositionSwitchOn() {
    }

    public boolean isRTKDisconnected() {
        return (((int)(((Integer)this.get(4, 2, Integer.class)))) & 1) == 1;
    }

    public boolean isRTKVersionNotMatched() {
    }

    public boolean isResultExceedsLimitation() {
    }

    public boolean isRtkHasBigDifferenceWithGps() {
    }

    public boolean isRtkSpeedAndPositionNotMatched() {
    }

    public boolean isSinglePositionDifferentWithFixPosition() {
    }

    public boolean isSpeedChangeRapidly() {
    }

    public boolean isSpeedChangedSlowlyWhenStill() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 13 & 1) == 1;
    }

    public boolean isStuck() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >>> 5 & 1) == 1;
    }

    public boolean isYawInvalid() {
        return (((int)(((Integer)this.get(4, 2, Integer.class)))) >>> 1 & 1) == 1;
    }

    public boolean isYawSwitchOn() {
    }
}

