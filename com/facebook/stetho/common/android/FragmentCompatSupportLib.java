package com.facebook.stetho.common.android;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import javax.annotation.Nullable;

final class FragmentCompatSupportLib extends FragmentCompat {
    static class DialogFragmentAccessorSupportLib extends FragmentAccessorSupportLib implements DialogFragmentAccessor {
        private DialogFragmentAccessorSupportLib() {
        }

        DialogFragmentAccessorSupportLib(com.facebook.stetho.common.android.FragmentCompatSupportLib.1 fragmentCompatSupportLib$10) {
        }

        public Dialog getDialog(DialogFragment dialogFragment0) {
        }

        @Override  // com.facebook.stetho.common.android.DialogFragmentAccessor
        public Dialog getDialog(Object object0) {
        }
    }

    static class FragmentAccessorSupportLib implements FragmentAccessor {
        private FragmentAccessorSupportLib() {
        }

        FragmentAccessorSupportLib(com.facebook.stetho.common.android.FragmentCompatSupportLib.1 fragmentCompatSupportLib$10) {
        }

        public FragmentManager getChildFragmentManager(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        @Nullable
        public Object getChildFragmentManager(Object object0) {
            return this.getChildFragmentManager(((Fragment)object0));
        }

        public FragmentManager getFragmentManager(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public Object getFragmentManager(Object object0) {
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
            return this.getResources(((Fragment)object0));
        }

        @Nullable
        public String getTag(Fragment fragment0) {
            return fragment0.getTag();
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        @Nullable
        public String getTag(Object object0) {
            return this.getTag(((Fragment)object0));
        }

        public View getView(Fragment fragment0) {
        }

        @Override  // com.facebook.stetho.common.android.FragmentAccessor
        public View getView(Object object0) {
        }
    }

    static class FragmentActivityAccessorSupportLib implements FragmentActivityAccessor {
        private FragmentActivityAccessorSupportLib() {
        }

        FragmentActivityAccessorSupportLib(com.facebook.stetho.common.android.FragmentCompatSupportLib.1 fragmentCompatSupportLib$10) {
        }

        @Nullable
        public FragmentManager getFragmentManager(FragmentActivity fragmentActivity0) {
            return fragmentActivity0.getSupportFragmentManager();
        }

        @Override  // com.facebook.stetho.common.android.FragmentActivityAccessor
        public Object getFragmentManager(Activity activity0) {
        }
    }

    private static final DialogFragmentAccessorSupportLib sDialogFragmentAccessor;
    private static final FragmentAccessorSupportLib sFragmentAccessor;
    private static final FragmentActivityAccessorSupportLib sFragmentActivityAccessor;
    private static final FragmentManagerAccessorViaReflection sFragmentManagerAccessor;

    static {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public DialogFragmentAccessor forDialogFragment() {
        return this.forDialogFragment();
    }

    public DialogFragmentAccessorSupportLib forDialogFragment() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public FragmentAccessor forFragment() {
    }

    public FragmentAccessorSupportLib forFragment() {
    }

    @Override  // com.facebook.stetho.common.android.FragmentCompat
    public FragmentActivityAccessor forFragmentActivity() {
    }

    public FragmentActivityAccessorSupportLib forFragmentActivity() {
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

    class com.facebook.stetho.common.android.FragmentCompatSupportLib.1 {
    }

}

