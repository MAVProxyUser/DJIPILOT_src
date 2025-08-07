package dji.common.gimbal.XPortState;

public class GimbalCoaxialityDetectionState {
    public static final class Builder {
        private boolean isAircraftMotorOn;
        private boolean isAircraftStabilitySatisfied;
        private boolean isGimbalMotorOverloaded;
        private int process;
        private DetectionResultOnAxis resultOnPitch;
        private CoaxialityDetectionProgressStatus status;

        private Builder() {
            this.isAircraftStabilitySatisfied = false;
            this.isAircraftMotorOn = false;
            this.isGimbalMotorOverloaded = false;
        }

        public static Builder aGimbalCoaxialityDetectionState() {
        }

        public GimbalCoaxialityDetectionState build() {
        }

        public Builder isAircraftMotorOn(boolean z) {
        }

        public Builder isAircraftStabilitySatisfied(boolean z) {
            this.isAircraftStabilitySatisfied = z;
            return this;
        }

        public Builder isGimbalMotorOverloaded(boolean z) {
        }

        public Builder process(int v) {
            this.process = v;
            return this;
        }

        public Builder resultOnPitch(DetectionResultOnAxis detectionResultOnAxis0) {
        }

        public Builder status(CoaxialityDetectionProgressStatus coaxialityDetectionProgressStatus0) {
        }
    }

    public interface Callback {
        void onUpdate(GimbalCoaxialityDetectionState arg1);
    }

    private boolean isAircraftMotorOn;
    private boolean isAircraftStabilitySatisfied;
    private boolean isGimbalMotorOverloaded;
    private int process;
    private DetectionResultOnAxis resultOnPitch;
    private CoaxialityDetectionProgressStatus status;

    static boolean access$002(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, boolean z) {
    }

    static CoaxialityDetectionProgressStatus access$102(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, CoaxialityDetectionProgressStatus coaxialityDetectionProgressStatus0) {
    }

    static boolean access$202(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, boolean z) {
        gimbalCoaxialityDetectionState0.isAircraftMotorOn = z;
        return z;
    }

    static int access$302(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, int v) {
    }

    static boolean access$402(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, boolean z) {
    }

    static DetectionResultOnAxis access$502(GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0, DetectionResultOnAxis detectionResultOnAxis0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getProcess() {
    }

    public DetectionResultOnAxis getResultOnPitch() {
    }

    public CoaxialityDetectionProgressStatus getStatus() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAircraftMotorOn() {
    }

    public boolean isAircraftStabilitySatisfied() {
    }

    public boolean isGimbalMotorOverloaded() {
    }
}

