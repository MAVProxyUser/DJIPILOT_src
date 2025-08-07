package com.dji.mapkit.lbs.provider;

import android.content.Context;
import android.location.Location;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationLog;

public class AMapServiceLocationSource implements AMapLocationListener {
    interface SourceListener {
        void onLocationChanged(DJILatLng arg1);

        void yz(int arg1);
    }

    private AMapLocationClient gYb;
    private AMapLocationClientOption gYc;
    private final SourceListener gYd;
    private boolean isCanceled;
    private Location mLastLocation;

    public AMapServiceLocationSource(Context context0, AMapLocationClientOption aMapLocationClientOption0, SourceListener aMapServiceLocationSource$SourceListener0) {
        this.gYc = aMapLocationClientOption0;
        this.gYd = aMapServiceLocationSource$SourceListener0;
        this.gYb = new AMapLocationClient(context0);
        this.mLastLocation = null;
        this.isCanceled = false;
    }

    void bTV() {
    }

    void bTW() {
    }

    void destroy() {
        DJILocationLog.LOGI("AMap destroyed");
        this.gYb.onDestroy();
        this.isCanceled = true;
    }

    AMapLocation getLastKnownLocation() {
        this.gYb.setLocationOption(this.gYc);
        return this.gYb.getLastKnownLocation();
    }

    boolean isCanceled() {
        return this.isCanceled;
    }

    @Override  // com.amap.api.location.AMapLocationListener
    public void onLocationChanged(AMapLocation aMapLocation0) {
    }

    void startLocation() {
        this.gYb.setLocationOption(this.gYc);
        this.gYb.startLocation();
        this.isCanceled = false;
    }

    void stopLocation() {
    }
}

