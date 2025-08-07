package com.dji.industry.pilot.gdpr;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.gdpr.fragment.PrivacyManagerFragment;
import com.dji.industry.pilot.gdpr.fragment.PrivacyPermsFragment;
import com.dji.industry.pilot.gdpr.fragment.PrivacyProdImprvFragment;
import com.dji.industry.pilot.gdpr.fragment.PrivacyWebFragment;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.view.web.CommonWebFragment.OnSetActivityTitleListener;

public class PrivacyAuthActivity extends ThemedActivity implements CompoundButton.OnCheckedChangeListener, View, OnSetActivityTitleListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AuthPageState extends Enum {
        public static final enum AuthPageState eDd;
        public static final enum AuthPageState eDe;
        public static final enum AuthPageState eDf;
        public static final enum AuthPageState eDg;
        public static final enum AuthPageState eDh;
        private static final AuthPageState[] eDi;

        static {
        }

        private AuthPageState(String s, int v) {
        }

        public static AuthPageState valueOf(String s) {
        }

        public static AuthPageState[] values() {
            return (AuthPageState[])AuthPageState.eDi.clone();
        }
    }

    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    Presenter eCU;
    private PrivacyWebFragment eCV;
    private PrivacyManagerFragment eCW;
    private PrivacyPermsFragment eCX;
    private PrivacyProdImprvFragment eCY;
    private final String[] eCZ;
    private static final String eDa;
    private boolean eDb;
    private AuthPageState eDc;
    CheckBox mAuthorizationChk;
    RelativeLayout mImprovementLayout;
    Button mNextButton;
    TextView mPrivacyPolicyTv;
    TextView mTitleTv;
    Toolbar toolbar;

    private void IN() {
    }

    public static Intent Llllllllll(Context context0) {
        return new Intent(context0, PrivacyAuthActivity.class);
    }

    private void Q(android.view.View view0) {
        if(this.eDc == AuthPageState.eDf) {
            this.aQQ();
            return;
        }
        if(this.eDc == AuthPageState.eDe) {
            this.setResult(-1);
            this.finish();
            return;
        }
        if(this.eDc == AuthPageState.eDd) {
            this.azT();
            this.aQQ();
        }
    }

    private void Vm() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    private void aQO() {
    }

    private void aQP() {
        this.eDc = AuthPageState.eDd;
        this.toolbar.setNavigationIcon(null);
        this.mAuthorizationChk.setVisibility(8);
        this.go(true);
        this.mNextButton.setText(0x7F110BD8);  // string:gdpr_authorization_set_up "One-click Authorization"
        this.setActivityTitle(AndUtil.iY(0x7F110BD9));  // string:gdpr_authorization_title "Authorization Application"
    }

    private void aQQ() {
    }

    private void aQR() {
    }

    private void aQS() {
    }

    private void aQT() {
    }

    private void aQU() {
    }

    private void aQV() {
    }

    private void azT() {
    }

    @Override  // android.app.Activity
    public void finish() {
        PrivacyAuthManager.getInstance().aQA();
        super.finish();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0042;  // layout:activity_authorization
    }

    private void go(boolean z) {
    }

    private void gp(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    private void k(Boolean boolean0) throws Exception {
    }

    public static void lambda$8BMBf67C1vDKr4kjyVROuY-g_ao(PrivacyAuthActivity privacyAuthActivity0, android.view.View view0) {
        privacyAuthActivity0.Q(view0);
    }

    public static void lambda$BksINAL4TZ-BpGt7gDZVZvqjZ5s(PrivacyAuthActivity privacyAuthActivity0, Boolean boolean0) {
    }

    public static void lambda$LIEQ26oxF57Fa7UOg9JfMFGVvi8(PrivacyAuthActivity privacyAuthActivity0) {
    }

    public static void lambda$XkeSfEGjvwNM3nodRIh3aFv6cDU(PrivacyAuthActivity privacyAuthActivity0, boolean z) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public android.view.View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        return super.onCreateView(s, context0, attributeSet0);
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    public void onEventAuthCheckFinish(Boolean boolean0) {
    }

    public void onGeneralDataChange(PrivacyDataEvent privacyDataEvent0) {
    }

    public void onImprovementBtnClick(android.view.View view0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return keyEvent0.getKeyCode() == 4 ? true : super.onKeyDown(v, keyEvent0);
    }

    public void onNextBtnClick(android.view.View view0) {
    }

    public void onPrivacyPolicyClick() {
    }

    @Override  // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle0) {
        super.onRestoreInstanceState(bundle0);
        if(this.eDc == AuthPageState.eDd) {
            this.go(true);
        }
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.view.web.CommonWebFragment$OnSetActivityTitleListener
    public void setActivityTitle(String s) {
    }

    class com.dji.industry.pilot.gdpr.PrivacyAuthActivity.1 {
        static final int[] ezE;

        static {
            com.dji.industry.pilot.gdpr.PrivacyAuthActivity.1.ezE = new int[PrivacyDataType.values().length];
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthActivity.1.ezE[PrivacyDataType.ESTIMATED_LOCATION.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

