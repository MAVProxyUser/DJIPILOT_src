package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

public interface IAccountAccessor extends IInterface {
    public static abstract class Stub extends zzb implements IAccountAccessor {
        public static final class zza extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
            zza(IBinder iBinder0) {
            }

            @Override  // com.google.android.gms.common.internal.IAccountAccessor
            public final Account getAccount() throws RemoteException {
                Parcel parcel0 = this.zza(2, this.zza());
                Account account0 = (Account)zzc.zza(parcel0, Account.CREATOR);
                parcel0.recycle();
                return account0;
            }
        }

        public Stub() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        public static IAccountAccessor asInterface(IBinder iBinder0) {
        }

        @Override  // com.google.android.gms.internal.common.zzb
        public final boolean zza(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    Account getAccount() throws RemoteException;
}

