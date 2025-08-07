package dji.common.gimbal.XPortState;

public class GimbalBalanceDetectionState {
    public static final class Builder {
        private DirectionState directionAdjustmentStateOnPitch;
        private DirectionState directionAdjustmentStateOnRoll;
        private DirectionState directionAdjustmentStateOnYaw;
        private boolean isAircraftMotorOn;
        private boolean isAircraftStabilitySatisfied;
        private boolean isGimbalMotorOverloaded;
        private int process;
        private DetectionResultOnAxis resultOnPitch;
        private DetectionResultOnAxis resultOnRoll;
        private DetectionResultOnAxis resultOnYaw;
        private BalanceDetectionProgressStatus status;

        public static Builder aGimbalBalanceDetectionState() {
        }

        public GimbalBalanceDetectionState build() {
        }

        public Builder directionAdjustmentStateOnPitch(DirectionState directionState0) {
        }

        public Builder directionAdjustmentStateOnRoll(DirectionState directionState0) {
        }

        public Builder directionAdjustmentStateOnYaw(DirectionState directionState0) {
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
        }

        public Builder resultOnPitch(DetectionResultOnAxis detectionResultOnAxis0) {
            this.resultOnPitch = detectionResultOnAxis0;
            return this;
        }

        public Builder resultOnRoll(DetectionResultOnAxis detectionResultOnAxis0) {
        }

        public Builder resultOnYaw(DetectionResultOnAxis detectionResultOnAxis0) {
        }

        public Builder status(BalanceDetectionProgressStatus balanceDetectionProgressStatus0) {
        }
    }

    public interface Callback {
        void onUpdate(GimbalBalanceDetectionState arg1);
    }

    private DirectionState directionAdjustmentStateOnPitch;
    private DirectionState directionAdjustmentStateOnRoll;
    private DirectionState directionAdjustmentStateOnYaw;
    private boolean isAircraftMotorOn;
    private boolean isAircraftStabilitySatisfied;
    private boolean isGimbalMotorOverloaded;
    private int process;
    private DetectionResultOnAxis resultOnPitch;
    private DetectionResultOnAxis resultOnRoll;
    private DetectionResultOnAxis resultOnYaw;
    private BalanceDetectionProgressStatus status;

    public GimbalBalanceDetectionState() {
        this.isAircraftStabilitySatisfied = false;
        this.isAircraftMotorOn = false;
        this.isGimbalMotorOverloaded = false;
    }

    static BalanceDetectionProgressStatus access$002(GimbalBalanceDetectionState gimbalBalanceDetectionState0, BalanceDetectionProgressStatus balanceDetectionProgressStatus0) {
    }

    static int access$1002(GimbalBalanceDetectionState gimbalBalanceDetectionState0, int v) {
        gimbalBalanceDetectionState0.process = v;
        return v;
    }

    static DirectionState access$102(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DirectionState directionState0) {
    }

    static DirectionState access$202(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DirectionState directionState0) {
        gimbalBalanceDetectionState0.directionAdjustmentStateOnYaw = directionState0;
        return directionState0;
    }

    static boolean access$302(GimbalBalanceDetectionState gimbalBalanceDetectionState0, boolean z) {
    }

    static boolean access$402(GimbalBalanceDetectionState gimbalBalanceDetectionState0, boolean z) {
    }

    static boolean access$502(GimbalBalanceDetectionState gimbalBalanceDetectionState0, boolean z) {
        gimbalBalanceDetectionState0.isGimbalMotorOverloaded = z;
        return z;
    }

    static DetectionResultOnAxis access$602(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DetectionResultOnAxis detectionResultOnAxis0) {
    }

    static DetectionResultOnAxis access$702(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DetectionResultOnAxis detectionResultOnAxis0) {
        gimbalBalanceDetectionState0.resultOnYaw = detectionResultOnAxis0;
        return detectionResultOnAxis0;
    }

    static DetectionResultOnAxis access$802(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DetectionResultOnAxis detectionResultOnAxis0) {
    }

    static DirectionState access$902(GimbalBalanceDetectionState gimbalBalanceDetectionState0, DirectionState directionState0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public DirectionState getDirectionAdjustmentStateOnPitch() {
    }

    public DirectionState getDirectionAdjustmentStateOnRoll() {
        return this.directionAdjustmentStateOnRoll;
    }

    public DirectionState getDirectionAdjustmentStateOnYaw() {
        return this.directionAdjustmentStateOnYaw;
    }

    public int getProcess() {
        return this.process;
    }

    public DetectionResultOnAxis getResultOnPitch() {
    }

    public DetectionResultOnAxis getResultOnRoll() {
        return this.resultOnRoll;
    }

    public DetectionResultOnAxis getResultOnYaw() {
    }

    public BalanceDetectionProgressStatus getStatus() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.status == null ? 0 : this.status.hashCode();
        int v2 = this.resultOnPitch == null ? 0 : this.resultOnPitch.hashCode();
        int v3 = this.resultOnRoll == null ? 0 : this.resultOnRoll.hashCode();
        int v4 = this.resultOnYaw == null ? 0 : this.resultOnYaw.hashCode();
        int v5 = this.directionAdjustmentStateOnPitch == null ? 0 : this.directionAdjustmentStateOnPitch.hashCode();
        int v6 = this.directionAdjustmentStateOnRoll == null ? 0 : this.directionAdjustmentStateOnRoll.hashCode();
        DirectionState directionState0 = this.directionAdjustmentStateOnYaw;
        if(directionState0 != null) {
            v = directionState0.hashCode();
        }
        return (((((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v) * 0x1F + this.process) * 0x1F + this.isAircraftStabilitySatisfied) * 0x1F + this.isAircraftMotorOn) * 0x1F + this.isGimbalMotorOverloaded;
    }

    public boolean isAircraftMotorOn() {
    }

    public boolean isAircraftStabilitySatisfied() {
    }

    public boolean isGimbalMotorOverloaded() {
    }
}

