package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder;
import com.google.android.gms.common.api.internal.ListenerHolder.ListenerKey;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.zzal;

public final class zzaz extends zzk {
    private final zzas zzde;

    public zzaz(Context context0, Looper looper0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0, String s) {
    }

    public zzaz(Context context0, Looper looper0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0, String s, ClientSettings clientSettings0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api$Client
    public final void disconnect() {
    }

    public final Location getLastLocation() throws RemoteException {
    }

    public final LocationAvailability zza() throws RemoteException {
    }

    public final void zza(long v, PendingIntent pendingIntent0) throws RemoteException {
    }

    public final void zza(PendingIntent pendingIntent0, ResultHolder baseImplementation$ResultHolder0) throws RemoteException {
    }

    public final void zza(PendingIntent pendingIntent0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(Location location0) throws RemoteException {
        this.zzde.zza(location0);
    }

    public final void zza(ListenerKey listenerHolder$ListenerKey0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(zzaj zzaj0) throws RemoteException {
    }

    public final void zza(zzbd zzbd0, ListenerHolder listenerHolder0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(ActivityTransitionRequest activityTransitionRequest0, PendingIntent pendingIntent0, ResultHolder baseImplementation$ResultHolder0) throws RemoteException {
    }

    public final void zza(GeofencingRequest geofencingRequest0, PendingIntent pendingIntent0, ResultHolder baseImplementation$ResultHolder0) throws RemoteException {
    }

    public final void zza(LocationRequest locationRequest0, PendingIntent pendingIntent0, zzaj zzaj0) throws RemoteException {
        this.zzde.zza(locationRequest0, pendingIntent0, zzaj0);
    }

    public final void zza(LocationRequest locationRequest0, ListenerHolder listenerHolder0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(LocationSettingsRequest locationSettingsRequest0, ResultHolder baseImplementation$ResultHolder0, String s) throws RemoteException {
    }

    public final void zza(zzal zzal0, ResultHolder baseImplementation$ResultHolder0) throws RemoteException {
    }

    public final void zza(boolean z) throws RemoteException {
    }

    public final void zzb(PendingIntent pendingIntent0) throws RemoteException {
    }

    public final void zzb(ListenerKey listenerHolder$ListenerKey0, zzaj zzaj0) throws RemoteException {
    }
}

