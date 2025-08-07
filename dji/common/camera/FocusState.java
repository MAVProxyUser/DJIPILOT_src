package dji.common.camera;

public class FocusState {
    public static final class Builder {
        private SensorCleaningState cleaningState;
        private FocusMode focusMode;
        private FocusStatus focusStatus;
        private boolean isAFSwitchOn;
        private boolean isFocusAssistantEnabledForAF;
        private boolean isFocusAssistantEnabledForMF;
        private boolean isFocusAssistantWorking;
        private boolean isLensMounted;
        private int targetFocalLength;

        static boolean access$000(Builder focusState$Builder0) {
        }

        static boolean access$100(Builder focusState$Builder0) {
        }

        static FocusStatus access$200(Builder focusState$Builder0) {
        }

        static FocusMode access$300(Builder focusState$Builder0) {
        }

        static boolean access$400(Builder focusState$Builder0) {
            return focusState$Builder0.isFocusAssistantWorking;
        }

        static boolean access$500(Builder focusState$Builder0) {
        }

        static boolean access$600(Builder focusState$Builder0) {
        }

        static SensorCleaningState access$700(Builder focusState$Builder0) {
            return focusState$Builder0.cleaningState;
        }

        static int access$800(Builder focusState$Builder0) {
            return focusState$Builder0.targetFocalLength;
        }

        public FocusState build() {
        }

        public Builder focusMode(FocusMode settingsDefinitions$FocusMode0) {
        }

        public Builder focusStatus(FocusStatus settingsDefinitions$FocusStatus0) {
            this.focusStatus = settingsDefinitions$FocusStatus0;
            return this;
        }

        public Builder isAFSwitchOn(boolean z) {
        }

        public Builder isFocusAssistantEnabledForAF(boolean z) {
        }

        public Builder isFocusAssistantEnabledForMF(boolean z) {
        }

        public Builder isFocusAssistantWorking(boolean z) {
        }

        public Builder isLensMounted(boolean z) {
        }

        public Builder sensorCleaningState(SensorCleaningState settingsDefinitions$SensorCleaningState0) {
        }

        public Builder targetFocalLength(int v) {
            this.targetFocalLength = v;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(FocusState arg1);
    }

    private FocusMode focusMode;
    private FocusStatus focusStatus;
    private boolean isAFSwitchOn;
    private boolean isFocusAssistantEnabledForAF;
    private boolean isFocusAssistantEnabledForMF;
    private boolean isFocusAssistantWorking;
    private boolean isLensMounted;
    private SensorCleaningState sensorCleaningState;
    private int targetFocalLength;

    private FocusState(Builder focusState$Builder0) {
    }

    FocusState(Builder focusState$Builder0, dji.common.camera.FocusState.1 focusState$10) {
        this(focusState$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public FocusMode getFocusMode() {
    }

    public FocusStatus getFocusStatus() {
    }

    public SensorCleaningState getSensorCleaningState() {
    }

    public int getTargetFocalLength() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAFSwitchOn() {
    }

    public boolean isFocusAssistantEnabledForAF() {
        return this.isFocusAssistantEnabledForAF;
    }

    public boolean isFocusAssistantEnabledForMF() {
    }

    public boolean isFocusAssistantWorking() {
    }

    public boolean isLensMounted() {
    }

    class dji.common.camera.FocusState.1 {
    }

}

