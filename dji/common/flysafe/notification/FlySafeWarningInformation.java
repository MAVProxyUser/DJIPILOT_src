package dji.common.flysafe.notification;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class FlySafeWarningInformation {
    public static final class Builder {
        private String description;
        public List flyZoneInformations;
        public int limitHeight;
        public FlySafeWarningEvent type;

        private Builder() {
            this.type = FlySafeWarningEvent.UNKNOWN;
            this.flyZoneInformations = new ArrayList();
            this.description = "";
        }

        public static Builder aFlyZoneWarningInformation() {
        }

        public FlySafeWarningInformation build(Context context0) {
        }

        public Builder flyZoneInformations(List list0) {
        }

        private void initDescription(Context context0) {
        }

        public Builder limitHeight(int v) {
        }

        public Builder type(FlySafeWarningEvent flySafeWarningEvent0) {
        }
    }

    private String description;
    private FlySafeWarningEvent event;
    private List flyZoneInformation;
    private int heightLimit;

    static FlySafeWarningEvent access$002(FlySafeWarningInformation flySafeWarningInformation0, FlySafeWarningEvent flySafeWarningEvent0) {
    }

    static List access$102(FlySafeWarningInformation flySafeWarningInformation0, List list0) {
    }

    static int access$202(FlySafeWarningInformation flySafeWarningInformation0, int v) {
    }

    static String access$302(FlySafeWarningInformation flySafeWarningInformation0, String s) {
    }

    public String getDescription() {
    }

    public FlySafeWarningEvent getEvent() {
        return this.event;
    }

    public List getFlyZoneInformation() {
        return this.flyZoneInformation;
    }

    public int getHeightLimit() {
    }

    class dji.common.flysafe.notification.FlySafeWarningInformation.1 {
        static final int[] $SwitchMap$dji$common$flysafe$notification$FlySafeWarningEvent;

        static {
        }
    }

}

