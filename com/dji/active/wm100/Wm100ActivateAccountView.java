package com.dji.active.wm100;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import com.dji.active.ui.BaseActivateAccountView;
import com.dji.active.wm100.controller.ScanQRActiveWebController.DJIActiveListener;
import com.dji.active.wm100.controller.ScanQRActiveWebController;
import dji.midware.data.config.P3.ProductType;

public class Wm100ActivateAccountView extends BaseActivateAccountView implements DJIActiveListener {
    ScanQRActiveWebController bPp;

    public Wm100ActivateAccountView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.active.wm100.controller.ScanQRActiveWebController$DJIActiveListener
    public void GU() {

        class com.dji.active.wm100.Wm100ActivateAccountView.1 implements DialogInterface.OnClickListener {
            final Wm100ActivateAccountView bPq;

            com.dji.active.wm100.Wm100ActivateAccountView.1(Wm100ActivateAccountView wm100ActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void Ie() {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void If() {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public ProductType getProductType() {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public String getSn() {
    }

    private void log(String s) {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void n(boolean z) {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }

    @Override  // com.dji.active.wm100.controller.ScanQRActiveWebController$DJIActiveListener
    public void onSuccess() {
    }
}

