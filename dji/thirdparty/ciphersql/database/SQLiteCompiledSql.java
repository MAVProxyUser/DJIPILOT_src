package dji.thirdparty.ciphersql.database;

import android.util.Log;

class SQLiteCompiledSql {
    private static final String TAG;
    SQLiteDatabase mDatabase;
    private boolean mInUse;
    private String mSqlStmt;
    private Throwable mStackTrace;
    long nHandle;
    long nStatement;

    SQLiteCompiledSql(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    boolean acquire() {
    }

    private void compile(String s, boolean z) {
    }

    @Override
    protected void finalize() throws Throwable {
        if(this.nStatement == 0L) {
            super.finalize();
            return;
        }
        if(SQLiteDebug.DEBUG_ACTIVE_CURSOR_FINALIZATION) {
            try {
                Log.v("SQLiteCompiledSql", "** warning ** Finalized DbObj (id#" + this.nStatement + ")");
            label_5:
                int v = this.mSqlStmt.length();
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("Releasing statement in a finalizer. Please ensure that you explicitly call close() on your cursor: ");
                String s = this.mSqlStmt;
                if(v > 100) {
                    v = 100;
                }
                stringBuilder0.append(s.substring(0, v));
                Log.w("SQLiteCompiledSql", stringBuilder0.toString(), this.mStackTrace);
                this.releaseSqlStatement();
                goto label_18;
            }
            catch(Throwable throwable0) {
                super.finalize();
                throw throwable0;
            }
        }
        goto label_5;
    label_18:
        super.finalize();
    }

    private final native void native_compile(String arg1) {
    }

    private final native void native_finalize() {
    }

    void release() {
    }

    void releaseSqlStatement() {
    }
}

