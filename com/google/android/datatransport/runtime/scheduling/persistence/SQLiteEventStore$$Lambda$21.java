package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;

final class SQLiteEventStore..Lambda.21 implements Function {
    private static final SQLiteEventStore..Lambda.21 instance;

    static {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore$Function
    public Object apply(Object object0) {
        return Boolean.valueOf(((Cursor)object0).moveToNext());
    }

    public static Function lambdaFactory$() {
    }
}

