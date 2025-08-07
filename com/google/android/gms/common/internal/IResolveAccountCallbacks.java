package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.zaa;
import com.google.android.gms.internal.base.zab;

public interface IResolveAccountCallbacks extends IInterface {
    public static abstract class Stub extends zab implements IResolveAccountCallbacks {
        public static class Proxy extends zaa implements IResolveAccountCallbacks {
            Proxy(IBinder iBinder0) {
                super(iBinder0, "com.google.android.gms.common.internal.IResolveAccountCallbacks");
            }

            @Override  // com.google.android.gms.common.internal.IResolveAccountCallbacks
            public void onAccountResolutionComplete(ResolveAccountResponse resolveAccountResponse0) throws RemoteException {
            }
        }

        public static IResolveAccountCallbacks asInterface(IBinder iBinder0) {
            if(iBinder0 == null) {
                return null;
            }
            IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.IResolveAccountCallbacks");
            return (iInterface0 instanceof IResolveAccountCallbacks) ? ((IResolveAccountCallbacks)iInterface0) : new Proxy(iBinder0);
        }

        @Override  // com.google.android.gms.internal.base.zab
        public boolean dispatchTransaction(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void onAccountResolutionComplete(ResolveAccountResponse arg1) throws RemoteException;
}

