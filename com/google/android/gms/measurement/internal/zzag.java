package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class zzag {
    private static Set zza(SQLiteDatabase sQLiteDatabase0, String s) {
        Set set0 = new HashSet();
        Cursor cursor0 = sQLiteDatabase0.rawQuery("SELECT * FROM " + s + " LIMIT 0", null);
        try {
            Collections.addAll(set0, cursor0.getColumnNames());
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
        return set0;
    }

    static void zza(zzfj zzfj0, SQLiteDatabase sQLiteDatabase0) {
    }

    static void zza(zzfj zzfj0, SQLiteDatabase sQLiteDatabase0, String s, String s1, String s2, String[] arr_s) throws SQLiteException {
    }

    private static boolean zza(zzfj zzfj0, SQLiteDatabase sQLiteDatabase0, String s) {
    }
}

