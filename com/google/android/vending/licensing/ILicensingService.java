package com.google.android.vending.licensing;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ILicensingService extends IInterface {
    public static abstract class Stub extends Binder implements ILicensingService {
        static class Proxy implements ILicensingService {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            @Override  // com.google.android.vending.licensing.ILicensingService
            public void checkLicense(long v, String s, ILicenseResultListener iLicenseResultListener0) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                    parcel0.writeLong(v);
                    parcel0.writeString(s);
                    parcel0.writeStrongBinder((iLicenseResultListener0 == null ? null : iLicenseResultListener0.asBinder()));
                    this.mRemote.transact(1, parcel0, null, 1);
                }
                catch(Throwable throwable0) {
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel0.recycle();
            }

            public String getInterfaceDescriptor() {
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_checkLicense;

        @Override  // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static ILicensingService asInterface(IBinder iBinder0) {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void checkLicense(long arg1, String arg2, ILicenseResultListener arg3) throws RemoteException;
}

