package dji.common.flysafe.notification;

public class FlySafeNotification {
    public static final class Builder {
        private FlySafeTipInformation noticeInformation;
        private FlySafeReturnToHomeInformation rthInformation;
        private FlySafeSeriousWarningInformation seriousWarningInformation;
        private FlySafeNotificationType type;
        private FlySafeWarningInformation warningInformation;

        public static Builder aFlySafeNotification() {
        }

        public FlySafeNotification build() {
        }

        public Builder noticeInformation(FlySafeTipInformation flySafeTipInformation0) {
            this.noticeInformation = flySafeTipInformation0;
            return this;
        }

        public Builder rthInformation(FlySafeReturnToHomeInformation flySafeReturnToHomeInformation0) {
        }

        public Builder seriousWarningInformation(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0) {
        }

        public Builder type(FlySafeNotificationType flySafeNotificationType0) {
        }

        public Builder warningInformation(FlySafeWarningInformation flySafeWarningInformation0) {
        }
    }

    public interface Callback {
        void onUpdate(FlySafeNotification arg1);
    }

    private FlySafeTipInformation noticeInformation;
    private FlySafeReturnToHomeInformation returnToHomeInformation;
    private FlySafeSeriousWarningInformation seriousWarningInformation;
    private FlySafeNotificationType type;
    private FlySafeWarningInformation warningInformation;

    private FlySafeNotification() {
    }

    FlySafeNotification(dji.common.flysafe.notification.FlySafeNotification.1 flySafeNotification$10) {
    }

    static FlySafeSeriousWarningInformation access$102(FlySafeNotification flySafeNotification0, FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0) {
    }

    static FlySafeNotificationType access$202(FlySafeNotification flySafeNotification0, FlySafeNotificationType flySafeNotificationType0) {
    }

    static FlySafeTipInformation access$302(FlySafeNotification flySafeNotification0, FlySafeTipInformation flySafeTipInformation0) {
    }

    static FlySafeReturnToHomeInformation access$402(FlySafeNotification flySafeNotification0, FlySafeReturnToHomeInformation flySafeReturnToHomeInformation0) {
        flySafeNotification0.returnToHomeInformation = flySafeReturnToHomeInformation0;
        return flySafeReturnToHomeInformation0;
    }

    static FlySafeWarningInformation access$502(FlySafeNotification flySafeNotification0, FlySafeWarningInformation flySafeWarningInformation0) {
    }

    public FlySafeTipInformation getNoticeInformation() {
    }

    public FlySafeReturnToHomeInformation getReturnToHomeInformation() {
    }

    public FlySafeSeriousWarningInformation getSeriousWarningInformation() {
        return this.seriousWarningInformation;
    }

    public FlySafeNotificationType getType() {
    }

    public FlySafeWarningInformation getWarningInformation() {
    }

    class dji.common.flysafe.notification.FlySafeNotification.1 {
    }

}

