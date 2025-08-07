package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build.VERSION;
import android.view.inputmethod.InputContentInfo;

public final class InputContentInfoCompat {
    static final class InputContentInfoCompatApi25Impl implements InputContentInfoCompatImpl {
        final InputContentInfo aaZ;

        InputContentInfoCompatApi25Impl(Uri uri0, ClipDescription clipDescription0, Uri uri1) {
        }

        InputContentInfoCompatApi25Impl(Object object0) {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Uri getContentUri() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public ClipDescription getDescription() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Uri getLinkUri() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Object ip() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public void releasePermission() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public void requestPermission() {
        }
    }

    static final class InputContentInfoCompatBaseImpl implements InputContentInfoCompatImpl {
        private final Uri aba;
        private final ClipDescription abb;
        private final Uri abc;

        InputContentInfoCompatBaseImpl(Uri uri0, ClipDescription clipDescription0, Uri uri1) {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Uri getContentUri() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public ClipDescription getDescription() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Uri getLinkUri() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public Object ip() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public void releasePermission() {
        }

        @Override  // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        public void requestPermission() {
        }
    }

    interface InputContentInfoCompatImpl {
        Uri getContentUri();

        ClipDescription getDescription();

        Uri getLinkUri();

        Object ip();

        void releasePermission();

        void requestPermission();
    }

    private final InputContentInfoCompatImpl aaY;

    public InputContentInfoCompat(Uri uri0, ClipDescription clipDescription0, Uri uri1) {
        if(Build.VERSION.SDK_INT >= 25) {
            this.aaY = new InputContentInfoCompatApi25Impl(uri0, clipDescription0, uri1);
            return;
        }
        this.aaY = new InputContentInfoCompatBaseImpl(uri0, clipDescription0, uri1);
    }

    private InputContentInfoCompat(InputContentInfoCompatImpl inputContentInfoCompat$InputContentInfoCompatImpl0) {
        this.aaY = inputContentInfoCompat$InputContentInfoCompatImpl0;
    }

    public static InputContentInfoCompat Wwwwww(Object object0) {
    }

    public Object gD() {
    }

    public Uri getContentUri() {
        return this.aaY.getContentUri();
    }

    public ClipDescription getDescription() {
    }

    public Uri getLinkUri() {
    }

    public void releasePermission() {
    }

    public void requestPermission() {
    }
}

