package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.utils.AndUtil;

public class CommonAlertDialog extends BaseDialog {
    public interface OnClickListener {
        void aB(boolean arg1);

        void aC(boolean arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Size extends Enum {
        public static final enum Size Big;
        public static final enum Size Small;
        private static final Size[] gGB;

        static {
        }

        private Size(String s, int v) {
        }

        public static Size valueOf(String s) {
        }

        public static Size[] values() {
        }
    }

    protected View dtP;
    private Size fWn;
    private OnClickListener gGA;
    CheckBox mCommonAlertCheckbox;
    TextView mCommonAlertContent;
    LinearLayout mCommonAlertContentCl;
    Button mCommonAlertLeftBtn;
    Button mCommonAlertRightBtn;
    TextView mCommonAlertTitle;
    CardView mProgressDialogCard;
    View mUpgradeBottomDivider;

    public CommonAlertDialog(Context context0) {
    }

    public CommonAlertDialog(Context context0, int v) {
        super(context0, v);
        this.fWn = Size.Small;
        this.initialize(context0);
    }

    protected CommonAlertDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.fWn = Size.Small;
        this.initialize(context0);
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QE() {
    }

    public void Wwwwww(int v, String s) {
    }

    public void Wwwwwww(int v, String s) {
        this.mCommonAlertLeftBtn.setTextColor(v);
        this.mg(s);
    }

    public void Wwwwwwwwwwww(boolean z, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    public static CommonAlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Context context0, OnClickListener commonAlertDialog$OnClickListener0) {
    }

    public static CommonAlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Context context0, OnClickListener commonAlertDialog$OnClickListener0) {
        return context0 == null ? null : CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0.getString(v), context0, commonAlertDialog$OnClickListener0);
    }

    public static CommonAlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size commonAlertDialog$Size0, String s, String s1, Context context0, OnClickListener commonAlertDialog$OnClickListener0) {
        if(context0 != null) {
            CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(context0);
            commonAlertDialog0.fWn = commonAlertDialog$Size0;
            commonAlertDialog0.setTitle(s);
            commonAlertDialog0.setContent(s1);
            commonAlertDialog0.Wwwwwww(0, null);
            commonAlertDialog0.Wwwwwwwwwwww(false, null);
            commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonAlertDialog$OnClickListener0);
            commonAlertDialog0.show();
            return commonAlertDialog0;
        }
        return null;
    }

    public static CommonAlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Context context0, OnClickListener commonAlertDialog$OnClickListener0) {
        if(context0 != null) {
            CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(context0);
            commonAlertDialog0.setContent(s);
            commonAlertDialog0.Wwwwwww(0, null);
            commonAlertDialog0.Wwwwwwwwwwww(false, null);
            commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonAlertDialog$OnClickListener0);
            commonAlertDialog0.show();
            return commonAlertDialog0;
        }
        return null;
    }

    public static CommonAlertDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Context context0, OnClickListener commonAlertDialog$OnClickListener0) {
        return CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size.Small, s, s1, context0, commonAlertDialog$OnClickListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener commonAlertDialog$OnClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, boolean z1, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        this.Wwwwwwwwwwww(z, s);
        this.mCommonAlertCheckbox.setChecked(z1);
        this.mCommonAlertCheckbox.setOnCheckedChangeListener(compoundButton$OnCheckedChangeListener0);
    }

    public void aw(int v, int v1) {
    }

    public void ax(int v, int v1) {
        this.mCommonAlertRightBtn.setTextColor(v);
        this.mh(AndUtil.iY(v1));
    }

    public void bPe() {
    }

    private void initialize(Context context0) {
        this.dtP = LayoutInflater.from(context0).inflate(0x7F0D00CB, null);  // layout:dialog_common_alert
        ButterKnife.bind(this, this.dtP);
    }

    public void lt(boolean z) {
        this.mCommonAlertRightBtn.setEnabled(z);
    }

    public void mg(String s) {
    }

    public void mh(String s) {
        if(!TextUtils.isEmpty(s)) {
            this.mCommonAlertRightBtn.setVisibility(0);
            this.mCommonAlertRightBtn.setText(s);
            this.mUpgradeBottomDivider.setVisibility(0);
            return;
        }
        this.mCommonAlertRightBtn.setVisibility(8);
        this.mUpgradeBottomDivider.setVisibility(8);
    }

    @OnClick({0x7F0A028B, 0x7F0A028C})  // id:common_alert_left_btn
    public void onClick(View view0) {
        if(this.gGA != null) {
            if(view0.getId() == 0x7F0A028B) {  // id:common_alert_left_btn
                this.gGA.aB(this.mCommonAlertCheckbox.isChecked());
            }
            else {
                this.gGA.aC(this.mCommonAlertCheckbox.isChecked());
            }
        }
        try {
            this.dismiss();
        }
        catch(Exception unused_ex) {
        }
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void setContent(String s) {
    }

    public void setContentColor(int v) {
    }

    public void setCustomView(View view0) {
    }

    @Override  // android.app.Dialog
    public void setTitle(int v) {
    }

    public void setTitle(String s) {
    }

    public void setTitleColor(int v) {
    }
}

