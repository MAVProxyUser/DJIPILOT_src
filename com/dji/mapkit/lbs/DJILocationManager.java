package com.dji.mapkit.lbs;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.configuration.LocationConfiguration;
import com.dji.mapkit.lbs.listener.DJIGpsStatusListener;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import com.dji.mapkit.lbs.provider.LocationProvider;
import com.dji.mapkit.lbs.view.ContextProcessor;

public class DJILocationManager {
    public static class Builder {
        private DJILocationListener gWI;
        private LocationConfiguration gWJ;
        private LocationProvider gWK;
        private ContextProcessor gWL;
        private DJIGpsStatusListener gWN;

        public Builder(Context context0) {
            this.gWL = new ContextProcessor(context0);
        }

        public Builder(ContextProcessor contextProcessor0) {
        }

        public Builder Kkkkkkkkkkkkkkk(Activity activity0) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
        }

        static ContextProcessor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJILocationManager$Builder0) {
            return dJILocationManager$Builder0.gWL;
        }

        static LocationProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJILocationManager$Builder0) {
        }

        static LocationConfiguration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJILocationManager$Builder0) {
        }

        static DJILocationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJILocationManager$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationConfiguration locationConfiguration0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGpsStatusListener dJIGpsStatusListener0) {
            this.gWN = dJIGpsStatusListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILocationListener dJILocationListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationProvider locationProvider0) {
            this.gWK = locationProvider0;
            return this;
        }

        public DJILocationManager bTg() {
        }
    }

    private boolean cra;
    private DJILocationListener gWI;
    private LocationConfiguration gWJ;
    private LocationProvider gWK;
    private ContextProcessor gWL;
    private static boolean gWM;
    private boolean mResumed;

    static {
    }

    private DJILocationManager(Builder dJILocationManager$Builder0) {
    }

    DJILocationManager(Builder dJILocationManager$Builder0, com.dji.mapkit.lbs.DJILocationManager.1 dJILocationManager$10) {
    }

    public LocationConfiguration bTb() {
        return this.gWJ;
    }

    public boolean bTc() {
        return this.gWK.isWaiting();
    }

    public boolean bTd() {
    }

    public float bTe() {
    }

    private boolean bTf() {
    }

    public void cancel() {
    }

    public DJILatLng getLastKnownLocation() {
        return !DJILocationManager.gWM || !this.cra ? null : this.gWK.getLastKnownLocation();
    }

    public void lW(boolean z) {
    }

    public void lX(boolean z) {
    }

    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    class com.dji.mapkit.lbs.DJILocationManager.1 {
    }

}

