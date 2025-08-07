package dji.thirdparty.ciphersql;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IContentObserver extends IInterface {
    public static abstract class Stub extends Binder implements IContentObserver {
        static class Proxy implements IContentObserver {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
                this.mRemote = iBinder0;
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // dji.thirdparty.ciphersql.IContentObserver
            public void onChange(boolean z) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_onChange;

        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        public static IContentObserver asInterface(IBinder iBinder0) {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }
    }

    void onChange(boolean arg1) throws RemoteException;
}

