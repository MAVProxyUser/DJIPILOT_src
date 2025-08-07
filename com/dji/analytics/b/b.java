package com.dji.analytics.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.dji.analytics.DJIA;
import java.util.Arrays;

class b extends SQLiteOpenHelper {
    private final String a;
    private final String b;
    private final String c;

    b(Context context0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ContentValues contentValues0, String s1, String[] arr_s) {
        SQLiteDatabase sQLiteDatabase0 = this.getWritableDatabase();
        try {
            sQLiteDatabase0.update(s, contentValues0, s1, arr_s);
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "update from  " + s1 + " " + Arrays.toString(arr_s) + " into " + s + " " + contentValues0.toString());
                return true;
            }
        }
        catch(SQLException sQLException0) {
            if(DJIA.bPC) {
                DJIA.bPD.b(DJIA.LOG_TAG, "Error in delete data " + sQLException0);
            }
            return false;
        }
        return true;
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, ContentValues contentValues0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String[] arr_s) {
        SQLiteDatabase sQLiteDatabase0 = this.getWritableDatabase();
        try {
            sQLiteDatabase0.delete(s, s1, arr_s);
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "delete from  " + s1 + " " + Arrays.toString(arr_s) + " into " + s);
                return true;
            }
        }
        catch(SQLException sQLException0) {
            if(DJIA.bPC) {
                DJIA.bPD.b(DJIA.LOG_TAG, "Error in delete data " + sQLException0);
            }
            return false;
        }
        return true;
    }

    Cursor aH(String s) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

