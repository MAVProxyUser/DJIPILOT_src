package org.greenrobot.eventbus.util;

import android.app.Fragment;
import android.os.Bundle;

public abstract class ErrorDialogFragmentFactory {
    public static class Honeycomb extends ErrorDialogFragmentFactory {
        public Honeycomb(ErrorDialogConfig errorDialogConfig0) {
        }

        protected Fragment createErrorFragment(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
            Fragment fragment0 = new org.greenrobot.eventbus.util.ErrorDialogFragments.Honeycomb();
            ((org.greenrobot.eventbus.util.ErrorDialogFragments.Honeycomb)fragment0).setArguments(bundle0);
            return fragment0;
        }

        @Override  // org.greenrobot.eventbus.util.ErrorDialogFragmentFactory
        protected Object createErrorFragment(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
        }
    }

    public static class Support extends ErrorDialogFragmentFactory {
        public Support(ErrorDialogConfig errorDialogConfig0) {
        }

        protected androidx.fragment.app.Fragment createErrorFragment(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
            androidx.fragment.app.Fragment fragment0 = new org.greenrobot.eventbus.util.ErrorDialogFragments.Support();
            ((org.greenrobot.eventbus.util.ErrorDialogFragments.Support)fragment0).setArguments(bundle0);
            return fragment0;
        }

        @Override  // org.greenrobot.eventbus.util.ErrorDialogFragmentFactory
        protected Object createErrorFragment(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
            return this.createErrorFragment(throwableFailureEvent0, bundle0);
        }
    }

    protected final ErrorDialogConfig config;

    protected ErrorDialogFragmentFactory(ErrorDialogConfig errorDialogConfig0) {
    }

    protected abstract Object createErrorFragment(ThrowableFailureEvent arg1, Bundle arg2);

    protected String getMessageFor(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
    }

    protected String getTitleFor(ThrowableFailureEvent throwableFailureEvent0, Bundle bundle0) {
    }

    protected Object prepareErrorFragment(ThrowableFailureEvent throwableFailureEvent0, boolean z, Bundle bundle0) {
    }
}

