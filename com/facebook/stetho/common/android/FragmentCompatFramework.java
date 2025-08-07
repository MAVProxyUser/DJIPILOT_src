package com.facebook.stetho.common.android;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.res.Resources;
import android.view.View;
import javax.annotation.Nullable;

final class FragmentCompatFramework extends FragmentCompat {
    static class DialogFragmentAccessorFramework implements DialogFragmentAccessor {
        private final FragmentAccessor mFragmentAccessor;

        public DialogFragmentAccessorFramework(FragmentAccessor fragmentAccessor0) {
        }

        public FragmentManager getChildFragmentManager(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Object getChildFragmentManager(Object object0) {
        }

        public Dialog getDialog(DialogFragment dialogFragment0) {
        }

        @Override  // com.facebook.stetho.common.android.DialogFragmentAccessor
        public Dialog getDialog(Object object0) {
            return this.getDialog(((DialogFragment)object0));
        }

        @Nullable
        public FragmentManager getFragmentManager(Fragment fragment0) {
            return (FragmentManager)this.mFragmentAccessor.getFragmentManager(fragment0);
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Object getFragmentManager(Object object0) {
        }

        public int getId(Fragment fragment0) {
            return this.mFragmentAccessor.getId(fragment0);
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public int getId(Object object0) {
        }

        public Resources getResources(Fragment fragment0) {
            return this.mFragmentAccessor.getResources(fragment0);
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Resources getResources(Object object0) {
        }

        public String getTag(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public String getTag(Object object0) {
        }

        public View getView(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public View getView(Object object0) {
        }
    }

    static class FragmentAccessorFrameworkHoneycomb implements FragmentAccessor {
        private FragmentAccessorFrameworkHoneycomb() {
        }

        FragmentAccessorFrameworkHoneycomb(com.facebook.stetho.common.android.FragmentCompatFramework.1 fragmentCompatFramework$10) {
        }

        @Nullable
        public FragmentManager getChildFragmentManager(Fragment fragment0) {
            return null;
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Object getChildFragmentManager(Object object0) {
        }

        public FragmentManager getFragmentManager(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        @Nullable
        public Object getFragmentManager(Object object0) {
            return this.getFragmentManager(((Fragment)object0));
        }

        public int getId(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public int getId(Object object0) {
        }

        public Resources getResources(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Resources getResources(Object object0) {
        }

        public String getTag(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public String getTag(Object object0) {
        }

        public View getView(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        @Nullable
        public View getView(Object object0) {
            return this.getView(((Fragment)object0));
        }
    }

    static class FragmentAccessorFrameworkJellyBean extends FragmentAccessorFrameworkHoneycomb {
        private FragmentAccessorFrameworkJellyBean() {
        }

        FragmentAccessorFrameworkJellyBean(com.facebook.stetho.common.android.FragmentCompatFramework.1 fragmentCompatFramework$10) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentCompatFramework$FragmentAccessorFrameworkHoneycomb
        @Nullable
        public FragmentManager getChildFragmentManager(Fragment fragment0) {
            return fragment0.getChildFragmentManager();
        }

        @Override  // com.facebook.stetho.common.android.FragmentCompatFramework$FragmentAccessorFrameworkHoneycomb
        public Object getChildFragmentManager(Object object0) {
        }
    }

    static class FragmentActivityAccessorFramework implements FragmentActivityAccessor {
        private FragmentActivityAccessorFramework() {
        }

        FragmentActivityAccessorFramework(com.facebook.stetho.common.android.FragmentCompatFramework.1 fragmentCompatFramework$10) {
        }

        public FragmentManager getFragmentManager(Activity activity0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentActivityAccessor
        public Object getFragmentManager(Activity activity0) {
        }
    }

    private static final DialogFragmentAccessorFramework sDialogFragmentAccessor;
    private static final FragmentAccessorFrameworkHoneycomb sFragmentAccessor;
    private static final FragmentActivityAccessorFramework sFragmentActivityAccessor;
    private static final FragmentManagerAccessorViaReflection sFragmentManagerAccessor;

    static {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public DialogFragmentAccessor forDialogFragment() {
    }

    public DialogFragmentAccessorFramework forDialogFragment() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public FragmentAccessor forFragment() {
        return this.forFragment();
    }

    public FragmentAccessorFrameworkHoneycomb forFragment() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public FragmentActivityAccessor forFragmentActivity() {
    }

    public FragmentActivityAccessorFramework forFragmentActivity() {
    }

    public FragmentManagerAccessorViaReflection forFragmentManager() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public FragmentManagerAccessor forFragmentManager() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public Class getDialogFragmentClass() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public Class getFragmentActivityClass() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public Class getFragmentClass() {
    }

    class com.facebook.stetho.common.android.FragmentCompatFramework.1 {
    }

}

