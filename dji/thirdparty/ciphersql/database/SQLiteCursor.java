package dji.thirdparty.ciphersql.database;

import android.database.DataSetObserver;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import dji.thirdparty.ciphersql.AbstractWindowedCursor;
import dji.thirdparty.ciphersql.CursorWindow;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class SQLiteCursor extends AbstractWindowedCursor {
    public static class MainThreadNotificationHandler extends Handler {
        private final WeakReference wrappedCursor;

        MainThreadNotificationHandler(SQLiteCursor sQLiteCursor0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    final class QueryThread implements Runnable {
        private final int mThreadState;

        QueryThread(SQLiteCursor sQLiteCursor0, int v) {
        }

        @Override
        public void run() {
        }

        private void sendMessage() {
        }
    }

    static final int NO_COUNT;
    static final String TAG;
    private Map mColumnNameMap;
    private String[] mColumns;
    private int mCount;
    private int mCursorState;
    private SQLiteDatabase mDatabase;
    private SQLiteCursorDriver mDriver;
    private String mEditTable;
    private int mInitialRead;
    private ReentrantLock mLock;
    private int mMaxRead;
    protected MainThreadNotificationHandler mNotificationHandler;
    private boolean mPendingData;
    private SQLiteQuery mQuery;
    private Throwable mStackTrace;

    public SQLiteCursor(SQLiteDatabase sQLiteDatabase0, SQLiteCursorDriver sQLiteCursorDriver0, String s, SQLiteQuery sQLiteQuery0) {
    }

    static boolean access$002(SQLiteCursor sQLiteCursor0, boolean z) {
    }

    static CursorWindow access$100(SQLiteCursor sQLiteCursor0) {
    }

    static ReentrantLock access$200(SQLiteCursor sQLiteCursor0) {
    }

    static int access$300(SQLiteCursor sQLiteCursor0) {
    }

    static int access$400(SQLiteCursor sQLiteCursor0) {
        return sQLiteCursor0.mMaxRead;
    }

    static int access$500(SQLiteCursor sQLiteCursor0) {
    }

    static int access$502(SQLiteCursor sQLiteCursor0, int v) {
    }

    static SQLiteQuery access$600(SQLiteCursor sQLiteCursor0) {
    }

    static void access$700(SQLiteCursor sQLiteCursor0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void close() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean commitUpdates(Map map0) {
        if(!this.supportsUpdates()) {
            Log.e("Cursor", "commitUpdates not supported on this cursor, did you include the _id column?");
            return false;
        }
        HashMap hashMap0 = this.mUpdatedRows;
        __monitor_enter(hashMap0);
        if(map0 != null) {
            try {
                this.mUpdatedRows.putAll(map0);
            label_7:
                if(this.mUpdatedRows.size() == 0) {
                    __monitor_exit(hashMap0);
                    return true;
                }
                this.mDatabase.beginTransaction();
                goto label_11;
            }
            catch(Throwable throwable0) {
                __monitor_exit(hashMap0);
                throw throwable0;
            }
        }
        goto label_7;
        try {
        label_11:
            StringBuilder stringBuilder0 = new StringBuilder(0x80);
            for(Object object0: this.mUpdatedRows.entrySet()) {
                Map map1 = (Map)((Map.Entry)object0).getValue();
                Long long0 = (Long)((Map.Entry)object0).getKey();
                if(long0 != null && map1 != null) {
                    if(map1.size() == 0) {
                        continue;
                    }
                    long v = (long)long0;
                    Iterator iterator1 = map1.entrySet().iterator();
                    stringBuilder0.setLength(0);
                    stringBuilder0.append("UPDATE " + this.mEditTable + " SET ");
                    Object[] arr_object = new Object[map1.size()];
                    for(int v1 = 0; iterator1.hasNext(); ++v1) {
                        Object object1 = iterator1.next();
                        stringBuilder0.append(((String)((Map.Entry)object1).getKey()));
                        stringBuilder0.append("=?");
                        arr_object[v1] = ((Map.Entry)object1).getValue();
                        if(iterator1.hasNext()) {
                            stringBuilder0.append(", ");
                        }
                    }
                    stringBuilder0.append(" WHERE " + this.mColumns[this.mRowIdColumnIndex] + '=' + v);
                    stringBuilder0.append(';');
                    this.mDatabase.execSQL(stringBuilder0.toString(), arr_object);
                    this.mDatabase.rowUpdated(this.mEditTable, v);
                    continue;
                }
                throw new IllegalStateException("null rowId or values found! rowId = " + long0 + ", values = " + map1);
            }
            this.mDatabase.setTransactionSuccessful();
            goto label_45;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.mDatabase.endTransaction();
            throw throwable1;
        label_45:
            this.mDatabase.endTransaction();
            this.mUpdatedRows.clear();
            __monitor_exit(hashMap0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        this.onChange(true);
        return true;
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void deactivate() {
    }

    private void deactivateCommon() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean deleteRow() {
    }

    private void fillWindow(int v) {
        if(this.mWindow == null) {
            this.mWindow = new CursorWindow(true);
        }
        else {
            ++this.mCursorState;
            this.queryThreadLock();
            try {
                this.mWindow.clear();
            }
            catch(Throwable throwable0) {
                this.queryThreadUnlock();
                throw throwable0;
            }
            this.queryThreadUnlock();
        }
        this.mWindow.setStartPosition(v);
        this.mCount = this.mQuery.fillWindow(this.mWindow, this.mInitialRead, 0);
        if(this.mCount == -1) {
            this.mCount = v + this.mInitialRead;
            new Thread(new QueryThread(this, this.mCursorState), "query thread").start();
        }
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void fillWindow(int v, android.database.CursorWindow cursorWindow0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void finalize() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getColumnIndex(String s) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public String[] getColumnNames() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getCount() {
    }

    public SQLiteDatabase getDatabase() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean onMove(int v, int v1) {
    }

    private void queryThreadLock() {
    }

    private void queryThreadUnlock() {
        ReentrantLock reentrantLock0 = this.mLock;
        if(reentrantLock0 != null) {
            reentrantLock0.unlock();
        }
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean requery() {
    }

    public void setLoadStyle(int v, int v1) {
    }

    public void setSelectionArguments(String[] arr_s) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractWindowedCursor
    public void setWindow(CursorWindow cursorWindow0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean supportsUpdates() {
        return TextUtils.isEmpty(this.mEditTable) ^ 1;
    }
}

