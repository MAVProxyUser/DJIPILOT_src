package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzw implements zzx {
    private final IBinder zza;

    zzw(IBinder iBinder0) {
    }

    @Override  // android.os.IInterface
    public final IBinder asBinder() {
    }

    @Override  // com.google.firebase.iid.zzx
    public final void zza(Message message0) throws RemoteException {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
        parcel0.writeInt(1);
        message0.writeToParcel(parcel0, 0);
        try {
            this.zza.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

