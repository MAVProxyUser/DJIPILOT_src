package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;

public interface IStatusCallback extends IInterface {
    public static abstract class Stub extends zab implements IStatusCallback {
        public static final class zaa extends com.google.android.gms.internal.base.zaa implements IStatusCallback {
            zaa(IBinder iBinder0) {
                super(iBinder0, "com.google.android.gms.common.api.internal.IStatusCallback");
            }

            @Override  // com.google.android.gms.common.api.internal.IStatusCallback
            public final void onResult(Status status0) throws RemoteException {
                Parcel parcel0 = this.zaa();
                zac.zaa(parcel0, status0);
                this.zac(1, parcel0);
            }
        }

        public static IStatusCallback asInterface(IBinder iBinder0) {
        }

        @Override  // com.google.android.gms.internal.base.zab
        public boolean dispatchTransaction(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void onResult(Status arg1) throws RemoteException;
}

