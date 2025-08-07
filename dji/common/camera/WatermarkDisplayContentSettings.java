package dji.common.camera;

public class WatermarkDisplayContentSettings {
    public static final class Builder {
        private boolean cameraSnEnabled;
        private boolean cameraTypeEnabled;
        private CameraWatermarkLocation cameraWatermarkLocation;
        private boolean dateTimeEnabled;
        private boolean droneSnEnabled;
        private boolean droneTypeEnabled;
        private boolean gpsAltitudeEnabled;
        private boolean gpsLonLatEnabled;
        private LengthUnit lengthUnit;
        private LonLatFormat lonLatFormat;
        private boolean manufacturerEnabled;
        private boolean timeZoneEnabled;
        private boolean userCustomStringEnabled;

        static boolean access$000(Builder watermarkDisplayContentSettings$Builder0) {
            return watermarkDisplayContentSettings$Builder0.droneTypeEnabled;
        }

        static boolean access$100(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static LengthUnit access$1000(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static LonLatFormat access$1100(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static CameraWatermarkLocation access$1200(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$200(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$300(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$400(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$500(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$600(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$700(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$800(Builder watermarkDisplayContentSettings$Builder0) {
        }

        static boolean access$900(Builder watermarkDisplayContentSettings$Builder0) {
        }

        public WatermarkDisplayContentSettings build() {
        }

        public Builder cameraWatermarkLocation(CameraWatermarkLocation cameraWatermarkLocation0) {
        }

        public Builder isCameraSnEnabled(boolean z) {
        }

        public Builder isCameraTypeEnabled(boolean z) {
        }

        public Builder isDateTimeEnabled(boolean z) {
        }

        public Builder isDroneSnEnabled(boolean z) {
            this.droneSnEnabled = z;
            return this;
        }

        public Builder isDroneTypeEnabled(boolean z) {
        }

        public Builder isGPSAltitudeEnabled(boolean z) {
            this.gpsAltitudeEnabled = z;
            return this;
        }

        public Builder isGPSLonLatEnabled(boolean z) {
        }

        public Builder isManufacturerEnabled(boolean z) {
        }

        public Builder isTimeZoneEnabled(boolean z) {
        }

        public Builder isUserCustomStringEnabled(boolean z) {
        }

        public Builder lengthUnit(LengthUnit lengthUnit0) {
        }

        public Builder lonLatFormat(LonLatFormat lonLatFormat0) {
        }
    }

    private final boolean cameraSnEnabled;
    private final boolean cameraTypeEnabled;
    private final CameraWatermarkLocation cameraWatermarkLocation;
    private final boolean dateTimeEnabled;
    private final boolean droneSnEnabled;
    private final boolean droneTypeEnabled;
    private final boolean gpsAltitudeEnabled;
    private final boolean gpsLonLatEnabled;
    private final LengthUnit lengthUnit;
    private final LonLatFormat lonLatFormat;
    private final boolean manufacturerEnabled;
    private final boolean timeZoneEnabled;
    private final boolean userCustomStringEnabled;

    public WatermarkDisplayContentSettings(Builder watermarkDisplayContentSettings$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public CameraWatermarkLocation getCameraWatermarkLocation() {
    }

    public LengthUnit getLengthUnit() {
    }

    public LonLatFormat getLonLatFormat() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isCameraSnEnabled() {
    }

    public boolean isCameraTypeEnabled() {
    }

    public boolean isDateTimeEnabled() {
    }

    public boolean isDroneSnEnabled() {
    }

    public boolean isDroneTypeEnabled() {
    }

    public boolean isGpsAltitudeEnabled() {
        return this.gpsAltitudeEnabled;
    }

    public boolean isGpsLonLatEnabled() {
    }

    public boolean isManufacturerEnabled() {
    }

    public boolean isTimeZoneEnabled() {
    }

    public boolean isUserCustomStringEnabled() {
    }
}

