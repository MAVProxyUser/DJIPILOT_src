package com.facebook.stetho.inspector.database;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.File;

public class DefaultDatabaseConnectionProvider implements DatabaseConnectionProvider {
    protected int determineOpenOptions(File file0) {
        return new File(file0.getParent(), file0.getName() + "-wal").exists() ? 1 : 0;
    }

    @Override  // com.facebook.stetho.inspector.database.DatabaseConnectionProvider
    public SQLiteDatabase openDatabase(File file0) throws SQLiteException {
    }

    protected SQLiteDatabase performOpen(File file0, int v) {
        SQLiteDatabaseCompat sQLiteDatabaseCompat0 = SQLiteDatabaseCompat.getInstance();
        int v1 = sQLiteDatabaseCompat0.provideOpenFlags(v);
        SQLiteDatabase sQLiteDatabase0 = SQLiteDatabase.openDatabase(file0.getAbsolutePath(), null, v1);
        sQLiteDatabaseCompat0.enableFeatures(v, sQLiteDatabase0);
        return sQLiteDatabase0;
    }
}

