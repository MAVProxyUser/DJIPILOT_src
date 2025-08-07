package com.dji.industry.pilot.upgrade2.check.banner;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.upgrade2.check.banner.dagger.DaggerUpgradeTipBannerComponent.Builder;
import com.dji.industry.pilot.upgrade2.check.banner.dagger.DaggerUpgradeTipBannerComponent;
import com.dji.industry.pilot.upgrade2.check.banner.dagger.UpgradeTipBannerModule;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.upgrade.component.firmware.model.ComponentType;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

public class UpgradeTipBannerView extends ConstraintLayout implements View {
    public static class MyClickableSpan extends ClickableSpan implements View.OnClickListener {
        private final View.OnClickListener gyQ;
        private int gyR;

        public MyClickableSpan(View.OnClickListener view$OnClickListener0, int v) {
            this.gyR = 0;
            this.gyQ = view$OnClickListener0;
            this.gyR = v;
        }

        @Override  // android.text.style.ClickableSpan, android.view.View$OnClickListener
        public void onClick(android.view.View view0) {
        }

        @Override  // android.text.style.ClickableSpan
        public void updateDrawState(TextPaint textPaint0) {
        }
    }

    private static final String TAG;
    Presenter gyN;
    private Disposable gyO;
    TextView mArrowImageView;
    ProgressBar mPgsView;
    TextView mTipDescView;
    TextView mTipMcAndAcUpgradeSync;
    TextView mTipVersionView;
    ImageView mUpgradeNotifyIcon;

    static {
        UpgradeTipBannerView.TAG = "UpgradeTipBannerView";
    }

    public UpgradeTipBannerView(Context context0) {
    }

    public UpgradeTipBannerView(Context context0, AttributeSet attributeSet0) {
    }

    public UpgradeTipBannerView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(0x7F0D0326, this, true);  // layout:upgrade_tip_banner_view
        ButterKnife.bind(this);
        this.mTipDescView.setVisibility(8);
        this.mTipMcAndAcUpgradeSync.setVisibility(8);
        this.mArrowImageView.setVisibility(8);
        this.mUpgradeNotifyIcon.setVisibility(8);
        this.atQ();
    }

    private void Oooooooooo(Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewState upgradeViewState0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0, android.view.View view0) {
        if(componentType0 == ComponentType.BATTERY_BOX) {
            Navigator.aT(this.getContext());
            return;
        }
        Navigator.aA(this.getContext());
    }

    @Override  // com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerViewContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel upgradeViewModel0) {
        if(upgradeViewModel0 == null) {
            return;
        }
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gyO);
        UpgradeViewState upgradeViewState0 = upgradeViewModel0.bMu();
        int v = upgradeViewModel0.getProgress();
        switch(com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerView.2.gxJ[upgradeViewState0.ordinal()]) {
            case 1: {
                this.setVisibility(8);
                return;
            }
            case 2: {
                this.setVisibility(0);
                this.mPgsView.setVisibility(0);
                this.mTipVersionView.setText(0x7F111F91);  // string:upgrade_checking_version_start "Collecting version information…"
                this.mTipVersionView.setVisibility(0);
                this.mArrowImageView.setVisibility(8);
                return;
            }
            case 3: {
                this.setVisibility(0);
                this.gyO = Observable.interval(1L, TimeUnit.SECONDS).map(new Function() {
                    private int count;
                    final UpgradeTipBannerView gyP;

                    public Integer IIlllllll(Long long0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }
                }).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.UpgradeTipBannerView.9J_D2Qn-I1_FoDBI4ZsniDqBcMQ(this));
                this.mArrowImageView.setVisibility(8);
                return;
            }
            case 4: 
            case 5: {
                this.bKa();
                this.mArrowImageView.setVisibility(8);
                return;
            }
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                this.mArrowImageView.setVisibility(0);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeViewState0, v);
                return;
            }
            case 11: {
                this.mTipVersionView.setVisibility(0);
                this.mArrowImageView.setVisibility(8);
                this.mTipVersionView.setText(0x7F111FF6);  // string:upgrade_tip_finish "Update Successful"
                TimeUnit timeUnit0 = TimeUnit.SECONDS;
                Scheduler scheduler0 = AndroidSchedulers.eiu();
                -..Lambda.UpgradeTipBannerView.jWzLil0D5nfWDeOY4-CNmU5mFJQ -$$Lambda$UpgradeTipBannerView$jWzLil0D5nfWDeOY4-CNmU5mFJQ0 = new -..Lambda.UpgradeTipBannerView.jWzLil0D5nfWDeOY4-CNmU5mFJQ(this);
                this.gyO = Observable.just(Boolean.valueOf(true)).delay(5L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$UpgradeTipBannerView$jWzLil0D5nfWDeOY4-CNmU5mFJQ0);
                return;
            }
            case 12: {
                this.mTipVersionView.setText(0x7F111FF5);  // string:upgrade_tip_fails "Failed to update."
                this.mTipVersionView.setVisibility(0);
                return;
            }
            case 13: {
                this.mTipVersionView.setText(0x7F111FF3);  // string:upgrade_tip_download_failed "Failed to download firmware."
                this.mTipVersionView.setVisibility(0);
                return;
            }
            default: {
                return;
            }
        }
    }

    private void atQ() {
        Builder daggerUpgradeTipBannerComponent$Builder0 = DaggerUpgradeTipBannerComponent.bKb();
        UpgradeTipBannerModule upgradeTipBannerModule0 = new UpgradeTipBannerModule(this);
        daggerUpgradeTipBannerComponent$Builder0.Illlllllll(((PilotApplication)Pandora.getContext().getApplicationContext()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeTipBannerModule0).bKc().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void bKa() {
    }

    private void cN(Boolean boolean0) throws Exception {
        this.setVisibility(8);
    }

    public static void lambda$9J_D2Qn-I1_FoDBI4ZsniDqBcMQ(UpgradeTipBannerView upgradeTipBannerView0, Integer integer0) {
    }

    public static void lambda$A3Jbx6q-BKOttJ3HGvxIm15L1iE(UpgradeTipBannerView upgradeTipBannerView0, ComponentType componentType0, android.view.View view0) {
    }

    public static void lambda$jWzLil0D5nfWDeOY4-CNmU5mFJQ(UpgradeTipBannerView upgradeTipBannerView0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.gyN.onStart();
    }

    @OnClick({0x7F0A1057})  // id:upgrade_arrow
    public void onClickDetail() {
        if(this.gyN.bJT() == ComponentType.BATTERY_BOX) {
            Navigator.aT(this.getContext());
            return;
        }
        Navigator.aA(this.getContext());
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        if(!ProductTypeUtils.bOO()) {
            super.setVisibility(8);
            return;
        }
        super.setVisibility(v);
    }

    class com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerView.2 {
        static final int[] gxJ;

        static {
        }
    }

}

