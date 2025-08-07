package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build.VERSION;
import java.util.List;

final class SchemaManager extends SQLiteOpenHelper {
    public interface Migration {
        void upgrade(SQLiteDatabase arg1);
    }

    private static final String CREATE_CONTEXTS_SQL_V1;
    private static final String CREATE_CONTEXT_BACKEND_PRIORITY_INDEX_V1;
    private static final String CREATE_EVENTS_SQL_V1;
    private static final String CREATE_EVENT_BACKEND_INDEX_V1;
    private static final String CREATE_EVENT_METADATA_SQL_V1;
    private static final String CREATE_PAYLOADS_TABLE_V4;
    static final String DB_NAME;
    private static final String DROP_CONTEXTS_SQL;
    private static final String DROP_EVENTS_SQL;
    private static final String DROP_EVENT_METADATA_SQL;
    private static final String DROP_PAYLOADS_SQL;
    private static final List INCREMENTAL_MIGRATIONS;
    private static final Migration MIGRATE_TO_V1;
    private static final Migration MIGRATE_TO_V2;
    private static final Migration MIGRATE_TO_V3;
    private static final Migration MIGRATE_TO_V4;
    static int SCHEMA_VERSION;
    private boolean configured;
    private final int schemaVersion;

    static {
    }

    SchemaManager(Context context0, String s, int v) {
    }

    private void ensureConfigured(SQLiteDatabase sQLiteDatabase0) {
    }

    static void lambda$static$0(SQLiteDatabase sQLiteDatabase0) {
    }

    static void lambda$static$1(SQLiteDatabase sQLiteDatabase0) {
        sQLiteDatabase0.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase0.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase0.execSQL("DROP INDEX contexts_backend_priority");
    }

    static void lambda$static$2(SQLiteDatabase sQLiteDatabase0) {
    }

    static void lambda$static$3(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase0) {
        this.configured = true;
        sQLiteDatabase0.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        if(Build.VERSION.SDK_INT >= 16) {
            sQLiteDatabase0.setForeignKeyConstraintsEnabled(true);
        }
    }

    private void onCreate(SQLiteDatabase sQLiteDatabase0, int v) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        this.ensureConfigured(sQLiteDatabase0);
        this.upgrade(sQLiteDatabase0, v, v1);
    }

    private void upgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

