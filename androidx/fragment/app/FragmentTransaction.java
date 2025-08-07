package androidx.fragment.app;

import android.view.View;

public abstract class FragmentTransaction {
    public static final int TRANSIT_ENTER_MASK;
    public static final int TRANSIT_EXIT_MASK;
    public static final int TRANSIT_FRAGMENT_CLOSE;
    public static final int TRANSIT_FRAGMENT_FADE;
    public static final int TRANSIT_FRAGMENT_OPEN;
    public static final int TRANSIT_NONE;
    public static final int TRANSIT_UNSET;

    public abstract FragmentTransaction IIlll(boolean arg1);

    public abstract FragmentTransaction IIllll(boolean arg1);

    public abstract FragmentTransaction Illllllllllllllllll(int arg1, int arg2);

    public abstract FragmentTransaction J(int arg1);

    public abstract FragmentTransaction K(int arg1);

    public abstract FragmentTransaction Kkk(String arg1);

    public abstract FragmentTransaction Kkkkkkkkkkkk(CharSequence arg1);

    public abstract FragmentTransaction Kkkkkkkkkkkkk(CharSequence arg1);

    public abstract FragmentTransaction M(int arg1);

    public abstract FragmentTransaction N(int arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwww(int arg1, int arg2, int arg3, int arg4);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, String arg2);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Fragment arg2);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Fragment arg2, String arg3);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Fragment arg2);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Fragment arg2, String arg3);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1);

    public abstract FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment arg1, String arg2);

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    public abstract boolean isAddToBackStackAllowed();

    public abstract boolean isEmpty();

    public abstract FragmentTransaction jK();
}

