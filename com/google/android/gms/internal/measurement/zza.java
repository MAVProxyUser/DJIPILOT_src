package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class zza implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zza(IBinder iBinder0, String s) {
    }

    protected final Parcel a_() {
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
    }

    protected final Parcel zza(int v, Parcel parcel0) throws RemoteException {
        Parcel parcel1 = Parcel.obtain();
        try {
            this.zza.transact(v, parcel0, parcel1, 0);
            parcel1.readException();
        }
        catch(RuntimeException runtimeException0) {
            try {
                parcel1.recycle();
                throw runtimeException0;
            }
            catch(Throwable throwable0) {
                parcel0.recycle();
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
        return parcel1;
    }

    protected final void zzb(int v, Parcel parcel0) throws RemoteException {
    }
}

