package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class CommonProgressDialog extends BaseDialog {
    public interface OnClosedListener {
        void onClosed();
    }

    private View cnQ;
    private OnClosedListener gGO;
    TextView mLeftTip;
    ProgressBar mProgressBar;
    TextView mRightTip;
    TextView mTitleTv;

    public CommonProgressDialog(Context context0) {
    }

    public CommonProgressDialog(Context context0, int v) {
        super(context0, v);
        this.initialize(context0);
    }

    protected CommonProgressDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClosedListener commonProgressDialog$OnClosedListener0) {
    }

    private void initialize(Context context0) {
    }

    public void mn(String s) {
    }

    public void mo(String s) {
    }

    public void onClickClose() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(this.cnQ);
        this.setCancelable(false);
        this.setCanceledOnTouchOutside(false);
        this.mProgressBar.setMax(100);
    }

    public void setProgress(int v) {
        this.mProgressBar.setProgress(v);
    }

    public void setTitle(String s) {
    }
}

