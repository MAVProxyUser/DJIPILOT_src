package com.dji.mapkit.lbs.provider;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.configuration.LocationConfiguration;
import com.dji.mapkit.lbs.listener.DJIGpsStatusListener;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import com.dji.mapkit.lbs.view.ContextProcessor;
import java.lang.ref.WeakReference;

public abstract class LocationProvider {
    protected int gTX;
    private LocationConfiguration gWJ;
    private ContextProcessor gWL;
    private WeakReference gYB;
    private WeakReference gYC;
    private boolean isWaiting;

    public LocationProvider() {
        this.isWaiting = false;
        this.gTX = 0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationProvider locationProvider0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextProcessor contextProcessor0, LocationConfiguration locationConfiguration0, DJILocationListener dJILocationListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextProcessor contextProcessor0, LocationConfiguration locationConfiguration0, DJILocationListener dJILocationListener0, DJIGpsStatusListener dJIGpsStatusListener0) {
    }

    public abstract void bTT();

    protected LocationConfiguration bTb() {
    }

    protected DJILocationListener bUI() {
    }

    protected DJIGpsStatusListener bUJ() {
    }

    protected Fragment bUK() {
    }

    public abstract void cancel();

    protected Activity getActivity() {
    }

    protected Context getContext() {
    }

    protected Dialog getDialog() {
    }

    public abstract DJILatLng getLastKnownLocation();

    public void initialize() {
    }

    public boolean isWaiting() {
        return this.isWaiting;
    }

    public abstract void lX(boolean arg1);

    public void ms(boolean z) {
    }

    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }
}

