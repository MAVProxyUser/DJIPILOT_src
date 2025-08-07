package dji.common.remotecontroller;

import dji.common.Stick;
import dji.midware.data.config.P3.ProductType;

public class HardwareState {
    public static final class Builder {
        private Button c1Button;
        private Button c2Button;
        private Button c3Button;
        private FiveDButton fiveDButton;
        private FlightModeSwitch flightModeSwitch;
        private Button functionButton;
        private Button goHomeButton;
        private Stick left;
        private int leftDial;
        private Button menuButton;
        private Button pauseButton;
        private Button playbackButton;
        private Button recordButton;
        private Stick right;
        private RightDial rightDial;
        private Button shutterButton;
        private TransformationSwitch transformationSwitch;

        static Stick access$000(Builder hardwareState$Builder0) {
        }

        static Stick access$100(Builder hardwareState$Builder0) {
        }

        static Button access$1000(Builder hardwareState$Builder0) {
        }

        static Button access$1100(Builder hardwareState$Builder0) {
        }

        static Button access$1200(Builder hardwareState$Builder0) {
        }

        static Button access$1300(Builder hardwareState$Builder0) {
            return hardwareState$Builder0.c3Button;
        }

        static Button access$1400(Builder hardwareState$Builder0) {
        }

        static FiveDButton access$1500(Builder hardwareState$Builder0) {
        }

        static Button access$1600(Builder hardwareState$Builder0) {
        }

        static int access$200(Builder hardwareState$Builder0) {
        }

        static RightDial access$300(Builder hardwareState$Builder0) {
        }

        static TransformationSwitch access$400(Builder hardwareState$Builder0) {
            return hardwareState$Builder0.transformationSwitch;
        }

        static FlightModeSwitch access$500(Builder hardwareState$Builder0) {
            return hardwareState$Builder0.flightModeSwitch;
        }

        static Button access$600(Builder hardwareState$Builder0) {
        }

        static Button access$700(Builder hardwareState$Builder0) {
        }

        static Button access$800(Builder hardwareState$Builder0) {
        }

        static Button access$900(Builder hardwareState$Builder0) {
        }

        public HardwareState build() {
        }

        public Builder c1Button(Button hardwareState$Button0) {
        }

        public Builder c2Button(Button hardwareState$Button0) {
        }

        public Builder c3Button(Button hardwareState$Button0) {
        }

        public Builder fiveDButton(FiveDButton hardwareState$FiveDButton0) {
        }

        public Builder flightModeSwitch(FlightModeSwitch hardwareState$FlightModeSwitch0) {
            this.flightModeSwitch = hardwareState$FlightModeSwitch0;
            return this;
        }

        public Builder functionButton(Button hardwareState$Button0) {
        }

        public FiveDButton getFiveDButton() {
        }

        public Builder goHomeButton(Button hardwareState$Button0) {
        }

        public Builder leftDial(int v) {
        }

        public Builder leftStick(Stick stick0) {
        }

        public Builder menuButton(Button hardwareState$Button0) {
        }

        public Builder pauseButton(Button hardwareState$Button0) {
        }

        public Builder playbackButton(Button hardwareState$Button0) {
            this.playbackButton = hardwareState$Button0;
            return this;
        }

        public Builder recordButton(Button hardwareState$Button0) {
        }

        public Builder rightDial(RightDial hardwareState$RightDial0) {
        }

        public Builder rightStick(Stick stick0) {
        }

        public Builder shutterButton(Button hardwareState$Button0) {
        }

        public Builder transformationSwitch(TransformationSwitch hardwareState$TransformationSwitch0) {
        }
    }

    public static class Button {
        private boolean clicked;
        private boolean present;

        public Button() {
        }

        public Button(boolean z, boolean z1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            return this.present * 0x1F + this.clicked;
        }

        public boolean isClicked() {
            return this.clicked;
        }

        public boolean isPresent() {
            return this.present;
        }

        public void setClicked(boolean z) {
            this.clicked = z;
        }

        public void setPresent(boolean z) {
        }
    }

    public static class FiveDButton extends Button {
        private boolean clicked;
        private FiveDButtonDirection horizontalDirection;
        private boolean present;
        private FiveDButtonDirection verticalDirection;

        public FiveDButton(boolean z) {
            this.present = z;
        }

        public FiveDButton(boolean z, boolean z1) {
            super(z, z1);
            this.present = z;
            this.clicked = z1;
        }

        public FiveDButton(boolean z, boolean z1, FiveDButtonDirection hardwareState$FiveDButtonDirection0, FiveDButtonDirection hardwareState$FiveDButtonDirection1) {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public boolean equals(Object object0) {
        }

        public FiveDButtonDirection getHorizontalDirection() {
        }

        public FiveDButtonDirection getVerticalDirection() {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public int hashCode() {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public boolean isClicked() {
        }

        public boolean isClickedDirection() {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public boolean isPresent() {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public void setClicked(boolean z) {
        }

        public void setHorizontalDirection(FiveDButtonDirection hardwareState$FiveDButtonDirection0) {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public void setPresent(boolean z) {
        }

        public void setVerticalDirection(FiveDButtonDirection hardwareState$FiveDButtonDirection0) {
            this.verticalDirection = hardwareState$FiveDButtonDirection0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FiveDButtonDirection extends Enum {
        private static final FiveDButtonDirection[] $VALUES;
        public static final enum FiveDButtonDirection MIDDLE;
        public static final enum FiveDButtonDirection NEGATIVE;
        public static final enum FiveDButtonDirection POSITIVE;
        private int value;

        static {
            FiveDButtonDirection.MIDDLE = new FiveDButtonDirection("MIDDLE", 0, 0);
            FiveDButtonDirection.POSITIVE = new FiveDButtonDirection("POSITIVE", 1, 1);
            FiveDButtonDirection.NEGATIVE = new FiveDButtonDirection("NEGATIVE", 2, 2);
            FiveDButtonDirection.$VALUES = new FiveDButtonDirection[]{FiveDButtonDirection.MIDDLE, FiveDButtonDirection.POSITIVE, FiveDButtonDirection.NEGATIVE};
        }

        private FiveDButtonDirection(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        public static FiveDButtonDirection find(int v) {
            FiveDButtonDirection hardwareState$FiveDButtonDirection0 = FiveDButtonDirection.MIDDLE;
            for(int v1 = 0; v1 < FiveDButtonDirection.values().length; ++v1) {
                if(FiveDButtonDirection.values()[v1]._equals(v)) {
                    return FiveDButtonDirection.values()[v1];
                }
            }
            return hardwareState$FiveDButtonDirection0;
        }

        public int value() {
        }

        public static FiveDButtonDirection valueOf(String s) {
        }

        public static FiveDButtonDirection[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlightModeSwitch extends Enum {
        private static final FlightModeSwitch[] $VALUES;
        public static final enum FlightModeSwitch POSITION_ONE;
        public static final enum FlightModeSwitch POSITION_THREE;
        public static final enum FlightModeSwitch POSITION_TWO;
        private int value;

        static {
        }

        private FlightModeSwitch(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FlightModeSwitch find(ProductType productType0, int v) {
        }

        public int value() {
        }

        public static FlightModeSwitch valueOf(String s) {
        }

        public static FlightModeSwitch[] values() {
        }
    }

    public interface HardwareStateCallback {
        void onUpdate(HardwareState arg1);
    }

    public static class RightDial extends Button {
        private boolean isTurned;
        private int value;

        public RightDial() {
        }

        public RightDial(boolean z, boolean z1, int v) {
        }

        public RightDial(boolean z, boolean z1, boolean z2, int v) {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public boolean equals(Object object0) {
        }

        public int getValue() {
        }

        @Override  // dji.common.remotecontroller.HardwareState$Button
        public int hashCode() {
        }

        public boolean isTurned() {
        }

        @Override
        public String toString() {
        }
    }

    public static class TransformationSwitch {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class State extends Enum {
            private static final State[] $VALUES;
            public static final enum State DEPLOY;
            public static final enum State RETRACT;
            private int value;

            static {
            }

            private State(String s, int v, int v1) {
            }

            private boolean _equals(int v) {
                return this.value == v;
            }

            public static State find(int v) {
                State hardwareState$TransformationSwitch$State0 = State.RETRACT;
                for(int v1 = 0; v1 < State.values().length; ++v1) {
                    if(State.values()[v1]._equals(v)) {
                        return State.values()[v1];
                    }
                }
                return hardwareState$TransformationSwitch$State0;
            }

            public int value() {
            }

            public static State valueOf(String s) {
            }

            public static State[] values() {
            }
        }

        private boolean isPresent;
        private State state;

        public TransformationSwitch() {
        }

        public TransformationSwitch(State hardwareState$TransformationSwitch$State0) {
        }

        public TransformationSwitch(boolean z, State hardwareState$TransformationSwitch$State0) {
            this.isPresent = z;
            this.state = hardwareState$TransformationSwitch$State0;
        }

        @Override
        public boolean equals(Object object0) {
        }

        public State getState() {
        }

        @Override
        public int hashCode() {
            int v = this.isPresent * 0x1F;
            return this.state == null ? v : v + this.state.hashCode();
        }

        public boolean isPresent() {
        }

        public TransformationSwitch setPresent(boolean z) {
            this.isPresent = z;
            return this;
        }

        public void setState(State hardwareState$TransformationSwitch$State0) {
            this.state = hardwareState$TransformationSwitch$State0;
        }
    }

    private Button c1Button;
    private Button c2Button;
    private Button c3Button;
    private FiveDButton fiveDButton;
    private FlightModeSwitch flightModeSwitch;
    private Button functionButton;
    private Button goHomeButton;
    private Stick left;
    private int leftDial;
    private Button menuButton;
    private Button pauseButton;
    private Button playbackButton;
    private Button recordButton;
    private Stick right;
    private RightDial rightDial;
    private Button shutterButton;
    private TransformationSwitch transformationSwitch;

    private HardwareState(Builder hardwareState$Builder0) {
        this.left = Builder.access$000(hardwareState$Builder0);
        this.right = Builder.access$100(hardwareState$Builder0);
        this.leftDial = Builder.access$200(hardwareState$Builder0);
        this.rightDial = Builder.access$300(hardwareState$Builder0);
        this.transformationSwitch = Builder.access$400(hardwareState$Builder0);
        this.flightModeSwitch = Builder.access$500(hardwareState$Builder0);
        this.goHomeButton = Builder.access$600(hardwareState$Builder0);
        this.recordButton = Builder.access$700(hardwareState$Builder0);
        this.shutterButton = Builder.access$800(hardwareState$Builder0);
        this.playbackButton = Builder.access$900(hardwareState$Builder0);
        this.pauseButton = Builder.access$1000(hardwareState$Builder0);
        this.c1Button = Builder.access$1100(hardwareState$Builder0);
        this.c2Button = Builder.access$1200(hardwareState$Builder0);
        this.c3Button = Builder.access$1300(hardwareState$Builder0);
        this.functionButton = Builder.access$1400(hardwareState$Builder0);
        this.fiveDButton = Builder.access$1500(hardwareState$Builder0);
        this.menuButton = Builder.access$1600(hardwareState$Builder0);
    }

    HardwareState(Builder hardwareState$Builder0, dji.common.remotecontroller.HardwareState.1 hardwareState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Button getC1Button() {
    }

    public Button getC2Button() {
    }

    public Button getC3Button() {
    }

    public FiveDButton getFiveDButton() {
    }

    public FlightModeSwitch getFlightModeSwitch() {
    }

    public Button getFunctionButton() {
        return this.functionButton;
    }

    public Button getGoHomeButton() {
    }

    public int getLeftDial() {
    }

    public Stick getLeftStick() {
        return this.left;
    }

    public Button getMenuButton() {
    }

    public Button getPauseButton() {
    }

    public Button getPlaybackButton() {
    }

    public Button getRecordButton() {
    }

    public RightDial getRightDial() {
        return this.rightDial;
    }

    public Stick getRightStick() {
    }

    public Button getShutterButton() {
    }

    public TransformationSwitch getTransformationSwitch() {
    }

    @Override
    public int hashCode() {
    }

    public void setC1Button(Button hardwareState$Button0) {
    }

    public void setC2Button(Button hardwareState$Button0) {
    }

    public void setC3Button(Button hardwareState$Button0) {
    }

    public void setFiveDButton(FiveDButton hardwareState$FiveDButton0) {
    }

    public void setFlightModeSwitch(FlightModeSwitch hardwareState$FlightModeSwitch0) {
    }

    public void setGoHomeButton(Button hardwareState$Button0) {
    }

    public void setLeft(Stick stick0) {
    }

    public void setLeftDial(int v) {
    }

    public void setMenuButton(Button hardwareState$Button0) {
    }

    public void setPauseButton(Button hardwareState$Button0) {
    }

    public void setPlaybackButton(Button hardwareState$Button0) {
    }

    public void setRecordButton(Button hardwareState$Button0) {
    }

    public void setRight(Stick stick0) {
    }

    public void setRightDial(RightDial hardwareState$RightDial0) {
    }

    public void setShutterButton(Button hardwareState$Button0) {
    }

    public void setTransformationSwitch(TransformationSwitch hardwareState$TransformationSwitch0) {
    }

    class dji.common.remotecontroller.HardwareState.1 {
    }

}

