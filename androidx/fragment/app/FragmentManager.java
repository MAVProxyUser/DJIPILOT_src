package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

public abstract class FragmentManager {
    public interface BackStackEntry {
        CharSequence getBreadCrumbShortTitle();

        int getBreadCrumbShortTitleRes();

        CharSequence getBreadCrumbTitle();

        int getBreadCrumbTitleRes();

        int getId();

        String getName();
    }

    public static abstract class FragmentLifecycleCallbacks {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Context context0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Context context0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Fragment fragment0, View view0, Bundle bundle0) {
        }
    }

    public interface OnBackStackChangedListener {
        void onBackStackChanged();
    }

    public static final int POP_BACK_STACK_INCLUSIVE;

    public abstract Fragment Illllllllllllllllllllllllllll(String arg1);

    public abstract Fragment S(int arg1);

    public abstract BackStackEntry U(int arg1);

    public abstract SavedState Wwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle arg1, String arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBackStackChangedListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle arg1, String arg2, Fragment arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentLifecycleCallbacks arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentLifecycleCallbacks arg1, boolean arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBackStackChangedListener arg1);

    public abstract void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    public static void enableDebugLogging(boolean z) {
    }

    public abstract boolean executePendingTransactions();

    public abstract int getBackStackEntryCount();

    public abstract List getFragments();

    public abstract boolean isDestroyed();

    public abstract boolean isStateSaved();

    public abstract FragmentTransaction jY();

    public FragmentTransaction jZ() {
    }

    public abstract Fragment ka();

    public abstract void popBackStack();

    public abstract void popBackStack(int arg1, int arg2);

    public abstract void popBackStack(String arg1, int arg2);

    public abstract boolean popBackStackImmediate();

    public abstract boolean popBackStackImmediate(int arg1, int arg2);

    public abstract boolean popBackStackImmediate(String arg1, int arg2);
}

