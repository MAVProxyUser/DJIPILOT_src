package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.location.zzad;
import com.google.android.gms.internal.location.zzaj;
import com.google.android.gms.internal.location.zzak;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class FusedLocationProviderClient extends GoogleApi {
    static final class zza extends zzak {
        private final TaskCompletionSource zzac;

        public zza(TaskCompletionSource taskCompletionSource0) {
        }

        @Override  // com.google.android.gms.internal.location.zzaj
        public final void zza(zzad zzad0) {
        }
    }

    public static final String KEY_VERTICAL_ACCURACY;

    public FusedLocationProviderClient(Activity activity0) {
    }

    public FusedLocationProviderClient(Context context0) {
    }

    public Task flushLocations() {
    }

    public Task getLastLocation() {
        return this.doRead(new zzl(this));
    }

    public Task getLocationAvailability() {
        return this.doRead(new zzm(this));
    }

    public Task removeLocationUpdates(PendingIntent pendingIntent0) {
    }

    public Task removeLocationUpdates(LocationCallback locationCallback0) {
    }

    public Task requestLocationUpdates(LocationRequest locationRequest0, PendingIntent pendingIntent0) {
    }

    public Task requestLocationUpdates(LocationRequest locationRequest0, LocationCallback locationCallback0, Looper looper0) {
    }

    public Task setMockLocation(Location location0) {
    }

    public Task setMockMode(boolean z) {
    }

    static zzaj zza(FusedLocationProviderClient fusedLocationProviderClient0, TaskCompletionSource taskCompletionSource0) {
    }

    private final zzaj zza(TaskCompletionSource taskCompletionSource0) {
    }
}

