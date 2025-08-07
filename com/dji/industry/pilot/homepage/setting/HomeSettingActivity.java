package com.dji.industry.pilot.homepage.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.gdpr.fragment.PrivacyManagerFragment;
import com.dji.industry.pilot.gdpr.fragment.PrivacyWebFragment;
import com.dji.industry.pilot.homepage.menu.LDMSettingFragment;
import com.dji.industry.pilot.homepage.menu.dataprotection.fragments.DataProtectionFragment;
import com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment;
import com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheFragment;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.UrlUtils;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import dji.sdk.sdkmanager.LDMManager.LDMCallback;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;

public class HomeSettingActivity extends ThemedActivity implements View {
    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    Presenter eKf;
    private List eKg;
    private HomeSettingItemModel eKh;
    private HomeSettingListAdapter eKi;
    private DataProtectionFragment eKj;
    private PrivacyManagerFragment eKk;
    private PrivacyWebFragment eKl;
    private PrivacyWebFragment eKm;
    private LDMSettingFragment eKn;
    private AboutFragment eKo;
    private ClearCacheFragment eKp;
    private static final int[] eKq;
    private static final int[] eKr;
    private static boolean eKs;
    private static final int eKt;
    ImageView mAvatarIconView;
    FrameLayout mFragmentContainer;
    android.view.View mHomeDivider;
    android.view.View mHomeMenuHeader;
    android.view.View mHorizontalDivider;
    Button mLogoutBtn;
    RecyclerView mRecyclerView;
    Toolbar mToolbar;
    TextView mUserInfoTv;
    android.view.View mVerticalDivider;

    static {
    }

    public HomeSettingActivity() {
        this.eKg = new ArrayList();
    }

    private void L(Boolean boolean0) throws Exception {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Uk() {
    }

    public void Wwwwwwwwwwww(int[] arr_v) {
        HomeSettingActivity.eKs = true;
        for(int v = 0; v < HomeSettingActivity.eKq.length; ++v) {
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                int v2 = arr_v[v1];
                if(HomeSettingActivity.eKq[v] == v2) {
                    HomeSettingActivity.eKr[v] = v2;
                }
            }
        }
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
    }

    static HomeSettingListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
        return homeSettingActivity0.eKi;
    }

    static HomeSettingItemModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0) {
    }

    static HomeSettingItemModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingActivity homeSettingActivity0, HomeSettingItemModel homeSettingItemModel0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$View
    public void aRG() {
    }

    public void aTC() {
        if(HomeSettingActivity.eKs) {
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; true; ++v) {
                int[] arr_v = HomeSettingActivity.eKr;
                if(v >= arr_v.length) {
                    break;
                }
                if(arr_v[v] != -1 && this.eKg.size() > v) {
                    arrayList0.add(this.eKg.get(v));
                }
            }
            this.eKg.clear();
            this.eKg.addAll(arrayList0);
        }
    }

    private int aTD() {
    }

    private void aTE() {
        this.eKj = new DataProtectionFragment();
        this.eKk = new PrivacyManagerFragment();
        this.eKk.gt(true);
        this.eKk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HomeSettingActivity.QXKpb5-WgJUL0x5bz8CW3aHHGcI(this));
        this.eKl = PrivacyWebFragment.Ooooooo(AndUtil.iY(0x7F110BD7), UrlUtils.bOU());  // string:gdpr_auth_title_terms_of_use "User Agreement"
        this.eKm = PrivacyWebFragment.Ooooooo(AndUtil.iY(0x7F11101E), UrlUtils.afe());  // string:home_menu_title_help "Contact Us"
        this.eKn = new LDMSettingFragment();
        this.eKo = AboutFragment.qn(1);
        this.eKp = new ClearCacheFragment();
        FragmentTransaction fragmentTransaction0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.jY();
        int v = ((HomeSettingItemModel)this.eKg.get(0)).getTag();
        if(HomeSettingActivity.eKs) {
            v = this.aTD();
        }
        Fragment fragment0 = this.nf(v);
        if(fragment0 != null) {
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A057F, fragment0);  // id:home_setting_fragment_container
        }
        fragmentTransaction0.commitAllowingStateLoss();
    }

    private void aTF() {
    }

    private void aTG() {
    }

    private void aTH() {
    }

    private void aTI() {
    }

    private void aTJ() {
        int v = AndUtil.OO00000(this);
        if(!AndUtil.TF()) {
            this.mFragmentContainer.setVisibility(8);
            this.mVerticalDivider.setVisibility(8);
            LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)this.mHomeDivider.getLayoutParams();
            constraintLayout$LayoutParams0.width = v;
            this.mHomeDivider.setLayoutParams(constraintLayout$LayoutParams0);
            LayoutParams constraintLayout$LayoutParams1 = (LayoutParams)this.mRecyclerView.getLayoutParams();
            constraintLayout$LayoutParams1.width = v;
            this.mRecyclerView.setLayoutParams(constraintLayout$LayoutParams1);
            LayoutParams constraintLayout$LayoutParams2 = (LayoutParams)this.mHomeMenuHeader.getLayoutParams();
            constraintLayout$LayoutParams2.width = v;
            this.mHomeMenuHeader.setLayoutParams(constraintLayout$LayoutParams2);
            LayoutParams constraintLayout$LayoutParams3 = (LayoutParams)this.mHorizontalDivider.getLayoutParams();
            constraintLayout$LayoutParams3.width = v;
            this.mHorizontalDivider.setLayoutParams(constraintLayout$LayoutParams3);
            LayoutParams constraintLayout$LayoutParams4 = (LayoutParams)this.mLogoutBtn.getLayoutParams();
            constraintLayout$LayoutParams4.width = v;
            this.mLogoutBtn.setLayoutParams(constraintLayout$LayoutParams4);
        }
    }

    private void aTK() {

        class com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2 implements LDMCallback {
            final HomeSettingActivity eKu;

            com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2(HomeSettingActivity homeSettingActivity0) {
            }

            @Override  // dji.sdk.sdkmanager.LDMManager$LDMCallback
            public void onLDMEnabledChange(boolean z) {

                class com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2.1 implements Consumer {
                    final com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2 eKv;

                    com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2.1() {
                        com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2.this = homeSettingActivity$20;
                        super();
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }

            @Override  // dji.sdk.sdkmanager.LDMManager$LDMCallback
            public void onLDMSupportedChange(boolean z) {
                CompositeDisposable compositeDisposable0 = this.eKu.mCompositeDisposable;
                Scheduler scheduler0 = AndroidSchedulers.eiu();
                com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2.2 homeSettingActivity$2$20 = new Consumer() {
                    final com.dji.industry.pilot.homepage.setting.HomeSettingActivity.2 eKv;

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                };
                compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.just(Boolean.valueOf(z)).subscribeOn(scheduler0).subscribe(homeSettingActivity$2$20));
            }
        }

    }

    private void aTL() {
    }

    private void az(android.view.View view0) {
    }

    private void gZ(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$View
    public void iD(String s) {
        this.mUserInfoTv.setText(s);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
        super.initializeInjector();
        DaggerHomeSettingComponent.aTA().Kkkkkkkk(this.getAppComponent()).Kkkkkkkkkkkkkkkkkkkkkkkkk(this.getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new HomeSettingModule(this)).aTB().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$FSjtwmKXbmI8PmawMiGtEASIW9Y(HomeSettingActivity homeSettingActivity0, Boolean boolean0) {
    }

    public static void lambda$QXKpb5-WgJUL0x5bz8CW3aHHGcI(HomeSettingActivity homeSettingActivity0, boolean z) {
    }

    public static void lambda$QmEjn3E1MmnqQdL76qTp5LE1r5I(HomeSettingActivity homeSettingActivity0, int v) {
    }

    private Fragment nf(int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftConnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
        if(this.isNeedStop) {
            super.onDestroy();
            return;
        }
        Presenter homeSettingContract$Presenter0 = this.eKf;
        if(homeSettingContract$Presenter0 != null) {
            homeSettingContract$Presenter0.onStop();
        }
        this.aTL();
        super.onDestroy();
    }

    private void qh(int v) {
    }

    private void qi(int v) {
    }

    private void qj(int v) {
    }

    private void qk(int v) {
    }

    public void signOut() {

        class com.dji.industry.pilot.homepage.setting.HomeSettingActivity.1 implements OnClickListener {
            final HomeSettingActivity eKu;

            com.dji.industry.pilot.homepage.setting.HomeSettingActivity.1() {
                HomeSettingActivity.this = homeSettingActivity0;
                super();
            }

            private void Ccccccccccc(Boolean boolean0) throws Exception {
                HomeSettingActivity.this.hideLoadingDialog();
                if(boolean0.booleanValue()) {
                    HomeSettingActivity.this.eKf.aTN();
                    new SimpleEvent("user_sign_out", Boolean.valueOf(true)).send();
                    HomeSettingActivity.this.onBackPressed();
                    HomeSettingActivity.this.aRG();
                }
            }

            private void Sssssss(Throwable throwable0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            public static void lambda$NlitjCuG1FpPkL5JiHLcI4shtnU(com.dji.industry.pilot.homepage.setting.HomeSettingActivity.1 homeSettingActivity$10, Throwable throwable0) {
            }

            public static void lambda$c_E9p_QicEUoEuI6Y4XEu7BggIA(com.dji.industry.pilot.homepage.setting.HomeSettingActivity.1 homeSettingActivity$10, Boolean boolean0) {
                homeSettingActivity$10.Ccccccccccc(boolean0);
            }
        }

    }
}

