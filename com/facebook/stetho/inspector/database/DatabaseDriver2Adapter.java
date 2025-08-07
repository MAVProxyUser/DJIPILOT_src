package com.facebook.stetho.inspector.database;

import android.database.sqlite.SQLiteException;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler;
import com.facebook.stetho.inspector.protocol.module.Database.DatabaseDriver;
import com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse;
import com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.util.List;

public class DatabaseDriver2Adapter extends DatabaseDriver2 {
    static class StringDatabaseDescriptor implements DatabaseDescriptor {
        public final String name;

        public StringDatabaseDescriptor(String s) {
        }

        @Override  // com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor
        public String name() {
            return this.name;
        }
    }

    private final DatabaseDriver mLegacy;

    public DatabaseDriver2Adapter(DatabaseDriver database$DatabaseDriver0) {
        super(database$DatabaseDriver0.getContext());
        this.mLegacy = database$DatabaseDriver0;
    }

    public ExecuteSQLResponse executeSQL(StringDatabaseDescriptor databaseDriver2Adapter$StringDatabaseDescriptor0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
        return this.mLegacy.executeSQL(databaseDriver2Adapter$StringDatabaseDescriptor0.name, s, baseDatabaseDriver$ExecuteResultHandler0);
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public ExecuteSQLResponse executeSQL(Object object0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getDatabaseNames() {
    }

    public List getTableNames(StringDatabaseDescriptor databaseDriver2Adapter$StringDatabaseDescriptor0) {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getTableNames(Object object0) {
        return this.getTableNames(((StringDatabaseDescriptor)object0));
    }
}

