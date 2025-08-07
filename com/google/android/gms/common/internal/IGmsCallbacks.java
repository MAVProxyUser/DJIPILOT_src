package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;

public interface IGmsCallbacks extends IInterface {
    public static abstract class zza extends zzb implements IGmsCallbacks {
        public zza() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override  // com.google.android.gms.internal.common.zzb
        public final boolean zza(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void onPostInitComplete(int arg1, IBinder arg2, Bundle arg3) throws RemoteException;

    void zza(int arg1, Bundle arg2) throws RemoteException;

    void zza(int arg1, IBinder arg2, com.google.android.gms.common.internal.zzb arg3) throws RemoteException;
}

