package org.greenrobot.greendao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.greenrobot.greendao.database.Database;

public class DbUtils {
    public static int copyAllBytes(InputStream inputStream0, OutputStream outputStream0) throws IOException {
        byte[] arr_b = new byte[0x1000];
        int v;
        for(v = 0; true; v += v1) {
            int v1 = inputStream0.read(arr_b);
            if(v1 == -1) {
                return v;
            }
            outputStream0.write(arr_b, 0, v1);
        }
        return v;
    }

    public static int executeSqlScript(Context context0, Database database0, String s) throws IOException {
    }

    public static int executeSqlScript(Context context0, Database database0, String s, boolean z) throws IOException {
    }

    public static int executeSqlStatements(Database database0, String[] arr_s) {
    }

    public static int executeSqlStatementsInTx(Database database0, String[] arr_s) {
    }

    public static void logTableDump(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    public static byte[] readAllBytes(InputStream inputStream0) throws IOException {
    }

    public static byte[] readAsset(Context context0, String s) throws IOException {
        byte[] arr_b;
        InputStream inputStream0 = context0.getResources().getAssets().open(s);
        try {
            arr_b = DbUtils.readAllBytes(inputStream0);
        }
        catch(Throwable throwable0) {
            inputStream0.close();
            throw throwable0;
        }
        inputStream0.close();
        return arr_b;
    }

    public static void vacuum(Database database0) {
    }
}

