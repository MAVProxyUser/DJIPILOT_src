package com.mapzen.android.lost.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import com.mapzen.android.lost.api.LocationSettingsRequest;
import com.mapzen.android.lost.api.LocationSettingsResult;
import com.mapzen.android.lost.api.PendingResult;
import com.mapzen.android.lost.api.Result;
import com.mapzen.android.lost.api.ResultCallback;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

class LocationSettingsResultRequest extends PendingResult {
    private Future future;
    private final PendingIntentGenerator isi;
    private final LocationSettingsRequest isj;
    private ResultCallback isk;
    private SettingsDialogDisplayer isl;
    private final LocationManager locationManager;
    private final PackageManager packageManager;

    LocationSettingsResultRequest(Context context0, PendingIntentGenerator pendingIntentGenerator0, LocationSettingsRequest locationSettingsRequest0) {
    }

    private LocationSettingsResult Cz(int v) {
    }

    private LocationSettingsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {

        class com.mapzen.android.lost.internal.LocationSettingsResultRequest.1 implements Callable {
            final LocationSettingsResultRequest ism;

            com.mapzen.android.lost.internal.LocationSettingsResultRequest.1(LocationSettingsResultRequest locationSettingsResultRequest0) {
            }

            public LocationSettingsResult cCz() throws Exception {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public LocationSettingsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, timeUnit0);
    }

    static LocationSettingsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResultRequest locationSettingsResultRequest0) {
        return locationSettingsResultRequest0.cCy();
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public Result Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, timeUnit0);
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultCallback resultCallback0) {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultCallback resultCallback0, long v, TimeUnit timeUnit0) {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public Result cBV() {
    }

    public LocationSettingsResult cCx() {
    }

    private LocationSettingsResult cCy() {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void cancel() {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public boolean isCanceled() {
    }
}

