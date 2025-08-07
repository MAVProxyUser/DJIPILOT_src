package dji.common.flysafe.notification;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class FlySafeTipInformation {
    public static final class Builder {
        private String description;
        private List flyZoneInformations;
        private int limitHeight;
        private FlySafeTipEvent type;

        private Builder() {
            this.type = FlySafeTipEvent.UNKNOWN;
            this.flyZoneInformations = new ArrayList();
            this.description = "";
        }

        public static Builder aFlyZoneNoticeInformation() {
        }

        public FlySafeTipInformation build(Context context0) {
            FlySafeTipInformation flySafeTipInformation0 = new FlySafeTipInformation(null);
            FlySafeTipInformation.access$102(flySafeTipInformation0, this.type);
            FlySafeTipInformation.access$202(flySafeTipInformation0, this.limitHeight);
            FlySafeTipInformation.access$302(flySafeTipInformation0, this.flyZoneInformations);
            this.initDescription(context0);
            flySafeTipInformation0.description = this.description;
            return flySafeTipInformation0;
        }

        public Builder flyZoneInformations(List list0) {
        }

        private void initDescription(Context context0) {
        }

        public Builder limitHeight(int v) {
        }

        public Builder type(FlySafeTipEvent flySafeTipEvent0) {
        }
    }

    private String description;
    private FlySafeTipEvent event;
    private List flyZoneInformation;
    private int heightLimit;

    private FlySafeTipInformation() {
    }

    FlySafeTipInformation(dji.common.flysafe.notification.FlySafeTipInformation.1 flySafeTipInformation$10) {
    }

    static FlySafeTipEvent access$102(FlySafeTipInformation flySafeTipInformation0, FlySafeTipEvent flySafeTipEvent0) {
    }

    static int access$202(FlySafeTipInformation flySafeTipInformation0, int v) {
    }

    static List access$302(FlySafeTipInformation flySafeTipInformation0, List list0) {
    }

    public String getDescription() {
    }

    public FlySafeTipEvent getEvent() {
    }

    public List getFlyZoneInformation() {
        return this.flyZoneInformation;
    }

    public int getHeightLimit() {
    }

    class dji.common.flysafe.notification.FlySafeTipInformation.1 {
        static final int[] $SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent;

        static {
            dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent = new int[FlySafeTipEvent.values().length];
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.TAKE_OFF_IN_HEIGHT_LIMIT_ZONE_WITHOUT_GPS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.TAKE_OFF_IN_HEIGHT_LIMIT_ZONE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.TAKE_OFF_IN_WARNING_AREA.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.TOUCH_NO_FLY_ZONE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.TOUCH_AUTHORIZATION_ZONE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.REACH_MAXIMUM_FLIGHT_HEIGHT.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.RTH_AFFECTED_AT_BOUNDARY_OF_GEO_ZONE.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.AT_BOUNDARY_OF_CUSTOM_UNLOCK_ZONE.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.flysafe.notification.FlySafeTipInformation.1.$SwitchMap$dji$common$flysafe$notification$FlySafeTipEvent[FlySafeTipEvent.UNKNOWN.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

