package org.greenrobot.eventbus.util;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import org.greenrobot.eventbus.EventBus;

public class ErrorDialogManager {
    public static class HoneycombManagerFragment extends Fragment {
        protected Bundle argumentsForErrorDialog;
        private EventBus eventBus;
        private Object executionScope;
        protected boolean finishAfterDialog;

        public static void attachTo(Activity activity0, Object object0, boolean z, Bundle bundle0) {
        }

        public void onEventMainThread(ThrowableFailureEvent throwableFailureEvent0) {
        }

        @Override  // android.app.Fragment
        public void onPause() {
        }

        @Override  // android.app.Fragment
        public void onResume() {
        }
    }

    public static class SupportManagerFragment extends androidx.fragment.app.Fragment {
        protected Bundle argumentsForErrorDialog;
        private EventBus eventBus;
        private Object executionScope;
        protected boolean finishAfterDialog;
        private boolean skipRegisterOnNextResume;

        public static void attachTo(Activity activity0, Object object0, boolean z, Bundle bundle0) {
            FragmentManager fragmentManager0 = ((FragmentActivity)activity0).getSupportFragmentManager();
            SupportManagerFragment errorDialogManager$SupportManagerFragment0 = (SupportManagerFragment)fragmentManager0.Illllllllllllllllllllllllllll("de.greenrobot.eventbus.error_dialog_manager");
            if(errorDialogManager$SupportManagerFragment0 == null) {
                errorDialogManager$SupportManagerFragment0 = new SupportManagerFragment();
                fragmentManager0.jY().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(errorDialogManager$SupportManagerFragment0, "de.greenrobot.eventbus.error_dialog_manager").commit();
                fragmentManager0.executePendingTransactions();
            }
            errorDialogManager$SupportManagerFragment0.finishAfterDialog = z;
            errorDialogManager$SupportManagerFragment0.argumentsForErrorDialog = bundle0;
            errorDialogManager$SupportManagerFragment0.executionScope = object0;
        }

        @Override  // androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle0) {
        }

        public void onEventMainThread(ThrowableFailureEvent throwableFailureEvent0) {
        }

        @Override  // androidx.fragment.app.Fragment
        public void onPause() {
            this.eventBus.unregister(this);
            super.onPause();
        }

        @Override  // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            if(this.skipRegisterOnNextResume) {
                this.skipRegisterOnNextResume = false;
                return;
            }
            this.eventBus = ErrorDialogManager.factory.config.getEventBus();
            this.eventBus.register(this);
        }
    }

    public static final String KEY_EVENT_TYPE_ON_CLOSE;
    public static final String KEY_FINISH_AFTER_DIALOG;
    public static final String KEY_ICON_ID;
    public static final String KEY_MESSAGE;
    public static final String KEY_TITLE;
    protected static final String TAG_ERROR_DIALOG;
    protected static final String TAG_ERROR_DIALOG_MANAGER;
    public static ErrorDialogFragmentFactory factory;

    static boolean access$000(Object object0, ThrowableFailureEvent throwableFailureEvent0) {
    }

    public static void attachTo(Activity activity0) {
    }

    public static void attachTo(Activity activity0, Object object0, boolean z, Bundle bundle0) {
    }

    public static void attachTo(Activity activity0, boolean z) {
        ErrorDialogManager.attachTo(activity0, z, null);
    }

    public static void attachTo(Activity activity0, boolean z, Bundle bundle0) {
    }

    protected static void checkLogException(ThrowableFailureEvent throwableFailureEvent0) {
        if(ErrorDialogManager.factory.config.logExceptions) {
            Log.i((ErrorDialogManager.factory.config.tagForLoggingExceptions == null ? EventBus.TAG : ErrorDialogManager.factory.config.tagForLoggingExceptions), "Error dialog manager received exception", throwableFailureEvent0.throwable);
        }
    }

    private static boolean isInExecutionScope(Object object0, ThrowableFailureEvent throwableFailureEvent0) {
    }

    private static boolean isSupportActivity(Activity activity0) {
    }
}

