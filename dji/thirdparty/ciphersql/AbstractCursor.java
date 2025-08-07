package dji.thirdparty.ciphersql;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObservable;
import android.database.ContentObserver;
import android.database.CrossProcessCursor;
import android.database.CursorWindow;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public abstract class AbstractCursor implements CrossProcessCursor, Cursor {
    public static class SelfContentObserver extends ContentObserver {
        WeakReference mCursor;

        public SelfContentObserver(AbstractCursor abstractCursor0) {
        }

        @Override  // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return false;
        }

        @Override  // android.database.ContentObserver
        public void onChange(boolean z) {
        }
    }

    private static final String TAG;
    protected boolean mClosed;
    ContentObservable mContentObservable;
    protected ContentResolver mContentResolver;
    protected Long mCurrentRowID;
    DataSetObservable mDataSetObservable;
    private Bundle mExtras;
    private Uri mNotifyUri;
    protected int mPos;
    protected int mRowIdColumnIndex;
    private ContentObserver mSelfObserver;
    private final Object mSelfObserverLock;
    private boolean mSelfObserverRegistered;
    protected HashMap mUpdatedRows;

    public void abortUpdates() {
    }

    protected void checkPosition() {
    }

    @Override  // android.database.Cursor
    public void close() {
        this.mClosed = true;
        this.mContentObservable.unregisterAll();
        this.deactivateInternal();
    }

    public boolean commitUpdates() {
    }

    public boolean commitUpdates(Map map0) {
    }

    @Override  // android.database.Cursor
    public void copyStringToBuffer(int v, CharArrayBuffer charArrayBuffer0) {
    }

    @Override  // android.database.Cursor
    public void deactivate() {
    }

    public void deactivateInternal() {
    }

    public boolean deleteRow() {
    }

    @Override  // android.database.CrossProcessCursor
    public void fillWindow(int v, CursorWindow cursorWindow0) {
        DatabaseUtils.cursorFillWindow(this, v, cursorWindow0);
    }

    @Override
    protected void finalize() {
    }

    @Override  // android.database.Cursor
    public byte[] getBlob(int v) {
    }

    @Override  // android.database.Cursor
    public int getColumnCount() {
    }

    @Override  // android.database.Cursor
    public int getColumnIndex(String s) {
    }

    @Override  // android.database.Cursor
    public int getColumnIndexOrThrow(String s) {
    }

    @Override  // android.database.Cursor
    public String getColumnName(int v) {
    }

    @Override  // android.database.Cursor
    public abstract String[] getColumnNames();

    @Override  // android.database.Cursor
    public abstract int getCount();

    protected DataSetObservable getDataSetObservable() {
    }

    @Override  // android.database.Cursor
    public abstract double getDouble(int arg1);

    @Override  // android.database.Cursor
    public Bundle getExtras() {
    }

    @Override  // android.database.Cursor
    public abstract float getFloat(int arg1);

    @Override  // android.database.Cursor
    public abstract int getInt(int arg1);

    @Override  // android.database.Cursor
    public abstract long getLong(int arg1);

    @Override  // android.database.Cursor
    public Uri getNotificationUri() {
    }

    @Override  // android.database.Cursor
    public final int getPosition() {
        return this.mPos;
    }

    @Override  // android.database.Cursor
    public abstract short getShort(int arg1);

    @Override  // android.database.Cursor
    public abstract String getString(int arg1);

    @Override  // dji.thirdparty.ciphersql.Cursor, android.database.Cursor
    public abstract int getType(int arg1);

    protected Object getUpdatedField(int v) {
    }

    @Override  // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
    }

    @Override  // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
    }

    public dji.thirdparty.ciphersql.CursorWindow getWindow() {
    }

    public boolean hasUpdates() {
    }

    @Override  // android.database.Cursor
    public final boolean isAfterLast() {
    }

    @Override  // android.database.Cursor
    public final boolean isBeforeFirst() {
    }

    @Override  // android.database.Cursor
    public boolean isClosed() {
        return this.mClosed;
    }

    protected boolean isFieldUpdated(int v) {
        if(this.mRowIdColumnIndex != -1 && this.mUpdatedRows.size() > 0) {
            Map map0 = (Map)this.mUpdatedRows.get(this.mCurrentRowID);
            return map0 != null && (map0.containsKey(this.getColumnNames()[v]));
        }
        return false;
    }

    @Override  // android.database.Cursor
    public final boolean isFirst() {
    }

    @Override  // android.database.Cursor
    public final boolean isLast() {
    }

    @Override  // android.database.Cursor
    public abstract boolean isNull(int arg1);

    @Override  // android.database.Cursor
    public final boolean move(int v) {
        return this.moveToPosition(this.mPos + v);
    }

    @Override  // android.database.Cursor
    public final boolean moveToFirst() {
    }

    @Override  // android.database.Cursor
    public final boolean moveToLast() {
    }

    @Override  // android.database.Cursor
    public final boolean moveToNext() {
    }

    @Override  // android.database.Cursor
    public final boolean moveToPosition(int v) {
    }

    @Override  // android.database.Cursor
    public final boolean moveToPrevious() {
    }

    public void notifyDataSetChange() {
        this.mDataSetObservable.notifyChanged();
    }

    protected void onChange(boolean z) {
        Object object0 = this.mSelfObserverLock;
        synchronized(object0) {
            this.mContentObservable.dispatchChange(z);
            if(this.mNotifyUri != null && (z)) {
                this.mContentResolver.notifyChange(this.mNotifyUri, this.mSelfObserver);
            }
            return;
        }
    }

    @Override  // android.database.CrossProcessCursor
    public boolean onMove(int v, int v1) {
        return true;
    }

    @Override  // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver0) {
    }

    @Override  // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
    }

    @Override  // android.database.Cursor
    public boolean requery() {
    }

    @Override  // android.database.Cursor
    public Bundle respond(Bundle bundle0) {
    }

    @Override  // android.database.Cursor
    public void setExtras(Bundle bundle0) {
    }

    @Override  // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver0, Uri uri0) {
    }

    public boolean supportsUpdates() {
    }

    @Override  // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver0) {
        if(!this.mClosed) {
            this.mContentObservable.unregisterObserver(contentObserver0);
        }
    }

    @Override  // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
        this.mDataSetObservable.unregisterObserver(dataSetObserver0);
    }

    public boolean update(int v, Object object0) {
    }

    public boolean updateBlob(int v, byte[] arr_b) {
    }

    public boolean updateDouble(int v, double f) {
    }

    public boolean updateFloat(int v, float f) {
    }

    public boolean updateInt(int v, int v1) {
        return this.update(v, Integer.valueOf(v1));
    }

    public boolean updateLong(int v, long v1) {
    }

    public boolean updateShort(int v, short v1) {
    }

    public boolean updateString(int v, String s) {
    }

    public boolean updateToNull(int v) {
    }
}

