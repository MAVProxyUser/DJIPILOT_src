package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolder.ListenerKey;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Map;

public final class zzas {
    private final zzbj zzcb;
    private final Context zzcu;
    private ContentProviderClient zzcv;
    private boolean zzcw;
    private final Map zzcx;
    private final Map zzcy;
    private final Map zzcz;

    public zzas(Context context0, zzbj zzbj0) {
        this.zzcv = null;
        this.zzcw = false;
        this.zzcx = new HashMap();
        this.zzcy = new HashMap();
        this.zzcz = new HashMap();
        this.zzcu = context0;
        this.zzcb = zzbj0;
    }

    public final Location getLastLocation() throws RemoteException {
        this.zzcb.checkConnected();
        return ((zzao)this.zzcb.getService()).zza("com.dji.industry.pilot");
    }

    public final void removeAllListeners() throws RemoteException {
    }

    private final zzax zza(ListenerHolder listenerHolder0) {
    }

    public final LocationAvailability zza() throws RemoteException {
    }

    public final void zza(PendingIntent pendingIntent0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(Location location0) throws RemoteException {
    }

    public final void zza(ListenerKey listenerHolder$ListenerKey0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(zzaj zzaj0) throws RemoteException {
    }

    public final void zza(zzbd zzbd0, ListenerHolder listenerHolder0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(LocationRequest locationRequest0, PendingIntent pendingIntent0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(LocationRequest locationRequest0, ListenerHolder listenerHolder0, zzaj zzaj0) throws RemoteException {
    }

    public final void zza(boolean z) throws RemoteException {
        this.zzcb.checkConnected();
        ((zzao)this.zzcb.getService()).zza(z);
        this.zzcw = z;
    }

    private final zzat zzb(ListenerHolder listenerHolder0) {
    }

    public final void zzb() throws RemoteException {
    }

    public final void zzb(ListenerKey listenerHolder$ListenerKey0, zzaj zzaj0) throws RemoteException {
    }
}

