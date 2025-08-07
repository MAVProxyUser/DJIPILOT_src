package com.google.android.gms.common;

import android.app.Dialog;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

public class SupportErrorDialogFragment extends DialogFragment {
    private Dialog mDialog;
    private DialogInterface.OnCancelListener zaan;

    public SupportErrorDialogFragment() {
        this.mDialog = null;
        this.zaan = null;
    }

    public static SupportErrorDialogFragment newInstance(Dialog dialog0) {
    }

    public static SupportErrorDialogFragment newInstance(Dialog dialog0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager0, String s) {
        super.show(fragmentManager0, s);
    }
}

