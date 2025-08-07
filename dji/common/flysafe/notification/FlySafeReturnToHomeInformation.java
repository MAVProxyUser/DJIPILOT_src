package dji.common.flysafe.notification;

import android.content.Context;

public class FlySafeReturnToHomeInformation {
    public static final class Builder {
        private String description;
        private FlySafeReturnToHomeEvent type;

        public static Builder aFlyZoneRTHInformation() {
        }

        public FlySafeReturnToHomeInformation build(Context context0) {
            FlySafeReturnToHomeInformation flySafeReturnToHomeInformation0 = new FlySafeReturnToHomeInformation(null);
            FlySafeReturnToHomeInformation.access$102(flySafeReturnToHomeInformation0, this.type);
            this.initDescription(context0);
            FlySafeReturnToHomeInformation.access$202(flySafeReturnToHomeInformation0, this.description);
            return flySafeReturnToHomeInformation0;
        }

        private void initDescription(Context context0) {
        }

        public Builder type(FlySafeReturnToHomeEvent flySafeReturnToHomeEvent0) {
        }
    }

    private String description;
    private FlySafeReturnToHomeEvent event;

    private FlySafeReturnToHomeInformation() {
        this.event = FlySafeReturnToHomeEvent.UNKNOWN;
        this.description = "";
    }

    FlySafeReturnToHomeInformation(dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1 flySafeReturnToHomeInformation$10) {
    }

    static FlySafeReturnToHomeEvent access$102(FlySafeReturnToHomeInformation flySafeReturnToHomeInformation0, FlySafeReturnToHomeEvent flySafeReturnToHomeEvent0) {
    }

    static String access$202(FlySafeReturnToHomeInformation flySafeReturnToHomeInformation0, String s) {
    }

    public String getDescription() {
    }

    public FlySafeReturnToHomeEvent getEvent() {
    }

    class dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1 {
        static final int[] $SwitchMap$dji$common$flysafe$notification$FlySafeReturnToHomeEvent;

        static {
            dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeReturnToHomeEvent = new int[FlySafeReturnToHomeEvent.values().length];
            try {
                dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeReturnToHomeEvent[FlySafeReturnToHomeEvent.NEAR_NO_FLY_ZONE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeReturnToHomeEvent[FlySafeReturnToHomeEvent.CROSS_NO_FLY_ZONE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeReturnToHomeInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeReturnToHomeEvent[FlySafeReturnToHomeEvent.UNKNOWN.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

