package dji.common.flysafe.notification;

import android.content.Context;
import java.util.List;

public class FlySafeSeriousWarningInformation {
    public static final class Builder {
        private int countDown;
        private String description;
        private List flyZoneInformations;
        private int limitHeight;
        private FlySafeSeriousWarningEvent type;

        public static Builder aFlyZoneSeriousWarningInformation() {
        }

        public FlySafeSeriousWarningInformation build(Context context0) {
        }

        public Builder countDown(int v) {
            this.countDown = v;
            return this;
        }

        public Builder description(String s) {
        }

        public Builder flyZoneInformations(List list0) {
        }

        private void initDescription(Context context0) {
        }

        public Builder limitHeight(int v) {
        }

        public Builder type(FlySafeSeriousWarningEvent flySafeSeriousWarningEvent0) {
        }
    }

    private int countdown;
    private String description;
    private FlySafeSeriousWarningEvent event;
    private List flyZoneInformation;
    private int heightLimit;

    static int access$002(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0, int v) {
    }

    static int access$102(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0, int v) {
        flySafeSeriousWarningInformation0.heightLimit = v;
        return v;
    }

    static FlySafeSeriousWarningEvent access$202(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0, FlySafeSeriousWarningEvent flySafeSeriousWarningEvent0) {
        flySafeSeriousWarningInformation0.event = flySafeSeriousWarningEvent0;
        return flySafeSeriousWarningEvent0;
    }

    static List access$302(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0, List list0) {
    }

    static String access$402(FlySafeSeriousWarningInformation flySafeSeriousWarningInformation0, String s) {
    }

    public int getCountdown() {
    }

    public String getDescription() {
    }

    public FlySafeSeriousWarningEvent getEvent() {
    }

    public List getFlyZoneInformation() {
    }

    public int getHeightLimit() {
        return this.heightLimit;
    }

    class dji.common.flysafe.notification.FlySafeSeriousWarningInformation.1 {
        static final int[] $SwitchMap$dji$common$flysafe$notification$FlySafeSeriousWarningEvent;

        static {
        }
    }

}

