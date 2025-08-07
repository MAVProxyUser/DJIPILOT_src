package com.dji.industry.pilot.login;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.login.signup.SignUpByEmailFragment;
import com.dji.industry.pilot.login.signup.SignUpByMobileInPadFragment;
import com.dji.industry.pilot.login.signup.SignUpCallback;
import com.dji.industry.pilot.login.singin.SignInCallback;
import com.dji.industry.pilot.login.singin.SignInFragment;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.Navigator;

public class LoginActivity extends ThemedActivity implements View, SignUpCallback, SignInCallback {
    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private boolean eOA;
    SignInFragment eOB;
    SignUpByMobileInPadFragment eOC;
    SignUpByEmailFragment eOD;
    Presenter eOs;
    public static final String eOt;
    public static final String eOu;
    private static final String eOv;
    private String eOw;
    private ObjectAnimator eOx;
    private ObjectAnimator eOy;
    private boolean eOz;
    private String ezd;
    FrameLayout mContainer;
    android.view.View mContainerScrollView;
    ImageView mLoginRefreshBtn;
    android.view.View mLoginRequestNetworkRl;
    TextView mLoginRequestNetworkTip;
    Button mToolBarLogInBtn;
    TextView mToolBarSignUpTv;
    TextView mToolBarTitleTv;
    Toolbar mToolbar;

    @Override  // com.dji.industry.pilot.login.signup.SignUpCallback
    public void Llllllll(String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInCallback
    public void Lllllllll(String s, String s1) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private String Sssss(Throwable throwable0) throws Exception {
    }

    private void Uk() {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLoginFragment baseLoginFragment0) {
        FragmentTransaction fragmentTransaction0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwww(0x7F010036, 0x7F010032, 0x7F010031, 0x7F010037);  // anim:push_right_in
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A02D0, baseLoginFragment0);  // id:container
        fragmentTransaction0.Kkk(baseLoginFragment0.getTitle());
        fragmentTransaction0.commitAllowingStateLoss();
    }

    public static ObjectAnimator aC(android.view.View view0) {
    }

    private void aXe() {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpCallback
    public void aXf() {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInCallback
    public void aXg() {
    }

    private void azU() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D005C;  // layout:activity_login
    }

    @Override  // com.dji.industry.pilot.login.UserInfoCallback
    public String getPassword() {
    }

    @Override  // com.dji.industry.pilot.login.UserInfoCallback
    public String getUserName() {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInCallback
    public void hd(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    public void jc(String s) {
    }

    private void jd(String s) throws Exception {
    }

    public static void lambda$C_PEOF1S6opIIdua312D4TY1l-M(LoginActivity loginActivity0) {
    }

    public static String lambda$dYs5lImGaNmNiT90UQRRlJZj78Q(LoginActivity loginActivity0, Throwable throwable0) {
    }

    public static void lambda$wO1mBlctCETT-Hl_Pfrstvkuf7U(LoginActivity loginActivity0, String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        if(this.eOA) {
            this.qp(-1);
            return;
        }
        if(this.getCallingActivity() != null) {
            this.qp(0);
            return;
        }
        if(this.eOz) {
            this.finish();
            return;
        }
        Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this, true);
    }

    public void onClickRefresh() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        ButterKnife.bind(this);
        this.Uk();
        this.eOs.onStart();
        Intent intent0 = this.getIntent();
        this.ezd = intent0.getStringExtra("extra_user_name");
        this.eOw = intent0.getStringExtra("extra_password");
        int v = 0;
        this.eOz = intent0.getBooleanExtra("from_splash", false);
        this.eOA = intent0.getBooleanExtra("from_active", false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.getSupportFragmentManager();
        this.mToolBarLogInBtn.setVisibility((AndUtil.TF() ? 8 : 0));
        TextView textView0 = this.mToolBarSignUpTv;
        if(AndUtil.TF()) {
            v = 8;
        }
        textView0.setVisibility(v);
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getFragments().isEmpty()) {
            FragmentTransaction fragmentTransaction0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
            this.eOB = SignInFragment.aXK();
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A02D0, this.eOB, "SignInFragment");  // id:container
            fragmentTransaction0.commitAllowingStateLoss();
        }
        else {
            Fragment fragment0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Illllllllllllllllllllllllllll("SignInFragment");
            if(fragment0 == null) {
                FragmentTransaction fragmentTransaction1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
                for(Object object0: this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getFragments()) {
                    fragmentTransaction1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)object0));
                }
                this.eOB = SignInFragment.aXK();
                fragmentTransaction1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A02D0, this.eOB, "SignInFragment");  // id:container
                fragmentTransaction1.commitAllowingStateLoss();
            }
            else {
                this.eOB = (SignInFragment)fragment0;
            }
        }
        this.eOB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LoginActivity.C_PEOF1S6opIIdua312D4TY1l-M(this));
        this.eOx = ObjectAnimator.ofFloat(this.mLoginRefreshBtn, "Rotation", new float[]{0.0f, 60.0f, 120.0f, 180.0f, 240.0f, 300.0f, 360.0f}).setDuration(1000L);
        this.eOx.setInterpolator(new AccelerateDecelerateInterpolator());
        this.eOx.setRepeatCount(-1);
        this.eOx.setRepeatMode(1);
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    void onSignInClick() {
    }

    @OnClick({0x7F0A0F98})  // id:toolbar_sign_up
    void onSignUpClick() {
        if(this.eOB != null && (this.eOB.isVisible())) {
            this.eOB.onSignUpBtnClick();
        }
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    public void qp(int v) {
    }
}

