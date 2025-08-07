package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.EditText.OnRightDrawableClickListener;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SecurityCodeDisableDialog extends SecurityCodeDialog implements OnRightDrawableClickListener, KeyView {
    public interface Callback {
        void aTo();

        void aTp();
    }

    private KeyPresenter drg;
    private DJIKey eJd;
    private DJIKey eJe;
    private Callback eJf;
    private CompositeDisposable mCompositeDisposable;
    EditText mEditText;
    TextView mErrorView;

    public SecurityCodeDisableDialog(Context context0) {
    }

    public SecurityCodeDisableDialog(Context context0, int v) {
        super(context0, v);
    }

    public SecurityCodeDisableDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void G(Boolean boolean0) throws Exception {
    }

    private void Sssssssssss(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.EditText$OnRightDrawableClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, Drawable drawable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback securityCodeDisableDialog$Callback0) {
    }

    public Callback aTn() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected View getContentView() {
    }

    private void iS(String s) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void init() {
    }

    public static void lambda$Ys_a54KfKjA7I_tH7POBlI6AG00(SecurityCodeDisableDialog securityCodeDisableDialog0, Boolean boolean0) {
    }

    public static void lambda$_LFANre-AqZMquCSKM5i7cdbFSM(SecurityCodeDisableDialog securityCodeDisableDialog0, Throwable throwable0) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @OnClick({0x7F0A045A})  // id:forget_password
    public void onClickForgetPassword(View view0) {
        this.dismiss();
        Callback securityCodeDisableDialog$Callback0 = this.eJf;
        if(securityCodeDisableDialog$Callback0 != null) {
            securityCodeDisableDialog$Callback0.aTo();
        }
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog
    protected void onPositiveBtnClick() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

