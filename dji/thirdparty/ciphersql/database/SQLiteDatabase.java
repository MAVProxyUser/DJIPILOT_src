package dji.thirdparty.ciphersql.database;

import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import dji.thirdparty.ciphersql.CrossProcessCursorWrapper;
import dji.thirdparty.ciphersql.Cursor;
import dji.thirdparty.ciphersql.CursorWrapper;
import dji.thirdparty.ciphersql.DatabaseErrorHandler;
import dji.thirdparty.ciphersql.SQLException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;

public class SQLiteDatabase extends SQLiteClosable {
    public interface CursorFactory {
        Cursor newCursor(SQLiteDatabase arg1, SQLiteCursorDriver arg2, String arg3, SQLiteQuery arg4);
    }

    public interface LibraryLoader {
        void loadLibraries(String[] arg1);
    }

    static class SyncUpdateInfo {
        String deletedTable;
        String foreignKey;
        String masterTable;

        SyncUpdateInfo(String s, String s1, String s2) {
        }
    }

    private static final String COMMIT_SQL;
    public static final int CONFLICT_ABORT;
    public static final int CONFLICT_FAIL;
    public static final int CONFLICT_IGNORE;
    public static final int CONFLICT_NONE;
    public static final int CONFLICT_REPLACE;
    public static final int CONFLICT_ROLLBACK;
    private static final String[] CONFLICT_VALUES;
    public static final int CREATE_IF_NECESSARY;
    private static final Pattern EMAIL_IN_DB_PATTERN;
    private static final int EVENT_DB_CORRUPT;
    private static final int EVENT_DB_OPERATION;
    static final String GET_LOCK_LOG_PREFIX;
    private static final String KEY_ENCODING;
    private static final int LOCK_ACQUIRED_WARNING_THREAD_TIME_IN_MS;
    private static final int LOCK_ACQUIRED_WARNING_TIME_IN_MS;
    private static final int LOCK_ACQUIRED_WARNING_TIME_IN_MS_ALWAYS_PRINT;
    private static final int LOCK_WARNING_WINDOW_IN_MS;
    private static final String LOG_SLOW_QUERIES_PROPERTY;
    public static final int MAX_SQL_CACHE_SIZE;
    private static final int MAX_WARNINGS_ON_CACHESIZE_CONDITION;
    public static final String MEMORY;
    public static final int NO_LOCALIZED_COLLATORS;
    public static final int OPEN_READONLY;
    public static final int OPEN_READWRITE;
    private static final int OPEN_READ_MASK;
    private static final int QUERY_LOG_SQL_LENGTH;
    private static final int SLEEP_AFTER_YIELD_QUANTUM;
    public static final String SQLCIPHER_ANDROID_VERSION;
    public static final int SQLITE_MAX_LIKE_PATTERN_LENGTH;
    private static final String TAG;
    private int mCacheFullWarnings;
    Map mCompiledQueries;
    private final DatabaseErrorHandler mErrorHandler;
    private CursorFactory mFactory;
    private int mFlags;
    private boolean mInnerTransactionIsSuccessful;
    private long mLastLockMessageTime;
    private String mLastSqlStatement;
    private final ReentrantLock mLock;
    private long mLockAcquiredThreadTime;
    private long mLockAcquiredWallTime;
    private boolean mLockingEnabled;
    private int mMaxSqlCacheSize;
    long mNativeHandle;
    private int mNumCacheHits;
    private int mNumCacheMisses;
    private String mPath;
    private String mPathForLogs;
    private WeakHashMap mPrograms;
    private final int mSlowQueryThreshold;
    private Throwable mStackTrace;
    private final Map mSyncUpdateInfo;
    int mTempTableSequence;
    private String mTimeClosed;
    private String mTimeOpened;
    private boolean mTransactionIsSuccessful;
    private SQLiteTransactionListener mTransactionListener;
    private static WeakHashMap sActiveDatabases;
    private static int sQueryLogTimeInMillis;

    static {
    }

    private SQLiteDatabase(String s, CursorFactory sQLiteDatabase$CursorFactory0, int v, DatabaseErrorHandler databaseErrorHandler0) {
    }

    public SQLiteDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, int v) {
        this(s, sQLiteDatabase$CursorFactory0, v, null);
        this.openDatabaseInternal(arr_c, null);
    }

    public SQLiteDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0) {
        this(s, sQLiteDatabase$CursorFactory0, v, null);
        this.openDatabaseInternal(arr_c, sQLiteDatabaseHook0);
    }

    static void access$000(SQLiteDatabase sQLiteDatabase0, byte[] arr_b) throws SQLException {
    }

    static void access$100(SQLiteDatabase sQLiteDatabase0, char[] arr_c) throws SQLException {
    }

    void addSQLiteClosable(SQLiteClosable sQLiteClosable0) {
    }

    void addToCompiledQueries(String s, SQLiteCompiledSql sQLiteCompiledSql0) {
    }

    public void beginTransaction() {
    }

    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener0) {
        this.lockForced();
        if(this.isOpen()) {
            try {
                if(this.mLock.getHoldCount() > 1) {
                    if(!this.mInnerTransactionIsSuccessful) {
                        return;
                    }
                    IllegalStateException illegalStateException0 = new IllegalStateException("Cannot call beginTransaction between calling setTransactionSuccessful and endTransaction");
                    Log.e("Database", "beginTransaction() failed", illegalStateException0);
                    throw illegalStateException0;
                }
                this.execSQL("BEGIN EXCLUSIVE;");
                this.mTransactionListener = sQLiteTransactionListener0;
                this.mTransactionIsSuccessful = true;
                this.mInnerTransactionIsSuccessful = false;
            }
            catch(Throwable throwable0) {
                this.unlockForced();
                throw throwable0;
            }
            if(sQLiteTransactionListener0 != null) {
                try {
                    sQLiteTransactionListener0.onBegin();
                    return;
                }
                catch(RuntimeException runtimeException0) {
                }
                catch(Throwable throwable0) {
                    this.unlockForced();
                    throw throwable0;
                }
                try {
                    this.execSQL("ROLLBACK;");
                    throw runtimeException0;
                }
                catch(Throwable throwable0) {
                }
                this.unlockForced();
                throw throwable0;
            }
            return;
        }
        throw new IllegalStateException("database not open");
    }

    public void changePassword(String s) throws SQLiteException {
    }

    public void changePassword(char[] arr_c) throws SQLiteException {
    }

    private void checkLockHoldTime() {
    }

    public void close() {
    }

    private void closeClosable() {
        this.deallocCachedSqlStatements();
        for(Object object0: this.mPrograms.entrySet()) {
            SQLiteClosable sQLiteClosable0 = (SQLiteClosable)((Map.Entry)object0).getKey();
            if(sQLiteClosable0 == null) {
                continue;
            }
            sQLiteClosable0.onAllReferencesReleasedFromContainer();
        }
    }

    public SQLiteStatement compileStatement(String s) throws SQLException {
    }

    private boolean containsNull(char[] arr_c) {
    }

    public static SQLiteDatabase create(CursorFactory sQLiteDatabase$CursorFactory0, String s) {
    }

    public static SQLiteDatabase create(CursorFactory sQLiteDatabase$CursorFactory0, char[] arr_c) {
    }

    private native void dbclose() {
    }

    private native void dbopen(String arg1, int arg2) {
    }

    private void deallocCachedSqlStatements() {
        Map map0 = this.mCompiledQueries;
        synchronized(map0) {
            for(Object object0: this.mCompiledQueries.values()) {
                ((SQLiteCompiledSql)object0).releaseSqlStatement();
            }
            this.mCompiledQueries.clear();
            return;
        }
    }

    public int delete(String s, String s1, String[] arr_s) {
    }

    private native void enableSqlProfiling(String arg1) {
    }

    private native void enableSqlTracing(String arg1) {
    }

    public void endTransaction() {
    }

    public void execSQL(String s) throws SQLException {
        SystemClock.uptimeMillis();
        this.lock();
        if(this.isOpen()) {
            try {
                this.native_execSQL(s);
            }
            catch(SQLiteDatabaseCorruptException sQLiteDatabaseCorruptException0) {
                try {
                    this.onCorruption();
                    throw sQLiteDatabaseCorruptException0;
                }
                catch(Throwable throwable0) {
                    this.unlock();
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return;
        }
        throw new IllegalStateException("database not open");
    }

    public void execSQL(String s, Object[] arr_object) throws SQLException {
    }

    @Override
    protected void finalize() {
    }

    public static String findEditTable(String s) {
        if(!TextUtils.isEmpty(s)) {
            int v = s.indexOf(0x20);
            int v1 = s.indexOf(44);
            if(v > 0 && (v < v1 || v1 < 0)) {
                return s.substring(0, v);
            }
            return v1 <= 0 || v1 >= v && v >= 0 ? s : s.substring(0, v1);
        }
        throw new IllegalStateException("Invalid tables");
    }

    private static ArrayList getActiveDatabases() {
    }

    private static ArrayList getAttachedDbs(SQLiteDatabase sQLiteDatabase0) {
    }

    private byte[] getBytes(char[] arr_c) {
    }

    SQLiteCompiledSql getCompiledStatementForSql(String s) {
    }

    static ArrayList getDbStats() {
        String s2;
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = SQLiteDatabase.getActiveDatabases().iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            SQLiteDatabase sQLiteDatabase0 = (SQLiteDatabase)object0;
            if(sQLiteDatabase0 == null || !sQLiteDatabase0.isOpen()) {
                continue;
            }
            int v = sQLiteDatabase0.native_getDbLookaside();
            String s = sQLiteDatabase0.getPath();
            int v1 = s.lastIndexOf("/");
            String s1 = s.substring((v1 == -1 ? 0 : v1 + 1));
            ArrayList arrayList1 = SQLiteDatabase.getAttachedDbs(sQLiteDatabase0);
            if(arrayList1 == null) {
                continue;
            }
            int v2 = v;
            int v3 = 0;
            while(true) {
                if(v3 >= arrayList1.size()) {
                    continue label_2;
                }
                Pair pair0 = (Pair)arrayList1.get(v3);
                long v4 = SQLiteDatabase.getPragmaVal(sQLiteDatabase0, ((String)pair0.first) + ".page_count;");
                if(v3 == 0) {
                    s2 = s1;
                }
                else {
                    String s3 = "  (attached) " + ((String)pair0.first);
                    if(((String)pair0.second).trim().length() > 0) {
                        int v5 = ((String)pair0.second).lastIndexOf("/");
                        s3 = s3 + " : " + ((String)pair0.second).substring((v5 == -1 ? 0 : v5 + 1));
                    }
                    s2 = s3;
                    v2 = 0;
                }
                if(v4 > 0L) {
                    arrayList0.add(new DbStats(s2, v4, sQLiteDatabase0.getPageSize(), v2));
                }
                ++v3;
            }
        }
        return arrayList0;
    }

    public int getMaxSqlCacheSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.mMaxSqlCacheSize;
    }

    public long getMaximumSize() {
    }

    public long getPageSize() {
        long v;
        SQLiteStatement sQLiteStatement1;
        this.lock();
        if(this.isOpen()) {
            SQLiteStatement sQLiteStatement0 = null;
            try {
                sQLiteStatement1 = new SQLiteStatement(this, "PRAGMA page_size;");
            }
            catch(Throwable throwable0) {
                goto label_13;
            }
            try {
                v = sQLiteStatement1.simpleQueryForLong();
                goto label_17;
            }
            catch(Throwable throwable1) {
                throwable0 = throwable1;
                sQLiteStatement0 = sQLiteStatement1;
            }
        label_13:
            if(sQLiteStatement0 != null) {
                sQLiteStatement0.close();
            }
            this.unlock();
            throw throwable0;
        label_17:
            sQLiteStatement1.close();
            this.unlock();
            return v;
        }
        throw new IllegalStateException("database not open");
    }

    public final String getPath() {
    }

    private String getPathForLogs() {
    }

    private static long getPragmaVal(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    public Map getSyncedTables() {
    }

    private String getTime() {
    }

    public int getVersion() {
        long v;
        SQLiteStatement sQLiteStatement1;
        this.lock();
        if(this.isOpen()) {
            SQLiteStatement sQLiteStatement0 = null;
            try {
                sQLiteStatement1 = new SQLiteStatement(this, "PRAGMA user_version;");
            }
            catch(Throwable throwable0) {
                goto label_13;
            }
            try {
                v = sQLiteStatement1.simpleQueryForLong();
                goto label_17;
            }
            catch(Throwable throwable1) {
                throwable0 = throwable1;
                sQLiteStatement0 = sQLiteStatement1;
            }
        label_13:
            if(sQLiteStatement0 != null) {
                sQLiteStatement0.close();
            }
            this.unlock();
            throw throwable0;
        label_17:
            sQLiteStatement1.close();
            this.unlock();
            return (int)v;
        }
        throw new IllegalStateException("database not open");
    }

    public boolean inTransaction() {
    }

    public long insert(String s, String s1, ContentValues contentValues0) {
    }

    public long insertOrThrow(String s, String s1, ContentValues contentValues0) throws SQLException {
    }

    public long insertWithOnConflict(String s, String s1, ContentValues contentValues0, int v) {
    }

    public boolean isDbLockedByCurrentThread() {
    }

    public boolean isDbLockedByOtherThreads() {
    }

    public boolean isInCompiledSqlCache(String s) {
        Map map0 = this.mCompiledQueries;
        synchronized(map0) {
            return this.mCompiledQueries.containsKey(s);
        }
    }

    public boolean isOpen() {
    }

    public boolean isReadOnly() {
        return (this.mFlags & 1) == 1;
    }

    private native void key(byte[] arg1) throws SQLException {
    }

    private void keyDatabase(SQLiteDatabaseHook sQLiteDatabaseHook0, Runnable runnable0) {
        if(sQLiteDatabaseHook0 != null) {
            sQLiteDatabaseHook0.preKey(this);
        }
        if(runnable0 != null) {
            runnable0.run();
        }
        if(sQLiteDatabaseHook0 != null) {
            sQLiteDatabaseHook0.postKey(this);
        }
        if(SQLiteDebug.DEBUG_SQL_CACHE) {
            this.mTimeOpened = this.getTime();
        }
        try {
            Cursor cursor0 = this.rawQuery("select count(*) from sqlite_master;", new String[0]);
            if(cursor0 != null) {
                cursor0.moveToFirst();
                cursor0.getInt(0);
                cursor0.close();
                return;
            }
        }
        catch(RuntimeException runtimeException0) {
            Log.e("Database", runtimeException0.getMessage(), runtimeException0);
            throw runtimeException0;
        }
    }

    private native void key_mutf8(char[] arg1) throws SQLException {
    }

    native int lastChangeCount() {
    }

    native long lastInsertRow() {
    }

    private static void loadICUData(Context context0, File file0) {
        FileOutputStream fileOutputStream0;
        ZipInputStream zipInputStream0;
        File file1 = new File(file0, "icu");
        File file2 = new File(file1, "icudt46l.dat");
        OutputStream outputStream0 = null;
        try {
            if(!file1.exists()) {
                file1.mkdirs();
            }
            if(file2.exists()) {
                goto label_52;
            }
            else {
                zipInputStream0 = new ZipInputStream(context0.getAssets().open("icudt46l.zip"));
                goto label_14;
            }
            goto label_54;
        }
        catch(Exception exception0) {
            zipInputStream0 = null;
            goto label_28;
        }
        catch(Throwable throwable0) {
            zipInputStream0 = null;
            goto label_38;
        }
        try {
        label_14:
            zipInputStream0.getNextEntry();
            fileOutputStream0 = new FileOutputStream(file2);
            goto label_19;
        }
        catch(Exception exception0) {
        }
        catch(Throwable throwable0) {
            goto label_38;
        }
        goto label_28;
        try {
        label_19:
            byte[] arr_b = new byte[0x400];
            while(true) {
                int v = zipInputStream0.read(arr_b);
                if(v <= 0) {
                    goto label_54;
                }
                fileOutputStream0.write(arr_b, 0, v);
            }
        }
        catch(Exception exception1) {
        }
        catch(Throwable throwable1) {
            goto label_35;
        }
        outputStream0 = fileOutputStream0;
        exception0 = exception1;
        try {
        label_28:
            Log.e("Database", "Error copying icu dat file", exception0);
            if(file2.exists()) {
                file2.delete();
            }
            throw new RuntimeException(exception0);
        }
        catch(Throwable throwable0) {
        }
        goto label_38;
    label_35:
        outputStream0 = fileOutputStream0;
        throwable0 = throwable1;
    label_38:
        if(zipInputStream0 != null) {
            try {
                zipInputStream0.close();
            label_41:
                if(outputStream0 != null) {
                    outputStream0.flush();
                    outputStream0.close();
                }
                throw throwable0;
            }
            catch(IOException iOException0) {
                Log.e("Database", "Error in closing streams IO streams after expanding ICU dat file", iOException0);
                throw new RuntimeException(iOException0);
            }
        }
        goto label_41;
    label_52:
        fileOutputStream0 = null;
        zipInputStream0 = null;
    label_54:
        if(zipInputStream0 != null) {
            try {
                zipInputStream0.close();
            label_57:
                if(fileOutputStream0 != null) {
                    fileOutputStream0.flush();
                    fileOutputStream0.close();
                    return;
                }
                return;
            }
            catch(IOException iOException1) {
                Log.e("Database", "Error in closing streams IO streams after expanding ICU dat file", iOException1);
                throw new RuntimeException(iOException1);
            }
        }
        goto label_57;
    }

    public static void loadLibs(Context context0) {
        Class class0 = SQLiteDatabase.class;
        synchronized(class0) {
            SQLiteDatabase.loadLibs(context0, context0.getFilesDir());
        }
    }

    public static void loadLibs(Context context0, LibraryLoader sQLiteDatabase$LibraryLoader0) {
        Class class0 = SQLiteDatabase.class;
        synchronized(class0) {
            SQLiteDatabase.loadLibs(context0, context0.getFilesDir(), sQLiteDatabase$LibraryLoader0);
        }
    }

    public static void loadLibs(Context context0, File file0) {

        final class dji.thirdparty.ciphersql.database.SQLiteDatabase.1 implements LibraryLoader {
            @Override  // dji.thirdparty.ciphersql.database.SQLiteDatabase$LibraryLoader
            public void loadLibraries(String[] arr_s) {
                for(int v = 0; v < arr_s.length; ++v) {
                    System.loadLibrary(arr_s[v]);
                }
            }
        }

    }

    public static void loadLibs(Context context0, File file0, LibraryLoader sQLiteDatabase$LibraryLoader0) {
    }

    void lock() {
    }

    private void lockForced() {
    }

    private void markTableSyncable(String s, String s1, String s2, String s3) {
        this.lock();
        try {
            this.native_execSQL("SELECT _sync_dirty FROM " + s2 + " LIMIT 0");
            this.native_execSQL("SELECT " + s1 + " FROM " + s + " LIMIT 0");
        }
        catch(Throwable throwable0) {
            this.unlock();
            throw throwable0;
        }
        this.unlock();
        SyncUpdateInfo sQLiteDatabase$SyncUpdateInfo0 = new SyncUpdateInfo(s2, s3, s1);
        Map map0 = this.mSyncUpdateInfo;
        synchronized(map0) {
            this.mSyncUpdateInfo.put(s, sQLiteDatabase$SyncUpdateInfo0);
            return;
        }
    }

    public void markTableSyncable(String s, String s1) {
    }

    public void markTableSyncable(String s, String s1, String s2) {
    }

    native void native_execSQL(String arg1) throws SQLException {
    }

    private native int native_getDbLookaside() {
    }

    private native void native_key(char[] arg1) throws SQLException {
    }

    private native void native_rawExecSQL(String arg1) {
    }

    private native void native_rekey(String arg1) throws SQLException {
    }

    native void native_setLocale(String arg1, int arg2) {
    }

    private native int native_status(int arg1, boolean arg2) {
    }

    public boolean needUpgrade(int v) {
        return v > this.getVersion();
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteClosable
    protected void onAllReferencesReleased() {
    }

    void onCorruption() {
        Log.e("Database", "Calling error handler for corrupt database (detected) " + this.mPath);
        this.mErrorHandler.onCorruption(this);
    }

    public static SQLiteDatabase openDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0, int v) {
    }

    public static SQLiteDatabase openDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0) {
    }

    public static SQLiteDatabase openDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
        return s1 == null ? SQLiteDatabase.openDatabase(s, null, sQLiteDatabase$CursorFactory0, v, sQLiteDatabaseHook0, databaseErrorHandler0) : SQLiteDatabase.openDatabase(s, s1.toCharArray(), sQLiteDatabase$CursorFactory0, v, sQLiteDatabaseHook0, databaseErrorHandler0);
    }

    public static SQLiteDatabase openDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, int v) {
    }

    public static SQLiteDatabase openDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0) {
    }

    public static SQLiteDatabase openDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, int v, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
    }

    private void openDatabaseInternal(char[] arr_c, SQLiteDatabaseHook sQLiteDatabaseHook0) {

        class dji.thirdparty.ciphersql.database.SQLiteDatabase.2 implements Runnable {
            final byte[] val$keyMaterial;

            dji.thirdparty.ciphersql.database.SQLiteDatabase.2(SQLiteDatabase sQLiteDatabase0, byte[] arr_b) {
            }

            @Override
            public void run() {
            }
        }


        class dji.thirdparty.ciphersql.database.SQLiteDatabase.3 implements Runnable {
            final char[] val$password;

            dji.thirdparty.ciphersql.database.SQLiteDatabase.3(SQLiteDatabase sQLiteDatabase0, char[] arr_c) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static SQLiteDatabase openOrCreateDatabase(File file0, String s, CursorFactory sQLiteDatabase$CursorFactory0) {
        return SQLiteDatabase.openOrCreateDatabase(file0, s, sQLiteDatabase$CursorFactory0, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file0, String s, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0) {
        return SQLiteDatabase.openOrCreateDatabase(file0, s, sQLiteDatabase$CursorFactory0, sQLiteDatabaseHook0, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file0, String s, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0) {
        return SQLiteDatabase.openDatabase(s, s1, sQLiteDatabase$CursorFactory0, 0x10000000, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0) {
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, String s1, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0) {
        return SQLiteDatabase.openDatabase(s, arr_c, sQLiteDatabase$CursorFactory0, 0x10000000, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0) {
    }

    public static SQLiteDatabase openOrCreateDatabase(String s, char[] arr_c, CursorFactory sQLiteDatabase$CursorFactory0, SQLiteDatabaseHook sQLiteDatabaseHook0, DatabaseErrorHandler databaseErrorHandler0) {
    }

    public void purgeFromCompiledSqlCache(String s) {
    }

    public Cursor query(String s, String[] arr_s, String s1, String[] arr_s1, String s2, String s3, String s4) {
    }

    public Cursor query(String s, String[] arr_s, String s1, String[] arr_s1, String s2, String s3, String s4, String s5) {
    }

    public Cursor query(boolean z, String s, String[] arr_s, String s1, String[] arr_s1, String s2, String s3, String s4, String s5) {
    }

    public Cursor queryWithFactory(CursorFactory sQLiteDatabase$CursorFactory0, boolean z, String s, String[] arr_s, String s1, String[] arr_s1, String s2, String s3, String s4, String s5) {
    }

    public void rawExecSQL(String s) {
        SystemClock.uptimeMillis();
        this.lock();
        if(this.isOpen()) {
            try {
                this.native_rawExecSQL(s);
            }
            catch(SQLiteDatabaseCorruptException sQLiteDatabaseCorruptException0) {
                try {
                    this.onCorruption();
                    throw sQLiteDatabaseCorruptException0;
                }
                catch(Throwable throwable0) {
                    this.unlock();
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return;
        }
        throw new IllegalStateException("database not open");
    }

    public Cursor rawQuery(String s, Object[] arr_object) {
        Cursor cursor0;
        if(this.isOpen()) {
            long v = 0L;
            int v1 = -1;
            if(this.mSlowQueryThreshold != -1) {
                v = System.currentTimeMillis();
            }
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver0 = new SQLiteDirectCursorDriver(this, s, null);
            try {
                cursor0 = sQLiteDirectCursorDriver0.query(this.mFactory, arr_object);
            }
            catch(Throwable throwable0) {
                if(this.mSlowQueryThreshold != -1) {
                    long v2 = System.currentTimeMillis() - v;
                    if(v2 >= ((long)this.mSlowQueryThreshold)) {
                        Log.v("Database", "query (" + v2 + " ms): " + sQLiteDirectCursorDriver0.toString() + ", args are <redacted>, count is " + -1);
                    }
                }
                throw throwable0;
            }
            if(this.mSlowQueryThreshold != -1) {
                if(cursor0 != null) {
                    v1 = cursor0.getCount();
                }
                long v3 = System.currentTimeMillis() - v;
                if(v3 >= ((long)this.mSlowQueryThreshold)) {
                    Log.v("Database", "query (" + v3 + " ms): " + sQLiteDirectCursorDriver0.toString() + ", args are <redacted>, count is " + v1);
                }
            }
            return new CrossProcessCursorWrapper(cursor0);
        }
        throw new IllegalStateException("database not open");
    }

    public Cursor rawQuery(String s, String[] arr_s) {
    }

    public Cursor rawQuery(String s, String[] arr_s, int v, int v1) {
        Cursor cursor0 = (CursorWrapper)this.rawQueryWithFactory(null, s, arr_s, null);
        ((SQLiteCursor)((CursorWrapper)cursor0).getWrappedCursor()).setLoadStyle(v, v1);
        return cursor0;
    }

    public Cursor rawQueryWithFactory(CursorFactory sQLiteDatabase$CursorFactory0, String s, String[] arr_s, String s1) {
        Cursor cursor0;
        if(this.isOpen()) {
            long v = 0L;
            int v1 = -1;
            if(this.mSlowQueryThreshold != -1) {
                v = System.currentTimeMillis();
            }
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver0 = new SQLiteDirectCursorDriver(this, s, s1);
            if(sQLiteDatabase$CursorFactory0 == null) {
                try {
                    sQLiteDatabase$CursorFactory0 = this.mFactory;
                    cursor0 = sQLiteDirectCursorDriver0.query(sQLiteDatabase$CursorFactory0, arr_s);
                    goto label_16;
                }
                catch(Throwable throwable0) {
                    if(this.mSlowQueryThreshold != -1) {
                        long v2 = System.currentTimeMillis() - v;
                        if(v2 >= ((long)this.mSlowQueryThreshold)) {
                            Log.v("Database", "query (" + v2 + " ms): " + sQLiteDirectCursorDriver0.toString() + ", args are <redacted>, count is " + -1);
                        }
                    }
                    throw throwable0;
                }
            }
            cursor0 = sQLiteDirectCursorDriver0.query(sQLiteDatabase$CursorFactory0, arr_s);
        label_16:
            if(this.mSlowQueryThreshold != -1) {
                if(cursor0 != null) {
                    v1 = cursor0.getCount();
                }
                long v3 = System.currentTimeMillis() - v;
                if(v3 >= ((long)this.mSlowQueryThreshold)) {
                    Log.v("Database", "query (" + v3 + " ms): " + sQLiteDirectCursorDriver0.toString() + ", args are <redacted>, count is " + v1);
                }
            }
            return new CrossProcessCursorWrapper(cursor0);
        }
        throw new IllegalStateException("database not open");
    }

    private native void rekey(byte[] arg1) throws SQLException {
    }

    public static native int releaseMemory() {
    }

    void removeSQLiteClosable(SQLiteClosable sQLiteClosable0) {
        this.lock();
        try {
            this.mPrograms.remove(sQLiteClosable0);
        }
        catch(Throwable throwable0) {
            this.unlock();
            throw throwable0;
        }
        this.unlock();
    }

    public long replace(String s, String s1, ContentValues contentValues0) {
        try {
            return this.insertWithOnConflict(s, s1, contentValues0, 5);
        }
        catch(SQLException sQLException0) {
            Log.e("Database", "Error inserting <redacted values> into " + s, sQLException0);
            return -1L;
        }
    }

    public long replaceOrThrow(String s, String s1, ContentValues contentValues0) throws SQLException {
        return this.insertWithOnConflict(s, s1, contentValues0, 5);
    }

    public void resetCompiledSqlCache() {
    }

    void rowUpdated(String s, long v) {
    }

    public static native void setICURoot(String arg0) {
    }

    public void setLocale(Locale locale0) {
    }

    public void setLockingEnabled(boolean z) {
        this.mLockingEnabled = z;
    }

    public void setMaxSqlCacheSize(int v) {
    }

    public long setMaximumSize(long v) {
    }

    public void setPageSize(long v) {
    }

    public void setTransactionSuccessful() {
    }

    public void setVersion(int v) {
    }

    public int status(int v, boolean z) {
    }

    void unlock() {
    }

    private void unlockForced() {
    }

    public int update(String s, ContentValues contentValues0, String s1, String[] arr_s) {
    }

    public int updateWithOnConflict(String s, ContentValues contentValues0, String s1, String[] arr_s, int v) {
    }

    @Deprecated
    public boolean yieldIfContended() {
        return this.isOpen() ? this.yieldIfContendedHelper(false, -1L) : false;
    }

    private boolean yieldIfContendedHelper(boolean z, long v) {
    }

    public boolean yieldIfContendedSafely() {
    }

    public boolean yieldIfContendedSafely(long v) {
    }
}

