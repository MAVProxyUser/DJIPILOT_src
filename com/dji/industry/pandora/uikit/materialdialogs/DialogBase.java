package com.dji.industry.pandora.uikit.materialdialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDRootLayout;

public class DialogBase extends Dialog implements DialogInterface.OnShowListener {
    protected MDRootLayout ciF;
    private DialogInterface.OnShowListener ciG;

    DialogBase(Context context0, int v) {
    }

    protected final void B(View view0) {
    }

    final void RJ() {
    }

    @Override  // android.app.Dialog
    public View findViewById(int v) {
    }

    @Override  // android.content.DialogInterface$OnShowListener
    public void onShow(DialogInterface dialogInterface0) {
        DialogInterface.OnShowListener dialogInterface$OnShowListener0 = this.ciG;
        if(dialogInterface$OnShowListener0 != null) {
            dialogInterface$OnShowListener0.onShow(dialogInterface0);
        }
    }

    @Override  // android.app.Dialog
    @Deprecated
    public void setContentView(int v) throws IllegalAccessError {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0) throws IllegalAccessError {
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) throws IllegalAccessError {
    }

    @Override  // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener dialogInterface$OnShowListener0) {
    }
}

