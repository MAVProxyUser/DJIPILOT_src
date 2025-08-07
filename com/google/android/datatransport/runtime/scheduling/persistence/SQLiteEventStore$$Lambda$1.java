package com.google.android.datatransport.runtime.scheduling.persistence;

final class SQLiteEventStore..Lambda.1 implements Producer {
    private final SchemaManager arg$1;

    private SQLiteEventStore..Lambda.1(SchemaManager schemaManager0) {
    }

    public static Producer lambdaFactory$(SchemaManager schemaManager0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore$Producer
    public Object produce() {
        return this.arg$1.getWritableDatabase();
    }
}

