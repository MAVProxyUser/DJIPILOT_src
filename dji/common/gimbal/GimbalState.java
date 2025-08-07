package dji.common.gimbal;

public class GimbalState {
    public static final class Builder {
        private Attitude attitudeInDegrees;
        private BalanceState balanceState;
        private int calibrationProgress;
        private GimbalMode gimbalMode;
        private boolean isAttitudeReset;
        private boolean isBalanceTesting;
        private boolean isCalibrating;
        private boolean isCalibrationSuccessful;
        private boolean isMobileDeviceMounted;
        private boolean isMotorOverloaded;
        private boolean isMountedUpwards;
        private boolean isPitchAtStop;
        private boolean isRollAtStop;
        private boolean isYawAtStop;
        private float pitchFineTuneInDegrees;
        private BalanceTestResult pitchTestResult;
        private float rollFineTuneInDegrees;
        private BalanceTestResult rollTestResult;
        private float yawFineTuneInDegrees;
        private float yawRelativeAicraftHeading;

        static Attitude access$000(Builder gimbalState$Builder0) {
        }

        static float access$100(Builder gimbalState$Builder0) {
        }

        static int access$1000(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.calibrationProgress;
        }

        static boolean access$1100(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.isYawAtStop;
        }

        static boolean access$1200(Builder gimbalState$Builder0) {
        }

        static boolean access$1300(Builder gimbalState$Builder0) {
        }

        static BalanceTestResult access$1400(Builder gimbalState$Builder0) {
        }

        static BalanceTestResult access$1500(Builder gimbalState$Builder0) {
        }

        static boolean access$1600(Builder gimbalState$Builder0) {
        }

        static boolean access$1700(Builder gimbalState$Builder0) {
        }

        static BalanceState access$1800(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.balanceState;
        }

        static float access$1900(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.yawRelativeAicraftHeading;
        }

        static float access$200(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.pitchFineTuneInDegrees;
        }

        static float access$300(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.yawFineTuneInDegrees;
        }

        static GimbalMode access$400(Builder gimbalState$Builder0) {
        }

        static boolean access$500(Builder gimbalState$Builder0) {
        }

        static boolean access$600(Builder gimbalState$Builder0) {
        }

        static boolean access$700(Builder gimbalState$Builder0) {
        }

        static boolean access$800(Builder gimbalState$Builder0) {
        }

        static boolean access$900(Builder gimbalState$Builder0) {
            return gimbalState$Builder0.isCalibrationSuccessful;
        }

        public Builder attitudeInDegrees(Attitude attitude0) {
        }

        public Builder balanceState(BalanceState balanceState0) {
        }

        public GimbalState build() {
        }

        public Builder calibrationProgress(int v) {
        }

        public Builder isAttitudeReset(boolean z) {
        }

        public Builder isBalanceTesting(boolean z) {
        }

        public Builder isCalibrating(boolean z) {
        }

        public Builder isCalibrationSuccessful(boolean z) {
        }

        public Builder isMobileDeviceMounted(boolean z) {
            this.isMobileDeviceMounted = z;
            return this;
        }

        public Builder isMotorOverloaded(boolean z) {
        }

        public Builder isMountedUpwards(boolean z) {
        }

        public Builder isPitchAtStop(boolean z) {
        }

        public Builder isRollAtStop(boolean z) {
        }

        public Builder isYawAtStop(boolean z) {
        }

        public Builder mode(GimbalMode gimbalMode0) {
        }

        public Builder pitchFineTuneInDegrees(float f) {
        }

        public Builder pitchTestResult(BalanceTestResult balanceTestResult0) {
        }

        public Builder rollFineTuneInDegrees(float f) {
        }

        public Builder rollTestResult(BalanceTestResult balanceTestResult0) {
            this.rollTestResult = balanceTestResult0;
            return this;
        }

        public Builder yawFineTuneInDegrees(float f) {
        }

        public Builder yawRelativeAicraftHeading(float f) {
        }
    }

    public interface Callback {
        void onUpdate(GimbalState arg1);
    }

    private Attitude attitudeInDegrees;
    private BalanceState balanceState;
    private int calibrationProgress;
    private GimbalMode gimbalMode;
    private boolean isAttitudeReset;
    private boolean isBalanceTesting;
    private boolean isCalibrating;
    private boolean isCalibrationSuccessful;
    private boolean isMobileDeviceMounted;
    private boolean isMotorOverloaded;
    private boolean isMountedUpwards;
    private boolean isPitchAtStop;
    private boolean isRollAtStop;
    private boolean isYawAtStop;
    private float pitchFineTuneInDegrees;
    private BalanceTestResult pitchTestResult;
    private float rollFineTuneInDegrees;
    private BalanceTestResult rollTestResult;
    private float yawFineTuneInDegrees;
    private float yawRelativeToAircraftHeading;

    private GimbalState(Builder gimbalState$Builder0) {
    }

    GimbalState(Builder gimbalState$Builder0, dji.common.gimbal.GimbalState.1 gimbalState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Attitude getAttitudeInDegrees() {
        return this.attitudeInDegrees;
    }

    public BalanceState getBalanceState() {
        return this.balanceState;
    }

    public int getCalibrationProgress() {
    }

    public GimbalMode getMode() {
    }

    public BalanceTestResult getPitchBalanceTestResult() {
        return this.pitchTestResult;
    }

    public float getPitchFineTuneInDegrees() {
    }

    public BalanceTestResult getRollBalanceTestResult() {
        return this.rollTestResult;
    }

    public float getRollFineTuneInDegrees() {
        return this.rollFineTuneInDegrees;
    }

    public float getYawFineTuneInDegrees() {
    }

    public float getYawRelativeToAircraftHeading() {
    }

    @Override
    public int hashCode() {
    }

    @Deprecated
    public boolean isAttitudeReset() {
        return this.isAttitudeReset;
    }

    public boolean isBalanceTesting() {
        return this.isBalanceTesting;
    }

    public boolean isCalibrating() {
    }

    public boolean isCalibrationSuccessful() {
    }

    public boolean isMobileDeviceMounted() {
    }

    public boolean isMotorOverloaded() {
    }

    public boolean isMountedUpwards() {
    }

    public boolean isPitchAtStop() {
    }

    public boolean isRollAtStop() {
    }

    public boolean isYawAtStop() {
    }

    class dji.common.gimbal.GimbalState.1 {
    }

}

