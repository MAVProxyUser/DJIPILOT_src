package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;

public abstract class DialogRedirect implements DialogInterface.OnClickListener {
    public static DialogRedirect getInstance(Activity activity0, Intent intent0, int v) {
        return new zac(intent0, activity0, v);
    }

    public static DialogRedirect getInstance(Fragment fragment0, Intent intent0, int v) {
    }

    public static DialogRedirect getInstance(LifecycleFragment lifecycleFragment0, Intent intent0, int v) {
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
    }

    protected abstract void redirect();
}

