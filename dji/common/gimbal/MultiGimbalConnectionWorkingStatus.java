package dji.common.gimbal;

public class MultiGimbalConnectionWorkingStatus {
    public static final class Builder {
        private boolean isLeftGimbalRunningWithMultiGimbalConnection;
        private boolean isMultiGimbalConnectionWorking;
        private boolean isRightGimbalRunningWithMultiGimbalConnection;
        private boolean isUpperGimbalRunningWithMultiGimbalConnection;

        public static Builder aMultiGimbalConnectionWorkingStatus() {
            return new Builder();
        }

        public MultiGimbalConnectionWorkingStatus build() {
        }

        public Builder isLeftGimbalRunningWithMultiGimbalConnection(boolean z) {
        }

        public Builder isMultiGimbalConnectionWorking(boolean z) {
            this.isMultiGimbalConnectionWorking = z;
            return this;
        }

        public Builder isRightGimbalRunningWithMultiGimbalConnection(boolean z) {
        }

        public Builder isUpperGimbalRunningWithMultiGimbalConnection(boolean z) {
        }
    }

    private boolean isLeftGimbalRunningWithMultiGimbalConnection;
    private boolean isMultiGimbalConnectionWorking;
    private boolean isRightGimbalRunningWithMultiGimbalConnection;
    private boolean isUpperGimbalRunningWithMultiGimbalConnection;

    private MultiGimbalConnectionWorkingStatus() {
    }

    MultiGimbalConnectionWorkingStatus(dji.common.gimbal.MultiGimbalConnectionWorkingStatus.1 multiGimbalConnectionWorkingStatus$10) {
    }

    static boolean access$102(MultiGimbalConnectionWorkingStatus multiGimbalConnectionWorkingStatus0, boolean z) {
    }

    static boolean access$202(MultiGimbalConnectionWorkingStatus multiGimbalConnectionWorkingStatus0, boolean z) {
    }

    static boolean access$302(MultiGimbalConnectionWorkingStatus multiGimbalConnectionWorkingStatus0, boolean z) {
    }

    static boolean access$402(MultiGimbalConnectionWorkingStatus multiGimbalConnectionWorkingStatus0, boolean z) {
        multiGimbalConnectionWorkingStatus0.isUpperGimbalRunningWithMultiGimbalConnection = z;
        return z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isLeftGimbalRunningWithMultiGimbalConnection() {
    }

    public boolean isMultiGimbalConnectionWorking() {
        return this.isMultiGimbalConnectionWorking;
    }

    public boolean isRightGimbalRunningWithMultiGimbalConnection() {
    }

    public boolean isUpperGimbalRunningWithMultiGimbalConnection() {
        return this.isUpperGimbalRunningWithMultiGimbalConnection;
    }

    class dji.common.gimbal.MultiGimbalConnectionWorkingStatus.1 {
    }

}

