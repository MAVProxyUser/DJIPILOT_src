package dji.thirdparty.ciphersql.database;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import dji.thirdparty.ciphersql.Cursor;

public final class SqliteWrapper {
    private static final String SQLITE_EXCEPTION_DETAIL_MESSAGE;
    private static final String TAG;

    public static void checkSQLiteException(Context context0, SQLiteException sQLiteException0) {
    }

    public static int delete(Context context0, ContentResolver contentResolver0, Uri uri0, String s, String[] arr_s) {
    }

    public static Uri insert(Context context0, ContentResolver contentResolver0, Uri uri0, ContentValues contentValues0) {
    }

    private static boolean isLowMemory(SQLiteException sQLiteException0) {
        return sQLiteException0.getMessage().equals("unable to open database file");
    }

    public static Cursor query(Context context0, ContentResolver contentResolver0, Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
    }

    public static boolean requery(Context context0, android.database.Cursor cursor0) {
        try {
            return cursor0.requery();
        }
        catch(SQLiteException sQLiteException0) {
            Log.e("SqliteWrapper", "Catch a SQLiteException when requery: ", sQLiteException0);
            SqliteWrapper.checkSQLiteException(context0, sQLiteException0);
            return false;
        }
    }

    public static int update(Context context0, ContentResolver contentResolver0, Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
    }
}

