package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.zzal;

public final class zzap extends zza implements zzao {
    zzap(IBinder iBinder0) {
        super(iBinder0, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final Location zza(String s) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(long v, boolean z, PendingIntent pendingIntent0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(PendingIntent pendingIntent0, IStatusCallback iStatusCallback0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(Location location0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(zzaj zzaj0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(zzbf zzbf0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(zzo zzo0) throws RemoteException {
        Parcel parcel0 = this.obtainAndWriteInterfaceToken();
        zzc.zza(parcel0, zzo0);
        this.transactAndReadExceptionReturnVoid(75, parcel0);
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(ActivityTransitionRequest activityTransitionRequest0, PendingIntent pendingIntent0, IStatusCallback iStatusCallback0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(GeofencingRequest geofencingRequest0, PendingIntent pendingIntent0, zzam zzam0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(LocationSettingsRequest locationSettingsRequest0, zzaq zzaq0, String s) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(zzal zzal0, zzam zzam0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zza(boolean z) throws RemoteException {
        Parcel parcel0 = this.obtainAndWriteInterfaceToken();
        zzc.zza(parcel0, z);
        this.transactAndReadExceptionReturnVoid(12, parcel0);
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final LocationAvailability zzb(String s) throws RemoteException {
        Parcel parcel0 = this.obtainAndWriteInterfaceToken();
        parcel0.writeString(s);
        Parcel parcel1 = this.transactAndReadException(34, parcel0);
        LocationAvailability locationAvailability0 = (LocationAvailability)zzc.zza(parcel1, LocationAvailability.CREATOR);
        parcel1.recycle();
        return locationAvailability0;
    }

    @Override  // com.google.android.gms.internal.location.zzao
    public final void zzb(PendingIntent pendingIntent0) throws RemoteException {
    }
}

