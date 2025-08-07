package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.EditText.OnRightDrawableClickListener;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.disposables.Disposable;

public class SecurityCodeVerifyDialog extends SecurityCodeDialog implements OnRightDrawableClickListener, KeyView {
    private DJIKey dAY;
    private KeyPresenter drg;
    private AccessLockerState eFc;
    private DJIKey eJm;
    private DJIKey eJn;
    private DJIKey eJo;
    private Disposable eJp;
    private String mAccount;
    EditText mEditText;
    TextView mErrorView;
    private String mSn;
    TextView mSnView;
    TextView mUsernameView;

    public SecurityCodeVerifyDialog(Context context0) {
    }

    public SecurityCodeVerifyDialog(Context context0, int v) {
    }

    public SecurityCodeVerifyDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private static void I(Boolean boolean0) throws Exception {
    }

    private void Ssssssssss(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.EditText$OnRightDrawableClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, Drawable drawable0) {
        if(editText0.getTransformationMethod() != HideReturnsTransformationMethod.getInstance()) {
            editText0.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            editText0.setCompoundDrawablesWithIntrinsicBounds(null, null, this.getContext().getResources().getDrawable(0x7F080567), null);  // drawable:input_visible
            return;
        }
        editText0.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editText0.setCompoundDrawablesWithIntrinsicBounds(null, null, this.getContext().getResources().getDrawable(0x7F080566), null);  // drawable:input_invisible
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected View getContentView() {
    }

    private void iU(String s) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void init() {
        super.init();
        this.setTitle("Connected aircraft is protected.");
        this.iR("OK");
        this.iQ("Cancel");
        this.setCancelable(false);
        this.mEditText.setOnRightDrawableClickListener(this);
    }

    public static void lambda$9GVUhbpXvAYeCnJuJo1u79Onkys(Boolean boolean0) {
    }

    public static void lambda$Y15yutRg3_uBrTpaL8bCu5cvjoM(SecurityCodeVerifyDialog securityCodeVerifyDialog0, Throwable throwable0) {
        securityCodeVerifyDialog0.Ssssssssss(throwable0);
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eJm = FlightControllerKey.createAccessLockerKey("login");
        this.dAY = FlightControllerKey.create("SerialNumber");
        this.eJn = FlightControllerKey.createAccessLockerKey("AccessLockerUsername");
        this.eJo = FlightControllerKey.createAccessLockerKey("AccessLockerState");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eJo);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dAY);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eJn);
        this.drg.onStart();
    }

    public void onClickForgetPassword(View view0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void onNegativeBtnClick() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void onPositiveBtnClick() {
        if(TextUtils.isEmpty(this.mEditText.getText().toString())) {
            this.mErrorView.setText(0x7F11182F);  // string:securitycode_set_code_empty "Password cannot be empty."
            this.mErrorView.setVisibility(0);
            this.mEditText.setErrorState(true);
            return;
        }
        this.mErrorView.setVisibility(8);
        this.mEditText.setErrorState(false);
        this.mPositiveBtn.setEnabled(false);
        this.mNegativeBtn.setEnabled(false);
        this.mPositiveBtn.setText(0x7F111562);  // string:nfz_verifying_txt "Verifying..."
        this.iU(this.mEditText.getText().toString());
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
        super.show();
        this.mErrorView.setVisibility(8);
        this.mEditText.setText("");
        this.mNegativeBtn.setEnabled(true);
        this.mPositiveBtn.setEnabled(true);
        this.mPositiveBtn.setText(0x7F111829);  // string:securitycode_off_dialog_ok "OK"
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

