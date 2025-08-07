package dji.common.handheld;

import dji.common.Stick;

public class HardwareState {
    public static final class Builder {
        private boolean isModeButtonBeingPressed;
        private boolean isTriggerBeingPressed;
        private HandheldButtonClickEvent modeButton;
        private RecordAndShutterButtons recordAndShutterButtons;
        private Stick stick;
        private StickHorizontalDirection stickHorizontalDirection;
        private StickVerticalDirection stickVerticalDirection;
        private HandheldButtonClickEvent triggerButton;
        private ZoomState zoomState;

        static RecordAndShutterButtons access$000(Builder hardwareState$Builder0) {
        }

        static HandheldButtonClickEvent access$100(Builder hardwareState$Builder0) {
        }

        static HandheldButtonClickEvent access$200(Builder hardwareState$Builder0) {
        }

        static StickVerticalDirection access$300(Builder hardwareState$Builder0) {
        }

        static StickHorizontalDirection access$400(Builder hardwareState$Builder0) {
        }

        static Stick access$500(Builder hardwareState$Builder0) {
        }

        static boolean access$600(Builder hardwareState$Builder0) {
        }

        static boolean access$700(Builder hardwareState$Builder0) {
        }

        static ZoomState access$800(Builder hardwareState$Builder0) {
        }

        public HardwareState build() {
            return new HardwareState(this, null);
        }

        public Builder isModeButtonBeingPressed(boolean z) {
        }

        public Builder isTriggerBeingPressed(boolean z) {
            this.isTriggerBeingPressed = z;
            return this;
        }

        public Builder modeButton(HandheldButtonClickEvent handheldButtonClickEvent0) {
            this.modeButton = handheldButtonClickEvent0;
            return this;
        }

        public Builder recordAndShutterButtons(RecordAndShutterButtons recordAndShutterButtons0) {
        }

        public Builder stick(Stick stick0) {
            this.stick = stick0;
            return this;
        }

        public Builder stickHorizontalDirection(StickHorizontalDirection stickHorizontalDirection0) {
        }

        public Builder stickVerticalDirection(StickVerticalDirection stickVerticalDirection0) {
        }

        public Builder triggerButton(HandheldButtonClickEvent handheldButtonClickEvent0) {
        }

        public Builder zoom(ZoomState zoomState0) {
        }
    }

    public interface Callback {
        void onUpdate(HardwareState arg1);
    }

    private final boolean isModeButtonBeingPressed;
    private final boolean isTriggerBeingPressed;
    private final HandheldButtonClickEvent modeButton;
    private final RecordAndShutterButtons recordAndShutterButtons;
    private final Stick stick;
    private final StickHorizontalDirection stickHorizontalDirection;
    private final StickVerticalDirection stickVerticalDirection;
    private final HandheldButtonClickEvent triggerButton;
    private final ZoomState zoomState;

    private HardwareState(Builder hardwareState$Builder0) {
    }

    HardwareState(Builder hardwareState$Builder0, dji.common.handheld.HardwareState.1 hardwareState$10) {
        this(hardwareState$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public HandheldButtonClickEvent getModeButton() {
    }

    public RecordAndShutterButtons getRecordAndShutterButtons() {
        return this.recordAndShutterButtons;
    }

    public Stick getStick() {
    }

    public StickHorizontalDirection getStickHorizontalDirection() {
    }

    public StickVerticalDirection getStickVerticalDirection() {
        return this.stickVerticalDirection;
    }

    public HandheldButtonClickEvent getTriggerButton() {
    }

    public ZoomState getZoomState() {
        return this.zoomState;
    }

    @Override
    public int hashCode() {
    }

    public boolean isModeButtonBeingPressed() {
        return this.isModeButtonBeingPressed;
    }

    public boolean isTriggerBeingPressed() {
        return this.isTriggerBeingPressed;
    }

    class dji.common.handheld.HardwareState.1 {
    }

}

