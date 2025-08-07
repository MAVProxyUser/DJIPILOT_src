package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.zzal;

public interface zzao extends IInterface {
    Location zza(String arg1) throws RemoteException;

    void zza(long arg1, boolean arg2, PendingIntent arg3) throws RemoteException;

    void zza(PendingIntent arg1, IStatusCallback arg2) throws RemoteException;

    void zza(Location arg1) throws RemoteException;

    void zza(zzaj arg1) throws RemoteException;

    void zza(zzbf arg1) throws RemoteException;

    void zza(zzo arg1) throws RemoteException;

    void zza(ActivityTransitionRequest arg1, PendingIntent arg2, IStatusCallback arg3) throws RemoteException;

    void zza(GeofencingRequest arg1, PendingIntent arg2, zzam arg3) throws RemoteException;

    void zza(LocationSettingsRequest arg1, zzaq arg2, String arg3) throws RemoteException;

    void zza(zzal arg1, zzam arg2) throws RemoteException;

    void zza(boolean arg1) throws RemoteException;

    LocationAvailability zzb(String arg1) throws RemoteException;

    void zzb(PendingIntent arg1) throws RemoteException;
}

