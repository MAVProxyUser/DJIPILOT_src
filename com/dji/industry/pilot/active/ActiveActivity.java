package com.dji.industry.pilot.active;

import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.login.LoginActivity;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

public class ActiveActivity extends ThemedActivity implements View {
    Presenter css;
    private Disposable csu;
    TextView mAccountChangeTv;
    Toolbar mToolbar;
    TextView mVerifyAccountTv;
    Button mVerifyCaptchaBtn;
    EditText mVerifyCaptchaEdit;
    Button mVerifyConfirm;
    EditText mVerifyPhoneEdit;

    private void Jg() {
        Intent intent0 = new Intent(this, LoginActivity.class);
        intent0.putExtra("request_code", 1001);
        this.startActivityForResult(intent0, 1001);
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void O0000000(String s, String s1) {
    }

    private void Uk() {

        class com.dji.industry.pilot.active.ActiveActivity.1 implements View.OnClickListener {
            final ActiveActivity csv;

            com.dji.industry.pilot.active.ActiveActivity.1() {
                ActiveActivity.this = activeActivity0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
            }
        }

    }

    private void Ul() {
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void Wwwwwwwwwwwwww(int v, String s) {

        class com.dji.industry.pilot.active.ActiveActivity.4 implements OnClickListener {
            final ActiveActivity csv;

            com.dji.industry.pilot.active.ActiveActivity.4() {
                ActiveActivity.this = activeActivity0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.Jg();
            return;
        }
        ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void aA(boolean z) {

        class com.dji.industry.pilot.active.ActiveActivity.2 implements Consumer {
            final ActiveActivity csv;

            com.dji.industry.pilot.active.ActiveActivity.2() {
                ActiveActivity.this = activeActivity0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.active.ActiveActivity.3 implements Action {
            final ActiveActivity csv;

            com.dji.industry.pilot.active.ActiveActivity.3(ActiveActivity activeActivity0) {
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isLogin() {
    }

    public static void lambda$FlJGjYuUW7HaXHcjk6kG7W7ZEAE(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$U_K1sC76QHscEMB7Mdsmuh_JQcQ(ActiveActivity activeActivity0, Boolean boolean0) {
    }

    public static void lambda$yPNbIUsaZ4tany8dzXNdaUMsR7M(ActiveActivity activeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void onActiveAccountClicked() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onCaptchaClicked() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.Uk();
        this.css.onStart();
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    public void onVerifyConfirmClicked() {
    }
}

