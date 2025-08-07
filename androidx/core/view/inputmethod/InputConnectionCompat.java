package androidx.core.view.inputmethod;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class InputConnectionCompat {
    public interface OnCommitContentListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputContentInfoCompat arg1, int arg2, Bundle arg3);
    }

    public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION;
    private static final String aaJ;
    private static final String aaK;
    private static final String aaL;
    private static final String aaM;
    private static final String aaN;
    private static final String aaO;
    private static final String aaP;
    private static final String aaQ;
    private static final String aaR;
    private static final String aaS;
    private static final String aaT;
    private static final String aaU;
    private static final String aaV;
    private static final String aaW;

    public static InputConnection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputConnection inputConnection0, EditorInfo editorInfo0, OnCommitContentListener inputConnectionCompat$OnCommitContentListener0) {

        class androidx.core.view.inputmethod.InputConnectionCompat.1 extends InputConnectionWrapper {
            final OnCommitContentListener aaX;

            androidx.core.view.inputmethod.InputConnectionCompat.1(InputConnection inputConnection0, boolean z, OnCommitContentListener inputConnectionCompat$OnCommitContentListener0) {
            }

            @Override  // android.view.inputmethod.InputConnectionWrapper
            public boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
            }
        }


        class androidx.core.view.inputmethod.InputConnectionCompat.2 extends InputConnectionWrapper {
            final OnCommitContentListener aaX;

            androidx.core.view.inputmethod.InputConnectionCompat.2(InputConnection inputConnection0, boolean z, OnCommitContentListener inputConnectionCompat$OnCommitContentListener0) {
                this.aaX = inputConnectionCompat$OnCommitContentListener0;
                super(inputConnection0, z);
            }

            @Override  // android.view.inputmethod.InputConnectionWrapper
            public boolean performPrivateCommand(String s, Bundle bundle0) {
            }
        }

    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputConnection inputConnection0, EditorInfo editorInfo0, InputContentInfoCompat inputContentInfoCompat0, int v, Bundle bundle0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, OnCommitContentListener inputConnectionCompat$OnCommitContentListener0) {
    }
}

