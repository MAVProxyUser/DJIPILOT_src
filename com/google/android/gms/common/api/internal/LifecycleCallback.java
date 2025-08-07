package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class LifecycleCallback {
    protected final LifecycleFragment mLifecycleFragment;

    protected LifecycleCallback(LifecycleFragment lifecycleFragment0) {
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public Activity getActivity() {
    }

    private static LifecycleFragment getChimeraLifecycleFragmentImpl(LifecycleActivity lifecycleActivity0) {
    }

    public static LifecycleFragment getFragment(Activity activity0) {
        return LifecycleCallback.getFragment(new LifecycleActivity(activity0));
    }

    public static LifecycleFragment getFragment(ContextWrapper contextWrapper0) {
    }

    protected static LifecycleFragment getFragment(LifecycleActivity lifecycleActivity0) {
    }

    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onCreate(Bundle bundle0) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}

