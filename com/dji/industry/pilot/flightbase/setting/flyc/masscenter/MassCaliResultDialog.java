package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class MassCaliResultDialog extends BaseDialog {
    public interface OnClickListener {
        void onRetry();
    }

    private View bOP;
    private OnClickListener dVt;
    View mMassCaliResultBottomDivider;
    TextView mMassCaliResultContent;
    ImageView mMassCaliResultIcon;
    Button mMassCaliResultLeftBtn;
    Button mMassCaliResultRightBtn;
    TextView mMassCaliResultTitle;

    public MassCaliResultDialog(Context context0) {
        this(context0, 0x7F120100);  // style:NoTitleDialog
    }

    public MassCaliResultDialog(Context context0, int v) {
    }

    public MassCaliResultDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener massCaliResultDialog$OnClickListener0) {
    }

    public void hz(String s) {
    }

    private void initialize(Context context0) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }
}

