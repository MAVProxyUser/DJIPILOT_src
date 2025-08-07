package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class CommonInputDialog extends BaseDialog {
    public interface OnClickListener {
        void mk(String arg1);

        void ml(String arg1);
    }

    private View dtP;
    private OnClickListener gGH;
    EditText mInputEt;
    TextView mTitleTv;

    public CommonInputDialog(Context context0) {
    }

    public CommonInputDialog(Context context0, int v) {
    }

    protected CommonInputDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener commonInputDialog$OnClickListener0) {
        this.gGH = commonInputDialog$OnClickListener0;
    }

    private void initialize(Context context0) {
    }

    public void mi(String s) {
    }

    public void mj(String s) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void setTitle(String s) {
        this.mTitleTv.setText(s);
    }
}

