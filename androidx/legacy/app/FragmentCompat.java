package androidx.legacy.app;

import android.app.Fragment;
import android.os.Handler;
import android.os.Looper;

public class FragmentCompat {
    static class FragmentCompatApi15Impl extends FragmentCompatBaseImpl {
        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatBaseImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
            fragment0.setUserVisibleHint(z);
        }
    }

    static class FragmentCompatApi23Impl extends FragmentCompatApi15Impl {
        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatBaseImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String[] arr_s, int v) {
        }

        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatBaseImpl
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String s) {
        }
    }

    static class FragmentCompatApi24Impl extends FragmentCompatApi23Impl {
        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatApi15Impl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
        }
    }

    static class FragmentCompatBaseImpl implements FragmentCompatImpl {
        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
        }

        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String[] arr_s, int v) {
            new Handler(Looper.getMainLooper()).post(new Runnable(arr_s, fragment0, v) {
                final String[] Jc;
                final Fragment aqo;
                final FragmentCompatBaseImpl aqp;
                final int val$requestCode;

                @Override
                public void run() {
                }
            });
        }

        @Override  // androidx.legacy.app.FragmentCompat$FragmentCompatImpl
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String s) {
            return false;
        }
    }

    interface FragmentCompatImpl {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1, String[] arg2, int arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1, String arg2);
    }

    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int arg1, String[] arg2, int[] arg3);
    }

    public interface PermissionCompatDelegate {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1, String[] arg2, int arg3);
    }

    static final FragmentCompatImpl aqm;
    private static PermissionCompatDelegate aqn;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String[] arr_s, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PermissionCompatDelegate fragmentCompat$PermissionCompatDelegate0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String s) {
    }

    public static PermissionCompatDelegate kz() {
    }
}

