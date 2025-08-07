package com.dji.industry.pilot.homepage.widget;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class XT2NotSupportDialog extends BaseDialog {
    public static class Builder {
        private String content;
        private Context context;
        private String eMu;
        private OnXT2NotSuppportConfirmChangeListener eMv;

        public Builder(Context context0) {
            this.context = context0;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnXT2NotSuppportConfirmChangeListener xT2NotSupportDialog$OnXT2NotSuppportConfirmChangeListener0) {
        }

        public XT2NotSupportDialog aUC() {
        }

        public Builder ja(String s) {
        }

        public Builder jb(String s) {
        }
    }

    public interface OnXT2NotSuppportConfirmChangeListener {
        void onCancelClicked();
    }

    protected View dtP;
    private OnXT2NotSuppportConfirmChangeListener eMs;
    protected TextView mCancelTv;
    protected TextView mContentTv;

    public XT2NotSupportDialog(Context context0) {
        this(context0, 0x7F120100);  // style:NoTitleDialog
        this.initialize(context0);
    }

    public XT2NotSupportDialog(Context context0, int v) {
        super(context0, v);
        this.initialize(context0);
    }

    protected XT2NotSupportDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void Cccccccccc(float f) {
    }

    static OnXT2NotSuppportConfirmChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2NotSupportDialog xT2NotSupportDialog0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnXT2NotSuppportConfirmChangeListener xT2NotSupportDialog$OnXT2NotSuppportConfirmChangeListener0) {
    }

    private void initView() {

        class com.dji.industry.pilot.homepage.widget.XT2NotSupportDialog.1 implements View.OnClickListener {
            final XT2NotSupportDialog eMt;

            com.dji.industry.pilot.homepage.widget.XT2NotSupportDialog.1(XT2NotSupportDialog xT2NotSupportDialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private void initialize(Context context0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

