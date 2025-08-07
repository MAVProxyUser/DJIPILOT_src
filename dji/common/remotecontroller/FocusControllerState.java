package dji.common.remotecontroller;

public class FocusControllerState {
    public static final class Builder {
        private ControlType controlType;
        private Direction direction;
        private boolean isWorking;

        static boolean access$000(Builder focusControllerState$Builder0) {
        }

        static ControlType access$100(Builder focusControllerState$Builder0) {
        }

        static Direction access$200(Builder focusControllerState$Builder0) {
            return focusControllerState$Builder0.direction;
        }

        public FocusControllerState build() {
        }

        public Builder controlType(ControlType focusControllerState$ControlType0) {
            this.controlType = focusControllerState$ControlType0;
            return this;
        }

        public Builder direction(Direction focusControllerState$Direction0) {
        }

        public Builder isWorking(boolean z) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlType extends Enum {
        private static final ControlType[] $VALUES;
        public static final enum ControlType APERTURE;
        public static final enum ControlType FOCAL_LENGTH;
        public static final enum ControlType FOCUS_DISTANCE;
        public static final enum ControlType UNKNOWN;

        static {
        }

        private ControlType(String s, int v) {
        }

        public static ControlType valueOf(String s) {
        }

        public static ControlType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Direction extends Enum {
        private static final Direction[] $VALUES;
        public static final enum Direction CLOCKWISE;
        public static final enum Direction COUNTER_CLOCKWISE;
        public static final enum Direction UNKNOWN;

        static {
        }

        private Direction(String s, int v) {
            super(s, v);
        }

        public static Direction valueOf(String s) {
        }

        public static Direction[] values() {
            return (Direction[])Direction.$VALUES.clone();
        }
    }

    public interface FocusControllerStateCallback {
        void onUpdate(FocusControllerState arg1);
    }

    private ControlType controlType;
    private Direction direction;
    private boolean isWorking;

    private FocusControllerState(Builder focusControllerState$Builder0) {
    }

    FocusControllerState(Builder focusControllerState$Builder0, dji.common.remotecontroller.FocusControllerState.1 focusControllerState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ControlType getControlType() {
    }

    public Direction getDirection() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isWorking() {
    }

    class dji.common.remotecontroller.FocusControllerState.1 {
    }

}

