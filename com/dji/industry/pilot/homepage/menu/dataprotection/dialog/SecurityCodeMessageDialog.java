package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import io.reactivex.disposables.Disposable;

public class SecurityCodeMessageDialog extends BaseDialog {
    Disposable eJk;
    ImageView mImageView;
    TextView mMessageView;
    private View mView;

    public SecurityCodeMessageDialog(Context context0) {
        super(context0, 0x7F120100);  // style:NoTitleDialog
        this.init();
    }

    public SecurityCodeMessageDialog(Context context0, int v) {
    }

    public SecurityCodeMessageDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void H(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
        if(this.eJk != null && !this.eJk.isDisposed()) {
            this.eJk.dispose();
        }
        super.dismiss();
    }

    protected View getContentView() {
        return LayoutInflater.from(this.getContext()).inflate(0x7F0D00E9, null, false);  // layout:dialog_security_code_message_content
    }

    public void iT(String s) {
    }

    protected void init() {
    }

    public void qg(int v) {
    }

    public void setImageResource(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

