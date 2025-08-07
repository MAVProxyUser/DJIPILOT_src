package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;

final class SchemaManager..Lambda.2 implements Migration {
    private static final SchemaManager..Lambda.2 instance;

    static {
    }

    public static Migration lambdaFactory$() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager$Migration
    public void upgrade(SQLiteDatabase sQLiteDatabase0) {
        SchemaManager.lambda$static$1(sQLiteDatabase0);
    }
}

