package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;

final class SchemaManager..Lambda.3 implements Migration {
    private static final SchemaManager..Lambda.3 instance;

    static {
        SchemaManager..Lambda.3.instance = new SchemaManager..Lambda.3();
    }

    public static Migration lambdaFactory$() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager$Migration
    public void upgrade(SQLiteDatabase sQLiteDatabase0) {
        SchemaManager.lambda$static$2(sQLiteDatabase0);
    }
}

