package dji.thirdparty.ciphersql;

import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import java.util.Map;

public final class BulkCursorToCursorAdaptor extends AbstractWindowedCursor {
    private static final String TAG;
    private IBulkCursor mBulkCursor;
    private String[] mColumns;
    private int mCount;
    private SelfContentObserver mObserverBridge;
    private boolean mWantsAllOnMoveCalls;

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void close() {
        super.close();
        try {
            this.mBulkCursor.close();
        }
        catch(RemoteException unused_ex) {
            Log.w("BulkCursor", "Remote process exception when closing");
        }
        this.mWindow = null;
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean commitUpdates(Map map0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractWindowedCursor
    public void copyStringToBuffer(int v, CharArrayBuffer charArrayBuffer0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void deactivate() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean deleteRow() {
    }

    public static int findRowIdColumnIndex(String[] arr_s) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public String[] getColumnNames() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getCount() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public Bundle getExtras() {
    }

    public IContentObserver getObserver() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean onMove(int v, int v1) {
        try {
            if(this.mWindow == null) {
                this.mWindow = this.mBulkCursor.getWindow(v1);
                return this.mWindow != null;
            }
            if(v1 < this.mWindow.getStartPosition() || v1 >= this.mWindow.getStartPosition() + this.mWindow.getNumRows()) {
                this.mWindow = this.mBulkCursor.getWindow(v1);
                return this.mWindow != null;
            }
            if(this.mWantsAllOnMoveCalls) {
                this.mBulkCursor.onMove(v1);
                return this.mWindow != null;
            }
        }
        catch(RemoteException unused_ex) {
            Log.e("BulkCursor", "Unable to get window because the remote process is dead");
            return false;
        }
        return this.mWindow != null;
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void registerContentObserver(ContentObserver contentObserver0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean requery() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public Bundle respond(Bundle bundle0) {
    }

    public void set(IBulkCursor iBulkCursor0) {
    }

    public void set(IBulkCursor iBulkCursor0, int v, int v1) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void unregisterContentObserver(ContentObserver contentObserver0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
    }
}

