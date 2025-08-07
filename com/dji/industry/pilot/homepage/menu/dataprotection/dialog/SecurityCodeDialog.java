package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class SecurityCodeDialog extends BaseDialog {
    public interface OnNegativeButtonClickListener {
        boolean onClick(SecurityCodeDialog arg1);
    }

    public interface OnPositiveButtonClickListener {
        boolean onClick(SecurityCodeDialog arg1);
    }

    protected OnPositiveButtonClickListener eIW;
    protected OnNegativeButtonClickListener eIX;
    protected TextView mNegativeBtn;
    protected TextView mPositiveBtn;
    protected TextView mTitleView;
    protected View mView;

    public SecurityCodeDialog(Context context0) {
        super(context0, 0x7F120100);  // style:NoTitleDialog
        this.init();
    }

    public SecurityCodeDialog(Context context0, int v) {
    }

    public SecurityCodeDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void EA() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void Qz() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnNegativeButtonClickListener securityCodeDialog$OnNegativeButtonClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPositiveButtonClickListener securityCodeDialog$OnPositiveButtonClickListener0) {
    }

    public OnPositiveButtonClickListener aTl() {
        return this.eIW;
    }

    public OnNegativeButtonClickListener aTm() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
    }

    protected View getContentView() {
    }

    public void iQ(String s) {
        this.mNegativeBtn.setText(s);
    }

    public void iR(String s) {
    }

    protected void init() {
    }

    protected void onNegativeBtnClick() {
    }

    @OnClick({0x7F0A033A})  // id:dialog_button_positive_btn
    protected void onPositiveBtnClick() {
        OnPositiveButtonClickListener securityCodeDialog$OnPositiveButtonClickListener0 = this.eIW;
        if(securityCodeDialog$OnPositiveButtonClickListener0 == null) {
            this.dismiss();
        }
        else if(!securityCodeDialog$OnPositiveButtonClickListener0.onClick(this)) {
            this.dismiss();
            return;
        }
    }

    public void setTitle(String s) {
    }
}

