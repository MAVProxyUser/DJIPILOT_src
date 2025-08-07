package com.dji.industry.pilot.flightbase.setting.common;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class NfzUnlockConfirmDialog extends BaseDialog {
    public interface OnClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog arg1);
    }

    private OnClickListener dRc;
    CheckBox mAreaChk;
    TextView mConfirmBtn;
    TextView mContentTv;
    CheckBox mFlightChk;
    CheckBox mSnChk;
    TextView mTermsTv;
    View mView;

    public NfzUnlockConfirmDialog(Context context0) {
    }

    public NfzUnlockConfirmDialog(Context context0, int v) {
        super(context0, v);
        this.OO000000000(context0);
    }

    public NfzUnlockConfirmDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void OO000000000(Context context0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void QB() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
        return (int)this.getContext().getResources().getDimension(0x7F07038B);  // dimen:dialog_middle_width
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
        return -2;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener nfzUnlockConfirmDialog$OnClickListener0) {
    }

    public OnClickListener aBQ() {
    }

    private void auj() {
    }

    public void onChecked() {
    }

    public void onClickCancel() {
    }

    public void onClickConfirm() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public void showTerms() {
    }
}

