package dji.thirdparty.ciphersql.database;

public abstract class SQLiteProgram extends SQLiteClosable {
    private static final String TAG;
    boolean mClosed;
    private SQLiteCompiledSql mCompiledSql;
    protected SQLiteDatabase mDatabase;
    final String mSql;
    protected long nHandle;
    protected long nStatement;

    SQLiteProgram(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    public void bindBlob(int v, byte[] arr_b) {
        if(arr_b != null) {
            if(!this.mClosed) {
                if(this.mDatabase.isOpen()) {
                    this.acquireReference();
                    try {
                        this.native_bind_blob(v, arr_b);
                    }
                    catch(Throwable throwable0) {
                        this.releaseReference();
                        throw throwable0;
                    }
                    this.releaseReference();
                    return;
                }
                throw new IllegalStateException("database " + this.mDatabase.getPath() + " already closed");
            }
            throw new IllegalStateException("program already closed");
        }
        throw new IllegalArgumentException("the bind value at index " + v + " is null");
    }

    public void bindDouble(int v, double f) {
    }

    public void bindLong(int v, long v1) {
    }

    public void bindNull(int v) {
        if(!this.mClosed) {
            if(this.mDatabase.isOpen()) {
                this.acquireReference();
                try {
                    this.native_bind_null(v);
                }
                catch(Throwable throwable0) {
                    this.releaseReference();
                    throw throwable0;
                }
                this.releaseReference();
                return;
            }
            throw new IllegalStateException("database " + this.mDatabase.getPath() + " already closed");
        }
        throw new IllegalStateException("program already closed");
    }

    public void bindString(int v, String s) {
    }

    public void clearBindings() {
    }

    public void close() {
        if(this.mClosed) {
            return;
        }
        if(!this.mDatabase.isOpen()) {
            return;
        }
        this.mDatabase.lock();
        try {
            this.releaseReference();
        }
        catch(Throwable throwable0) {
            this.mDatabase.unlock();
            throw throwable0;
        }
        this.mDatabase.unlock();
        this.mClosed = true;
    }

    protected void compile(String s, boolean z) {
    }

    String getSqlString() {
    }

    public final long getUniqueId() {
    }

    protected final native void native_bind_blob(int arg1, byte[] arg2) {
    }

    protected final native void native_bind_double(int arg1, double arg2) {
    }

    protected final native void native_bind_long(int arg1, long arg2) {
    }

    protected final native void native_bind_null(int arg1) {
    }

    protected final native void native_bind_string(int arg1, String arg2) {
    }

    private final native void native_clear_bindings() {
    }

    @Deprecated
    protected final native void native_compile(String arg1) {
    }

    protected final native void native_finalize() {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteClosable
    protected void onAllReferencesReleased() {
    }

    @Override  // dji.thirdparty.ciphersql.database.SQLiteClosable
    protected void onAllReferencesReleasedFromContainer() {
    }

    private void releaseCompiledSqlIfNotInCache() {
    }
}

