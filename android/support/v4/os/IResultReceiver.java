package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IResultReceiver extends IInterface {
    public static class Default implements IResultReceiver {
        @Override  // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override  // android.support.v4.os.IResultReceiver
        public void send(int v, Bundle bundle0) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IResultReceiver {
        static class Proxy implements IResultReceiver {
            private IBinder mRemote;
            public static IResultReceiver sDefaultImpl;

            Proxy(IBinder iBinder0) {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // android.support.v4.os.IResultReceiver
            public void send(int v, Bundle bundle0) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_send;

        @Override  // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static IResultReceiver asInterface(IBinder iBinder0) {
        }

        public static IResultReceiver getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }

        public static boolean setDefaultImpl(IResultReceiver iResultReceiver0) {
            if(Proxy.sDefaultImpl == null && iResultReceiver0 != null) {
                Proxy.sDefaultImpl = iResultReceiver0;
                return true;
            }
            return false;
        }
    }

    void send(int arg1, Bundle arg2) throws RemoteException;
}

