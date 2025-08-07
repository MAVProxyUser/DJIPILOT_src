package com.facebook.stetho.inspector.database;

import android.database.sqlite.SQLiteDatabase;

public abstract class SQLiteDatabaseCompat {
    static class HoneycombImpl extends SQLiteDatabaseCompat {
        private HoneycombImpl() {
        }

        HoneycombImpl(com.facebook.stetho.inspector.database.SQLiteDatabaseCompat.1 sQLiteDatabaseCompat$10) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public void enableFeatures(int v, SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public int provideOpenFlags(int v) {
        }
    }

    static class JellyBeanAndBeyondImpl extends SQLiteDatabaseCompat {
        private JellyBeanAndBeyondImpl() {
        }

        JellyBeanAndBeyondImpl(com.facebook.stetho.inspector.database.SQLiteDatabaseCompat.1 sQLiteDatabaseCompat$10) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public void enableFeatures(int v, SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public int provideOpenFlags(int v) {
            return (v & 1) == 0 ? 0 : 0x20000000;
        }
    }

    static class NoopImpl extends SQLiteDatabaseCompat {
        private NoopImpl() {
        }

        NoopImpl(com.facebook.stetho.inspector.database.SQLiteDatabaseCompat.1 sQLiteDatabaseCompat$10) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public void enableFeatures(int v, SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // com.facebook.stetho.inspector.database.SQLiteDatabaseCompat
        public int provideOpenFlags(int v) {
        }
    }

    public @interface SQLiteOpenOptions {
    }

    public static final int ENABLE_FOREIGN_KEY_CONSTRAINTS;
    public static final int ENABLE_WRITE_AHEAD_LOGGING;
    private static final SQLiteDatabaseCompat sInstance;

    static {
    }

    public abstract void enableFeatures(int arg1, SQLiteDatabase arg2);

    public static SQLiteDatabaseCompat getInstance() {
    }

    public abstract int provideOpenFlags(int arg1);

    class com.facebook.stetho.inspector.database.SQLiteDatabaseCompat.1 {
    }

}

