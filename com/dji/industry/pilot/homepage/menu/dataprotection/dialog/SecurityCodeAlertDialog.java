package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.view.View;
import android.widget.TextView;

public class SecurityCodeAlertDialog extends SecurityCodeDialog {
    protected TextView mMessageView;

    public SecurityCodeAlertDialog(Context context0) {
        super(context0);
    }

    public SecurityCodeAlertDialog(Context context0, int v) {
    }

    public SecurityCodeAlertDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected View getContentView() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void init() {
    }

    public void setMessage(String s) {
        this.mMessageView.setText(s);
    }
}

