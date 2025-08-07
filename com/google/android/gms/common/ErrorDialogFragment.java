package com.google.android.gms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

public class ErrorDialogFragment extends DialogFragment {
    private Dialog mDialog;
    private DialogInterface.OnCancelListener zaan;

    public ErrorDialogFragment() {
        this.mDialog = null;
        this.zaan = null;
    }

    public static ErrorDialogFragment newInstance(Dialog dialog0) {
    }

    public static ErrorDialogFragment newInstance(Dialog dialog0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        ErrorDialogFragment errorDialogFragment0 = new ErrorDialogFragment();
        Dialog dialog1 = (Dialog)Preconditions.checkNotNull(dialog0, "Cannot display null dialog");
        dialog1.setOnCancelListener(null);
        dialog1.setOnDismissListener(null);
        errorDialogFragment0.mDialog = dialog1;
        if(dialogInterface$OnCancelListener0 != null) {
            errorDialogFragment0.zaan = dialogInterface$OnCancelListener0;
        }
        return errorDialogFragment0;
    }

    @Override  // android.app.DialogFragment
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {
    }

    @Override  // android.app.DialogFragment
    public void show(FragmentManager fragmentManager0, String s) {
    }
}

