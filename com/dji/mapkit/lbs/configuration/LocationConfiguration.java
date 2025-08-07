package com.dji.mapkit.lbs.configuration;

public class LocationConfiguration {
    public static class Builder {
        private boolean gWU;
        private GooglePlayServicesConfiguration gXD;
        private LostServicesConfiguration gXE;
        private DefaultProviderConfiguration gXF;
        private AMapServiceConfiguration gXG;
        private MapboxServiceConfiguration gXH;

        static MapboxServiceConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
        }

        static AMapServiceConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
        }

        static DefaultProviderConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
            return locationConfiguration$Builder0.gXF;
        }

        static LostServicesConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
        }

        static GooglePlayServicesConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationConfiguration$Builder0) {
            return locationConfiguration$Builder0.gWU;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AMapServiceConfiguration aMapServiceConfiguration0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultProviderConfiguration defaultProviderConfiguration0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GooglePlayServicesConfiguration googlePlayServicesConfiguration0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostServicesConfiguration lostServicesConfiguration0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxServiceConfiguration mapboxServiceConfiguration0) {
        }

        public LocationConfiguration bTK() {
        }

        public Builder mj(boolean z) {
        }
    }

    private final boolean gWU;
    private final GooglePlayServicesConfiguration gXD;
    private final LostServicesConfiguration gXE;
    private final DefaultProviderConfiguration gXF;
    private final AMapServiceConfiguration gXG;
    private final MapboxServiceConfiguration gXH;

    private LocationConfiguration(Builder locationConfiguration$Builder0) {
    }

    LocationConfiguration(Builder locationConfiguration$Builder0, com.dji.mapkit.lbs.configuration.LocationConfiguration.1 locationConfiguration$10) {
    }

    public boolean bTE() {
    }

    public GooglePlayServicesConfiguration bTF() {
    }

    public LostServicesConfiguration bTG() {
    }

    public DefaultProviderConfiguration bTH() {
        return this.gXF;
    }

    public AMapServiceConfiguration bTI() {
    }

    public MapboxServiceConfiguration bTJ() {
        return this.gXH;
    }

    class com.dji.mapkit.lbs.configuration.LocationConfiguration.1 {
    }

}

