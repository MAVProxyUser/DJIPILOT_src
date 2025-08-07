package dji.thirdparty.ciphersql;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

final class BulkCursorProxy implements IBulkCursor {
    private Bundle mExtras;
    private IBinder mRemote;

    public BulkCursorProxy(IBinder iBinder0) {
        this.mRemote = iBinder0;
        this.mExtras = null;
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public void close() throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public int count() throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public void deactivate() throws RemoteException {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        parcel0.writeInterfaceToken("android.content.IBulkCursor");
        this.mRemote.transact(6, parcel0, parcel1, 0);
        DatabaseUtils.readExceptionFromParcel(parcel1);
        parcel0.recycle();
        parcel1.recycle();
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public boolean deleteRow(int v) throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public String[] getColumnNames() throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public Bundle getExtras() throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public boolean getWantsAllOnMoveCalls() throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public CursorWindow getWindow(int v) throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public void onMove(int v) throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public int requery(IContentObserver iContentObserver0, CursorWindow cursorWindow0) throws RemoteException {
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public Bundle respond(Bundle bundle0) throws RemoteException {
        Parcel parcel0 = Parcel.obtain();
        Parcel parcel1 = Parcel.obtain();
        parcel0.writeInterfaceToken("android.content.IBulkCursor");
        parcel0.writeBundle(bundle0);
        this.mRemote.transact(11, parcel0, parcel1, 0);
        DatabaseUtils.readExceptionFromParcel(parcel1);
        Bundle bundle1 = parcel1.readBundle(this.getClass().getClassLoader());
        parcel0.recycle();
        parcel1.recycle();
        return bundle1;
    }

    @Override  // dji.thirdparty.ciphersql.IBulkCursor
    public boolean updateRows(Map map0) throws RemoteException {
    }
}

