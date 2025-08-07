package com.dji.industry.pilot.missionflight.utils.kml;

import android.content.Context;
import androidx.documentfile.provider.DocumentFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class DocumentsUtils {
    private static final String TAG;
    public static final int fLF;
    private static List fLG;

    static {
    }

    public static boolean Kkkkk(File file0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    private static String[] Uuuuuuuu(Context context0) {
    }

    public static OutputStream Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static InputStream Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        try {
            if((DocumentsUtils.Kkkkk(file0)) || !DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, context0)) {
                return new FileInputStream(file0);
            }
            DocumentFile documentFile0 = DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, false, context0);
            if(documentFile0 != null && (documentFile0.canWrite())) {
                return context0.getContentResolver().openInputStream(documentFile0.getUri());
            }
        }
        catch(FileNotFoundException fileNotFoundException0) {
            fileNotFoundException0.printStackTrace();
        }
        return null;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        boolean z = file0.mkdirs();
        if(!z && (DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, context0))) {
            DocumentFile documentFile0 = DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, true, context0);
            return documentFile0 != null && (documentFile0.canWrite());
        }
        return z;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Context context0) {
        return DocumentsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, context0) != null;
    }

    public static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, boolean z, Context context0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Context context0) {
    }

    public static void bsj() {
    }
}

