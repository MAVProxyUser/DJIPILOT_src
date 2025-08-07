package dji.thirdparty.ciphersql;

import android.util.Log;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;

public final class DefaultDatabaseErrorHandler implements DatabaseErrorHandler {
    private final String TAG;

    private void deleteDatabaseFile(String s) {
    }

    @Override  // dji.thirdparty.ciphersql.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase0) {
        Log.e(this.TAG, "Corruption reported by sqlite on database, deleting: " + sQLiteDatabase0.getPath());
        if(sQLiteDatabase0.isOpen()) {
            Log.e(this.TAG, "Database object for corrupted database is already open, closing");
            try {
                sQLiteDatabase0.close();
            }
            catch(Exception exception0) {
                Log.e(this.TAG, "Exception closing Database object for corrupted database, ignored", exception0);
            }
        }
        this.deleteDatabaseFile(sQLiteDatabase0.getPath());
    }
}

