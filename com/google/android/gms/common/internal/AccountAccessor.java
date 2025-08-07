package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;

public class AccountAccessor extends Stub {
    @Override
    public boolean equals(Object object0) {
        throw new NoSuchMethodError();
    }

    @Override  // com.google.android.gms.common.internal.IAccountAccessor
    public final Account getAccount() {
    }

    public static Account getAccountBinderSafe(IAccountAccessor iAccountAccessor0) {
        Account account0;
        if(iAccountAccessor0 != null) {
            long v = Binder.clearCallingIdentity();
            try {
                try {
                    account0 = iAccountAccessor0.getAccount();
                    goto label_10;
                }
                catch(RemoteException unused_ex) {
                }
                Log.w("AccountAccessor", "Remote account accessor probably died");
            }
            catch(Throwable throwable0) {
                Binder.restoreCallingIdentity(v);
                throw throwable0;
            }
            Binder.restoreCallingIdentity(v);
            return null;
        label_10:
            Binder.restoreCallingIdentity(v);
            return account0;
        }
        return null;
    }
}

