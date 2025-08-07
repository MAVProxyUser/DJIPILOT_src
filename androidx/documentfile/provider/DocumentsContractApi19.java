package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

class DocumentsContractApi19 {
    private static final int FLAG_VIRTUAL_DOCUMENT;
    private static final String TAG;

    public static boolean Wwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        if(context0.checkCallingOrSelfUriPermission(uri0, 2) != 0) {
            return false;
        }
        String s = DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0);
        int v = DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0, "flags", 0);
        if(TextUtils.isEmpty(s)) {
            return false;
        }
        if((v & 4) != 0) {
            return true;
        }
        return ("vnd.android.document/directory".equals(s)) && (v & 8) != 0 ? true : !TextUtils.isEmpty(s) && (v & 2) != 0;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        return DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0, "_size", 0L);
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        String s = DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0);
        return "vnd.android.document/directory".equals(s) ? null : s;
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        return DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0, "_display_name", null);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, int v) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, long v) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String s1) {
    }

    private static void closeQuietly(AutoCloseable autoCloseable0) {
    }
}

