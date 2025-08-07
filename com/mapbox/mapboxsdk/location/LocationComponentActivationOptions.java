package com.mapbox.mapboxsdk.location;

import android.content.Context;
import com.mapbox.mapboxsdk.location.engine.LocationEngine;
import com.mapbox.mapboxsdk.location.engine.LocationEngineRequest;
import com.mapbox.mapboxsdk.maps.Style;

public class LocationComponentActivationOptions {
    public static class Builder {
        private final Context context;
        private final Style gYR;
        private LocationEngine ibY;
        private LocationEngineRequest ibZ;
        private LocationComponentOptions icF;
        private int icG;
        private boolean icH;
        private boolean icj;

        public Builder(Context context0, Style style0) {
            this.icH = true;
            this.icj = false;
            this.context = context0;
            this.gYR = style0;
        }

        public Builder Bc(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngine locationEngine0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0) {
        }

        public LocationComponentActivationOptions crD() {
        }

        public Builder np(boolean z) {
        }

        public Builder nq(boolean z) {
        }
    }

    private final Context context;
    private final Style gYR;
    private final LocationEngine ibY;
    private final LocationEngineRequest ibZ;
    private final LocationComponentOptions icF;
    private final int icG;
    private final boolean icH;
    private final boolean icj;

    private LocationComponentActivationOptions(Context context0, Style style0, LocationEngine locationEngine0, LocationEngineRequest locationEngineRequest0, LocationComponentOptions locationComponentOptions0, int v, boolean z, boolean z1) {
        this.context = context0;
        this.gYR = style0;
        this.ibY = locationEngine0;
        this.ibZ = locationEngineRequest0;
        this.icF = locationComponentOptions0;
        this.icG = v;
        this.icH = z;
        this.icj = z1;
    }

    LocationComponentActivationOptions(Context context0, Style style0, LocationEngine locationEngine0, LocationEngineRequest locationEngineRequest0, LocationComponentOptions locationComponentOptions0, int v, boolean z, boolean z1, com.mapbox.mapboxsdk.location.LocationComponentActivationOptions.1 locationComponentActivationOptions$10) {
    }

    public static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0) {
    }

    public Context aUD() {
        return this.context;
    }

    public int crA() {
    }

    public boolean crB() {
    }

    public boolean crC() {
    }

    public Style crw() {
    }

    public LocationEngine crx() {
    }

    public LocationEngineRequest cry() {
    }

    public LocationComponentOptions crz() {
    }

    class com.mapbox.mapboxsdk.location.LocationComponentActivationOptions.1 {
    }

}

