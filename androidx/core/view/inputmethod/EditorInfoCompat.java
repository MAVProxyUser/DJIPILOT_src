package androidx.core.view.inputmethod;

import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

public final class EditorInfoCompat {
    private static final String[] EMPTY_STRING_ARRAY;
    public static final int IME_FLAG_FORCE_ASCII;
    public static final int IME_FLAG_NO_PERSONALIZED_LEARNING;
    private static final String aaH;
    private static final String aaI;

    static {
        EditorInfoCompat.EMPTY_STRING_ARRAY = new String[0];
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorInfo editorInfo0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorInfo editorInfo0, String[] arr_s) {
        if(Build.VERSION.SDK_INT >= 25) {
            editorInfo0.contentMimeTypes = arr_s;
            return;
        }
        if(editorInfo0.extras == null) {
            editorInfo0.extras = new Bundle();
        }
        editorInfo0.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", arr_s);
        editorInfo0.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", arr_s);
    }

    public static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorInfo editorInfo0) {
        if(Build.VERSION.SDK_INT >= 25) {
            return editorInfo0.contentMimeTypes == null ? EditorInfoCompat.EMPTY_STRING_ARRAY : editorInfo0.contentMimeTypes;
        }
        if(editorInfo0.extras == null) {
            return EditorInfoCompat.EMPTY_STRING_ARRAY;
        }
        String[] arr_s = editorInfo0.extras.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if(arr_s == null) {
            arr_s = editorInfo0.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        }
        return arr_s == null ? EditorInfoCompat.EMPTY_STRING_ARRAY : arr_s;
    }
}

