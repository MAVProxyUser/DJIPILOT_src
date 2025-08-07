package dji.common.flightcontroller;

public class LEDsSettings {
    public static final class Builder {
        private boolean beaconsOn;
        private boolean frontLEDsOn;
        private boolean rearLEDsOn;
        private boolean statusIndicatorOn;

        static boolean access$000(Builder lEDsSettings$Builder0) {
        }

        static boolean access$100(Builder lEDsSettings$Builder0) {
        }

        static boolean access$200(Builder lEDsSettings$Builder0) {
        }

        static boolean access$300(Builder lEDsSettings$Builder0) {
            return lEDsSettings$Builder0.beaconsOn;
        }

        public Builder beaconsOn(boolean z) {
        }

        public LEDsSettings build() {
        }

        public Builder frontLEDsOn(boolean z) {
        }

        public Builder rearLEDsOn(boolean z) {
        }

        public Builder statusIndicatorOn(boolean z) {
        }
    }

    private final boolean beaconsOn;
    private final boolean frontLEDsOn;
    private final boolean rearLEDsOn;
    private final boolean statusIndicatorOn;

    private LEDsSettings(Builder lEDsSettings$Builder0) {
    }

    LEDsSettings(Builder lEDsSettings$Builder0, dji.common.flightcontroller.LEDsSettings.1 lEDsSettings$10) {
    }

    public boolean areBeaconsOn() {
        return this.beaconsOn;
    }

    public boolean areFrontLEDsOn() {
    }

    public boolean areRearLEDsOn() {
        return this.rearLEDsOn;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.frontLEDsOn != ((LEDsSettings)object0).frontLEDsOn) {
                return false;
            }
            if(this.rearLEDsOn != ((LEDsSettings)object0).rearLEDsOn) {
                return false;
            }
            return this.beaconsOn != ((LEDsSettings)object0).beaconsOn ? false : this.isStatusIndicatorOn() == ((LEDsSettings)object0).isStatusIndicatorOn();
        }
        return false;
    }

    public static LEDsSettings generateLEDsEnabledSettings(int v) {
    }

    public Byte getByte() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isStatusIndicatorOn() {
        return this.statusIndicatorOn;
    }

    class dji.common.flightcontroller.LEDsSettings.1 {
    }

}

