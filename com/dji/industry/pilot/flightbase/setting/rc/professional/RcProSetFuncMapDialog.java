package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class RcProSetFuncMapDialog extends BaseDialog {
    public RcProSetFuncMapDialog(Context context0, View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.getWindow().getAttributes();
        windowManager$LayoutParams0.gravity = 17;
        windowManager$LayoutParams0.dimAmount = 0.0f;
        this.getWindow().setAttributes(windowManager$LayoutParams0);
        this.getWindow().setBackgroundDrawableResource(0x7F060389);  // color:white
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void onEventCloseDialog(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

