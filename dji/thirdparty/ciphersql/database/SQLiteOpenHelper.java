package dji.thirdparty.ciphersql.database;

import android.content.Context;
import dji.thirdparty.ciphersql.DatabaseErrorHandler;

public abstract class SQLiteOpenHelper {
    private static final String TAG;
    private final Context mContext;
    private SQLiteDatabase mDatabase;
    private final DatabaseErrorHandler mErrorHandler;
    private final CursorFactory mFactory;
    private final SQLiteDatabaseHook mHook;
    private boolean mIsInitializing;
    private final String mName;
    private final int mNewVersion;

    static {
    }

    public SQLiteOpenHelper(Context context0, String s, CursorFactory sQLiteDatabase$CursorFactory0, int v) {
    }

    public SQLiteOpenHelper(Context context0, String s, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0) {
    }

    public SQLiteOpenHelper(Context context0, String s, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
        this.mDatabase = null;
        this.mIsInitializing = false;
        if(v >= 1) {
            if(databaseErrorHandler0 != null) {
                this.mContext = context0;
                this.mName = s;
                this.mFactory = sQLiteDatabase$CursorFactory0;
                this.mNewVersion = v;
                this.mHook = sQLiteDatabaseHook0;
                this.mErrorHandler = databaseErrorHandler0;
                return;
            }
            throw new IllegalArgumentException("DatabaseErrorHandler param value can\'t be null.");
        }
        throw new IllegalArgumentException("Version must be >= 1, was " + v);
    }

    public void close() {
        synchronized(this) {
            if(this.mIsInitializing) {
                throw new IllegalStateException("Closed during initialization");
            }
            if(this.mDatabase != null && (this.mDatabase.isOpen())) {
                this.mDatabase.close();
                this.mDatabase = null;
            }
        }
    }

    public SQLiteDatabase getReadableDatabase(String s) {
    }

    public SQLiteDatabase getReadableDatabase(char[] arr_c) {
    }

    public SQLiteDatabase getWritableDatabase(String s) {
    }

    public SQLiteDatabase getWritableDatabase(char[] arr_c) {
    }

    public abstract void onCreate(SQLiteDatabase arg1);

    public void onOpen(SQLiteDatabase sQLiteDatabase0) {
    }

    public abstract void onUpgrade(SQLiteDatabase arg1, int arg2, int arg3);
}

