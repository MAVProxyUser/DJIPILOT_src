package com.dji.industry.pilot.data.repository.object;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.dji.industry.pilot.domain.model.media.AlbumSettings;
import java.util.ArrayList;

public class CustomAlbumsHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME;
    private static final int DATABASE_VERSION;
    private static final String cSk;
    private static final String cSl;
    private static final String cSm;
    private static final String cSn;
    private static final String cSo;
    private static final String cSp;
    private static final String cSq;
    private static final String cSr;
    private static CustomAlbumsHelper cSs;

    private CustomAlbumsHelper(Context context0) {
    }

    void Kkkkkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    void Kkkkkkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    void O0(String s, String s1) {
    }

    void Wwwwwwwwwwwwwwww(String s, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0) {
        sQLiteDatabase0.execSQL("CREATE TABLE albums(path TEXT,excluded INTEGER,pinned INTEGER,cover_path TEXT, sorting_mode INTEGER, sort_ascending INTEGER, sorting_order TEXT)");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    public ArrayList ain() {
    }

    public ArrayList aio() {
    }

    AlbumSettings fi(String s) {
    }

    public void fj(String s) {
    }

    public void fk(String s) {
    }

    public String fl(String s) {
    }

    public static CustomAlbumsHelper getInstance(Context context0) {
        if(CustomAlbumsHelper.cSs == null) {
            Class class0 = CustomAlbumsHelper.class;
            synchronized(class0) {
                if(CustomAlbumsHelper.cSs == null) {
                    CustomAlbumsHelper.cSs = new CustomAlbumsHelper(context0);
                }
                return CustomAlbumsHelper.cSs;
            }
        }
        return CustomAlbumsHelper.cSs;
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

