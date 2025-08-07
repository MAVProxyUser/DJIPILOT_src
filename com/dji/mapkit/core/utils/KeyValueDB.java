package com.dji.mapkit.core.utils;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class KeyValueDB extends SQLiteOpenHelper {
    private static String DATABASE_NAME;
    private static int DATABASE_VERSION;
    private static final String KEY;
    private static final String TAG;
    private static final String VALUE;
    private static Context bmm;
    private static KeyValueDB gWC;
    private static String gWD;
    private static final String gWE;
    private static final String gWF;

    static {
    }

    private KeyValueDB(Context context0) {
    }

    public static long Uuuuuuuu(long v) {
    }

    public static String Wwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
        SQLiteDatabase sQLiteDatabase0;
        String s2;
        Class class0 = KeyValueDB.class;
        synchronized(class0) {
            Log.i(KeyValueDB.TAG, KeyValueDB.getState());
            s2 = DatabaseUtils.sqlEscapeString(s);
            Log.v(KeyValueDB.TAG, "getting cache: " + s2);
            sQLiteDatabase0 = KeyValueDB.bn(context0).getReadableDatabase();
        }
        if(sQLiteDatabase0 != null) {
            Cursor cursor0 = null;
            try {
                cursor0 = sQLiteDatabase0.query(KeyValueDB.gWD, new String[]{"VALUE"}, "KEY=?", new String[]{s2}, null, null, null);
                goto label_15;
            }
            catch(SQLiteException sQLiteException0) {
            }
            catch(Throwable throwable0) {
                throw throwable0;
            }
            try {
                KeyValueDB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteException0, sQLiteDatabase0);
                KeyValueDB.Wwwwwwwwwwwwwwwww(context0, s2, s1);
            label_15:
                if(cursor0 != null) {
                    if(cursor0.moveToNext()) {
                        s1 = cursor0.getString(cursor0.getColumnIndex("VALUE"));
                    }
                    Log.v(KeyValueDB.TAG, "get cache size:" + s1.length());
                    cursor0.close();
                }
                sQLiteDatabase0.close();
                return s1;
            }
            catch(Throwable throwable0) {
            }
            throw throwable0;
        }
        return s1;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, Boolean boolean0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Boolean boolean0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v, long v1) {
        return "DELETE FROM " + s + " WHERE " + "KEY" + " IN (SELECT " + "KEY" + " FROM " + "_cache" + " ORDER BY " + "KEY_CREATED_AT" + " ASC LIMIT " + (v - v1) + ");";
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, SQLiteDatabase sQLiteDatabase0) {
    }

    private static KeyValueDB bn(Context context0) {
    }

    public static String get(String s, String s1) {
    }

    private static String getState() {
        return "State: _cache on _app @ " + KeyValueDB.DATABASE_VERSION;
    }

    public static void init(Context context0) {
    }

    private static String nb(String s) {
    }

    private static void nc(String s) {
        KeyValueDB.DATABASE_NAME = s;
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    private static void setTableName(String s) {
        KeyValueDB.gWD = s;
    }

    private static void yv(int v) {
    }
}

