package dji.common.gimbal.XPortState;

public class GimbalControlParametersAutoTuningState {
    public static final class Builder {
        private boolean isAircraftMotorOn;
        private boolean isBaseAttitudeNormal;
        private boolean isGyroDriftNormal;
        private boolean isJointAngleDeviationNormal;
        private boolean isLoadInstalled;
        private boolean isPitchLocked;
        private boolean isProtectingGimbalMotorLockedRotor;
        private boolean isRollLocked;
        private boolean isYawLocked;
        private int process;
        private RotationalInertiaState rotationalInertiaOnPitch;
        private RotationalInertiaState rotationalInertiaOnRoll;
        private RotationalInertiaState rotationalInertiaOnYaw;
        private ControlParametersAutoTuningStatus status;
        private AxialStiffnessState stiffnessOnPitch;
        private AxialStiffnessState stiffnessOnRoll;
        private AxialStiffnessState stiffnessOnYaw;

        public static Builder aGimbalControlParametersAutoTuningState() {
            return new Builder();
        }

        public GimbalControlParametersAutoTuningState build() {
            GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0 = new GimbalControlParametersAutoTuningState(null);
            GimbalControlParametersAutoTuningState.access$102(gimbalControlParametersAutoTuningState0, this.rotationalInertiaOnRoll);
            GimbalControlParametersAutoTuningState.access$202(gimbalControlParametersAutoTuningState0, this.isRollLocked);
            gimbalControlParametersAutoTuningState0.isBaseAttitudeNormal = this.isBaseAttitudeNormal;
            GimbalControlParametersAutoTuningState.access$402(gimbalControlParametersAutoTuningState0, this.isGyroDriftNormal);
            gimbalControlParametersAutoTuningState0.isPitchLocked = this.isPitchLocked;
            GimbalControlParametersAutoTuningState.access$602(gimbalControlParametersAutoTuningState0, this.process);
            GimbalControlParametersAutoTuningState.access$702(gimbalControlParametersAutoTuningState0, this.isAircraftMotorOn);
            GimbalControlParametersAutoTuningState.access$802(gimbalControlParametersAutoTuningState0, this.rotationalInertiaOnPitch);
            GimbalControlParametersAutoTuningState.access$902(gimbalControlParametersAutoTuningState0, this.rotationalInertiaOnYaw);
            GimbalControlParametersAutoTuningState.access$1002(gimbalControlParametersAutoTuningState0, this.stiffnessOnPitch);
            GimbalControlParametersAutoTuningState.access$1102(gimbalControlParametersAutoTuningState0, this.isProtectingGimbalMotorLockedRotor);
            GimbalControlParametersAutoTuningState.access$1202(gimbalControlParametersAutoTuningState0, this.status);
            GimbalControlParametersAutoTuningState.access$1302(gimbalControlParametersAutoTuningState0, this.isJointAngleDeviationNormal);
            GimbalControlParametersAutoTuningState.access$1402(gimbalControlParametersAutoTuningState0, this.stiffnessOnRoll);
            gimbalControlParametersAutoTuningState0.isYawLocked = this.isYawLocked;
            GimbalControlParametersAutoTuningState.access$1602(gimbalControlParametersAutoTuningState0, this.stiffnessOnYaw);
            gimbalControlParametersAutoTuningState0.isLoadInstalled = this.isLoadInstalled;
            return gimbalControlParametersAutoTuningState0;
        }

        public Builder isAircraftMotorOn(boolean z) {
        }

        public Builder isBaseAttitudeNormal(boolean z) {
        }

        public Builder isGyroDriftNormal(boolean z) {
        }

        public Builder isJointAngleDeviationNormal(boolean z) {
        }

        public Builder isLoadInstalled(boolean z) {
        }

        public Builder isPitchLocked(boolean z) {
            this.isPitchLocked = z;
            return this;
        }

        public Builder isProtectingGimbalMotorLockedRotor(boolean z) {
        }

        public Builder isRollLocked(boolean z) {
        }

        public Builder isYawLocked(boolean z) {
        }

        public Builder process(int v) {
            this.process = v;
            return this;
        }

        public Builder rotationalInertiaOnPitch(RotationalInertiaState rotationalInertiaState0) {
        }

        public Builder rotationalInertiaOnRoll(RotationalInertiaState rotationalInertiaState0) {
        }

        public Builder rotationalInertiaOnYaw(RotationalInertiaState rotationalInertiaState0) {
            this.rotationalInertiaOnYaw = rotationalInertiaState0;
            return this;
        }

        public Builder status(ControlParametersAutoTuningStatus controlParametersAutoTuningStatus0) {
        }

        public Builder stiffnessOnPitch(AxialStiffnessState axialStiffnessState0) {
        }

        public Builder stiffnessOnRoll(AxialStiffnessState axialStiffnessState0) {
            this.stiffnessOnRoll = axialStiffnessState0;
            return this;
        }

        public Builder stiffnessOnYaw(AxialStiffnessState axialStiffnessState0) {
        }
    }

    public interface Callback {
        void onUpdate(GimbalControlParametersAutoTuningState arg1);
    }

    private boolean isAircraftMotorOn;
    private boolean isBaseAttitudeNormal;
    private boolean isGyroDriftNormal;
    private boolean isJointAngleDeviationNormal;
    private boolean isLoadInstalled;
    private boolean isPitchLocked;
    private boolean isProtectingGimbalMotorLockedRotor;
    private boolean isRollLocked;
    private boolean isYawLocked;
    private int process;
    private RotationalInertiaState rotationalInertiaOnPitch;
    private RotationalInertiaState rotationalInertiaOnRoll;
    private RotationalInertiaState rotationalInertiaOnYaw;
    private ControlParametersAutoTuningStatus status;
    private AxialStiffnessState stiffnessOnPitch;
    private AxialStiffnessState stiffnessOnRoll;
    private AxialStiffnessState stiffnessOnYaw;

    private GimbalControlParametersAutoTuningState() {
        this.isLoadInstalled = true;
        this.isBaseAttitudeNormal = true;
        this.isGyroDriftNormal = false;
        this.isJointAngleDeviationNormal = false;
        this.isRollLocked = false;
        this.isPitchLocked = false;
        this.isYawLocked = false;
        this.isProtectingGimbalMotorLockedRotor = false;
        this.isAircraftMotorOn = false;
    }

    GimbalControlParametersAutoTuningState(dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState.1 gimbalControlParametersAutoTuningState$10) {
    }

    static AxialStiffnessState access$1002(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, AxialStiffnessState axialStiffnessState0) {
    }

    static RotationalInertiaState access$102(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, RotationalInertiaState rotationalInertiaState0) {
    }

    static boolean access$1102(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, boolean z) {
    }

    static ControlParametersAutoTuningStatus access$1202(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, ControlParametersAutoTuningStatus controlParametersAutoTuningStatus0) {
    }

    static boolean access$1302(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, boolean z) {
    }

    static AxialStiffnessState access$1402(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, AxialStiffnessState axialStiffnessState0) {
    }

    static AxialStiffnessState access$1602(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, AxialStiffnessState axialStiffnessState0) {
    }

    static boolean access$202(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, boolean z) {
    }

    static boolean access$402(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, boolean z) {
    }

    static int access$602(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, int v) {
    }

    static boolean access$702(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, boolean z) {
    }

    static RotationalInertiaState access$802(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, RotationalInertiaState rotationalInertiaState0) {
    }

    static RotationalInertiaState access$902(GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0, RotationalInertiaState rotationalInertiaState0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getProcess() {
    }

    public RotationalInertiaState getRotationalInertiaOnPitch() {
    }

    public RotationalInertiaState getRotationalInertiaOnRoll() {
    }

    public RotationalInertiaState getRotationalInertiaOnYaw() {
    }

    public ControlParametersAutoTuningStatus getStatus() {
    }

    public AxialStiffnessState getStiffnessOnPitch() {
    }

    public AxialStiffnessState getStiffnessOnRoll() {
        return this.stiffnessOnRoll;
    }

    public AxialStiffnessState getStiffnessOnYaw() {
        return this.stiffnessOnYaw;
    }

    @Override
    public int hashCode() {
    }

    public boolean isAircraftMotorOn() {
    }

    public boolean isBaseAttitudeNormal() {
    }

    public boolean isGyroDriftNormal() {
    }

    public boolean isJointAngleDeviationNormal() {
        return this.isJointAngleDeviationNormal;
    }

    public boolean isLoadInstalled() {
    }

    public boolean isPitchLocked() {
    }

    public boolean isProtectingGimbalMotorLockedRotor() {
    }

    public boolean isRollLocked() {
    }

    public boolean isYawLocked() {
    }

    class dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState.1 {
    }

}

