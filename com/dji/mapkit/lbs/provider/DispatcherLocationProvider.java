package com.dji.mapkit.lbs.provider;

import android.app.Dialog;
import android.content.Intent;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask.ContinuousTaskRunner;
import com.dji.mapkit.lbs.listener.FallbackListener;

public class DispatcherLocationProvider extends LocationProvider implements ContinuousTaskRunner, FallbackListener {
    private static final String TAG;
    private LocationProvider gWK;
    private Dialog gYj;
    private DispatcherLocationSource gYk;
    private AMapServiceLocationProvider gYl;
    private LostServicesLocationProvider gYm;
    private DefaultLocationProvider gYn;
    private GooglePlayServicesLocationProvider gYo;

    static {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationProvider locationProvider0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DispatcherLocationSource dispatcherLocationSource0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.FallbackListener
    public void azf() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void bTT() {
    }

    void bUl() {
    }

    void bUm() {
    }

    void bUn() {
    }

    void bUo() {
    }

    DJILatLng bUp() {
    }

    DJILatLng bUq() {
    }

    DJILatLng bUr() {
    }

    DJILatLng bUs() {
    }

    private DispatcherLocationSource bUt() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void cancel() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public DJILatLng getLastKnownLocation() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void initialize() {
        super.initialize();
        this.bUt().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public boolean isWaiting() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void lX(boolean z) {
    }

    void mr(boolean z) {
    }

    @Override  // com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask$ContinuousTaskRunner
    public void ng(String s) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onDestroy() {
        super.onDestroy();
        LocationProvider locationProvider0 = this.gWK;
        if(locationProvider0 != null) {
            locationProvider0.onDestroy();
        }
        this.bUt().bUv().stop();
        this.bUt().bUw().stop();
        this.bUt().bUx().stop();
        this.gYk = null;
        this.gYj = null;
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onPause() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onResume() {
    }
}

