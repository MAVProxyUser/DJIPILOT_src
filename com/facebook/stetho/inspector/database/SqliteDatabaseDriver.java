package com.facebook.stetho.inspector.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler;
import com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse;
import com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SqliteDatabaseDriver extends DatabaseDriver2 {
    static class SqliteDatabaseDescriptor implements DatabaseDescriptor {
        public final File file;

        public SqliteDatabaseDescriptor(File file0) {
        }

        @Override  // com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor
        public String name() {
        }
    }

    private static final String[] UNINTERESTING_FILENAME_SUFFIXES;
    private final DatabaseConnectionProvider mDatabaseConnectionProvider;
    private final DatabaseFilesProvider mDatabaseFilesProvider;

    static {
    }

    public SqliteDatabaseDriver(Context context0) {
    }

    public SqliteDatabaseDriver(Context context0, DatabaseFilesProvider databaseFilesProvider0) {
    }

    public SqliteDatabaseDriver(Context context0, DatabaseFilesProvider databaseFilesProvider0, DatabaseConnectionProvider databaseConnectionProvider0) {
        super(context0);
        this.mDatabaseFilesProvider = databaseFilesProvider0;
        this.mDatabaseConnectionProvider = databaseConnectionProvider0;
    }

    private Object executeInsert(SQLiteDatabase sQLiteDatabase0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) {
    }

    private Object executeRawQuery(SQLiteDatabase sQLiteDatabase0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) {
        sQLiteDatabase0.execSQL(s);
        return baseDatabaseDriver$ExecuteResultHandler0.handleRawQuery();
    }

    public ExecuteSQLResponse executeSQL(SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public ExecuteSQLResponse executeSQL(Object object0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
    }

    private Object executeSelect(SQLiteDatabase sQLiteDatabase0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) {
    }

    private Object executeUpdateDelete(SQLiteDatabase sQLiteDatabase0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getDatabaseNames() {
        List list0 = new ArrayList();
        List list1 = this.mDatabaseFilesProvider.getDatabaseFiles();
        Collections.sort(list1);
        for(Object object0: SqliteDatabaseDriver.tidyDatabaseList(list1)) {
            ((ArrayList)list0).add(new SqliteDatabaseDescriptor(((File)object0)));
        }
        return list0;
    }

    private static String getFirstWord(String s) {
    }

    public List getTableNames(SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor0) throws SQLiteException {
        List list0;
        Cursor cursor0;
        SQLiteDatabase sQLiteDatabase0 = this.openDatabase(sqliteDatabaseDriver$SqliteDatabaseDescriptor0);
        try {
            cursor0 = sQLiteDatabase0.rawQuery("SELECT name FROM sqlite_master WHERE type IN (?, ?)", new String[]{"table", "view"});
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.close();
            throw throwable0;
        }
        try {
            list0 = new ArrayList();
            while(true) {
                if(!cursor0.moveToNext()) {
                    goto label_10;
                }
                list0.add(cursor0.getString(0));
            }
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            throw throwable1;
        label_10:
            cursor0.close();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.close();
            throw throwable0;
        }
        sQLiteDatabase0.close();
        return list0;
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getTableNames(Object object0) {
    }

    private SQLiteDatabase openDatabase(SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor0) throws SQLiteException {
    }

    private static String removeSuffix(String s, String[] arr_s) {
    }

    static List tidyDatabaseList(List list0) {
    }
}

