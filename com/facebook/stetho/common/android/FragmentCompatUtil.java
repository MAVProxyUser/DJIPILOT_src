package com.facebook.stetho.common.android;

import android.app.Activity;
import android.view.View;

public final class FragmentCompatUtil {
    public static Object findFragmentForView(View view0) {
    }

    private static Object findFragmentForViewInActivity(Activity activity0, View view0) {
    }

    private static Object findFragmentForViewInActivity(FragmentCompat fragmentCompat0, Activity activity0, View view0) {
        Object object0 = fragmentCompat0.forFragmentActivity().getFragmentManager(activity0);
        return object0 == null ? null : FragmentCompatUtil.findFragmentForViewInFragmentManager(fragmentCompat0, object0, view0);
    }

    private static Object findFragmentForViewInFragment(FragmentCompat fragmentCompat0, Object object0, View view0) {
    }

    private static Object findFragmentForViewInFragmentManager(FragmentCompat fragmentCompat0, Object object0, View view0) {
    }

    public static boolean isDialogFragment(Object object0) {
    }
}

