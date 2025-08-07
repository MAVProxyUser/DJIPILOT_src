package org.greenrobot.eventbus.util;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Bundle;

public class ErrorDialogFragments {
    public static class Honeycomb extends DialogFragment implements DialogInterface.OnClickListener {
        @Override  // android.content.DialogInterface$OnClickListener
        public void onClick(DialogInterface dialogInterface0, int v) {
        }

        @Override  // android.app.DialogFragment
        public Dialog onCreateDialog(Bundle bundle0) {
        }
    }

    public static class Support extends androidx.fragment.app.DialogFragment implements DialogInterface.OnClickListener {
        @Override  // android.content.DialogInterface$OnClickListener
        public void onClick(DialogInterface dialogInterface0, int v) {
        }

        @Override  // androidx.fragment.app.DialogFragment
        public Dialog onCreateDialog(Bundle bundle0) {
        }
    }

    public static int ERROR_DIALOG_ICON;
    public static Class EVENT_TYPE_ON_CLICK;

    static {
    }

    public static Dialog createDialog(Context context0, Bundle bundle0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public static void handleOnClick(DialogInterface dialogInterface0, int v, Activity activity0, Bundle bundle0) {
        Object object0;
        Class class0 = ErrorDialogFragments.EVENT_TYPE_ON_CLICK;
        if(class0 != null) {
            try {
                object0 = class0.newInstance();
            }
            catch(Exception exception0) {
                throw new RuntimeException("Event cannot be constructed", exception0);
            }
            ErrorDialogManager.factory.config.getEventBus().post(object0);
        }
        if((bundle0.getBoolean("de.greenrobot.eventbus.errordialog.finish_after_dialog", false)) && activity0 != null) {
            activity0.finish();
        }
    }
}

