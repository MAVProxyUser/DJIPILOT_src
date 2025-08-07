package dji.thirdparty.ciphersql;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class BulkCursorNative extends Binder implements IBulkCursor {
    public BulkCursorNative() {
        this.attachInterface(this, "android.content.IBulkCursor");
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
    }

    public static IBulkCursor asInterface(IBinder iBinder0) {
    }

    @Override  // android.os.Binder
    public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
    }
}

