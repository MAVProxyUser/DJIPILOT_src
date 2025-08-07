package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;

final class SchemaManager..Lambda.1 implements Migration {
    private static final SchemaManager..Lambda.1 instance;

    static {
        SchemaManager..Lambda.1.instance = new SchemaManager..Lambda.1();
    }

    public static Migration lambdaFactory$() {
        return SchemaManager..Lambda.1.instance;
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager$Migration
    public void upgrade(SQLiteDatabase sQLiteDatabase0) {
    }
}

