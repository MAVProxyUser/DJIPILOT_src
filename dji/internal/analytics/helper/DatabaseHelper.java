package dji.internal.analytics.helper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;

public final class DatabaseHelper extends SQLiteOpenHelper {
    private static final String CREATE_EVENT_TABLE;
    private final int MINIMUM_DATABASE_LIMIT;
    private static final int VERSION;
    private final File databaseFile;

    public DatabaseHelper(Context context0, String s) {
    }

    public boolean belowMemThreshold() {
    }

    public void deleteDatabase() {
    }

    public long getDatabaseFileSize() {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

