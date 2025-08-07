package com.dji.mapkit.lbs.configuration;

public final class DJILocationConfigurations {
    public static Boolean gWW;

    static {
        DJILocationConfigurations.gWW = Boolean.valueOf(false);
    }

    public static LocationConfiguration Wwwww(boolean z, boolean z1) {
        Builder locationConfiguration$Builder0 = new Builder();
        if(DJILocationConfigurations.gWW.booleanValue()) {
            locationConfiguration$Builder0.mj(z).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new com.dji.mapkit.lbs.configuration.LostServicesConfiguration.Builder().bTN()).mj(z);
        }
        else {
            locationConfiguration$Builder0.mj(z).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new com.dji.mapkit.lbs.configuration.DefaultProviderConfiguration.Builder().bTt());
        }
        if(z1) {
            locationConfiguration$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new com.dji.mapkit.lbs.configuration.AMapServiceConfiguration.Builder().lY(z).bTm());
        }
        return locationConfiguration$Builder0.bTK();
    }

    public static LocationConfiguration mb(boolean z) {
    }
}

