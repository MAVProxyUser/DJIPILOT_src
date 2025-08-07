package com.dji.industry.pilot.data.cache.dao;

import android.database.sqlite.SQLiteDatabase;
import com.dji.industry.pandora.logger.LogUtil;
import java.lang.ref.WeakReference;
import java.util.List;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.internal.DaoConfig;

public final class MigrationHelper {
    public interface ReCreateAllTableListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database arg1, boolean arg2);
    }

    public static boolean DEBUG;
    private static String TAG;
    private static final String cFT;
    private static final String cFU;
    private static WeakReference cFV;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, Class[] arr_class) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z, Class[] arr_class) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, Class[] arr_class) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
        if(class0 != Integer.class && class0 != Integer.TYPE) {
            if(class0 != Long.class && class0 != Long.TYPE) {
                if(class0 == String.class) {
                    return " TEXT ";
                }
                if(class0 != Boolean.class && class0 != Boolean.TYPE) {
                    return class0 == Double.class || class0 == Float.class || class0 == Double.TYPE || class0 == Float.TYPE ? " REAL DEFAULT " + s : " TEXT";
                }
                return " INTEGER DEFAULT " + s;
            }
            return " Long DEFAULT " + s;
        }
        return " INTEGER DEFAULT " + s;
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoConfig daoConfig0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0, ReCreateAllTableListener migrationHelper$ReCreateAllTableListener0, Class[] arr_class) {
        MigrationHelper.cFV = new WeakReference(migrationHelper$ReCreateAllTableListener0);
        MigrationHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sQLiteDatabase0, arr_class);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0, Class[] arr_class) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, ReCreateAllTableListener migrationHelper$ReCreateAllTableListener0, Class[] arr_class) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, String s, boolean z, Class[] arr_class) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z, Class[] arr_class) {
        MigrationHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(database0, "dropTable", z, arr_class);
        MigrationHelper.eq("【Drop all table by reflect】");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, Class[] arr_class) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Database database0, boolean z, String s) {
    }

    private static String ep(String s) {
    }

    private static void eq(String s) {
        if(MigrationHelper.DEBUG) {
            LogUtil.d(MigrationHelper.TAG, s);
        }
    }
}

