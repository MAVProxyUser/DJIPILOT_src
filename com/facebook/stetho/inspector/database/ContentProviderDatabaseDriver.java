package com.facebook.stetho.inspector.database;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler;
import com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse;
import com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.util.List;

public class ContentProviderDatabaseDriver extends DatabaseDriver2 {
    static class ContentProviderDatabaseDescriptor implements DatabaseDescriptor {
        @Override  // com.facebook.stetho.inspector.protocol.module.DatabaseDescriptor
        public String name() {
        }
    }

    private final ContentProviderSchema[] mContentProviderSchemas;
    private List mTableNames;
    private static final String sDatabaseName;

    public ContentProviderDatabaseDriver(Context context0, ContentProviderSchema[] arr_contentProviderSchema) {
    }

    public ExecuteSQLResponse executeSQL(ContentProviderDatabaseDescriptor contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public ExecuteSQLResponse executeSQL(Object object0, String s, ExecuteResultHandler baseDatabaseDriver$ExecuteResultHandler0) throws SQLiteException {
    }

    private String fetchTableName(String s) {
        for(Object object0: this.mTableNames) {
            String s1 = (String)object0;
            if(!s.contains(s1)) {
                continue;
            }
            return s1;
        }
        return "";
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getDatabaseNames() {
    }

    public List getTableNames(ContentProviderDatabaseDescriptor contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor0) {
    }

    @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver
    public List getTableNames(Object object0) {
        return this.getTableNames(((ContentProviderDatabaseDescriptor)object0));
    }
}

