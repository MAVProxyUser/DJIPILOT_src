package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface INotificationSideChannel extends IInterface {
    public static class Default implements INotificationSideChannel {
        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        @Override  // android.support.v4.app.INotificationSideChannel
        public void cancel(String s, int v, String s1) throws RemoteException {
        }

        @Override  // android.support.v4.app.INotificationSideChannel
        public void cancelAll(String s) throws RemoteException {
        }

        @Override  // android.support.v4.app.INotificationSideChannel
        public void notify(String s, int v, String s1, Notification notification0) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements INotificationSideChannel {
        static class Proxy implements INotificationSideChannel {
            private IBinder mRemote;
            public static INotificationSideChannel sDefaultImpl;

            Proxy(IBinder iBinder0) {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            @Override  // android.support.v4.app.INotificationSideChannel
            public void cancel(String s, int v, String s1) throws RemoteException {
            }

            @Override  // android.support.v4.app.INotificationSideChannel
            public void cancelAll(String s) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
                    parcel0.writeString(s);
                    if(!this.mRemote.transact(3, parcel0, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().cancelAll(s);
                        goto label_9;
                    }
                    goto label_11;
                }
                catch(Throwable throwable0) {
                    parcel0.recycle();
                    throw throwable0;
                }
            label_9:
                parcel0.recycle();
                return;
            label_11:
                parcel0.recycle();
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // android.support.v4.app.INotificationSideChannel
            public void notify(String s, int v, String s1, Notification notification0) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int TRANSACTION_cancel;
        static final int TRANSACTION_cancelAll;
        static final int TRANSACTION_notify;

        public Stub() {
            this.attachInterface(this, "android.support.v4.app.INotificationSideChannel");
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        public static INotificationSideChannel asInterface(IBinder iBinder0) {
        }

        public static INotificationSideChannel getDefaultImpl() {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        }

        public static boolean setDefaultImpl(INotificationSideChannel iNotificationSideChannel0) {
            if(Proxy.sDefaultImpl == null && iNotificationSideChannel0 != null) {
                Proxy.sDefaultImpl = iNotificationSideChannel0;
                return true;
            }
            return false;
        }
    }

    void cancel(String arg1, int arg2, String arg3) throws RemoteException;

    void cancelAll(String arg1) throws RemoteException;

    void notify(String arg1, int arg2, String arg3, Notification arg4) throws RemoteException;
}

