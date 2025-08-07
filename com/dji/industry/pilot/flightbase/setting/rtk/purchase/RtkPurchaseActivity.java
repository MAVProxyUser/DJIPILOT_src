package com.dji.industry.pilot.flightbase.setting.rtk.purchase;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import butterknife.OnClick;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.WebviewActivity;
import com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPlanDescWidget.ActivateEvent;
import com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPlanDescWidget;
import com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPlanViewModel;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.rtk.NetworkServiceAccountState;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;

public class RtkPurchaseActivity extends ThemedActivity implements View {
    public static class RefreshEvent {
    }

    private static final String TAG;
    private static final int ewA;
    private static final String ewB;
    private String ewC;
    Presenter ewD;
    public static final String ewz;
    TextView mActiveContent;
    LinearLayout mActiveContentView;
    TextView mActiveTime;
    TextView mBuyBtn;
    private CommonLoadingDialog mLoadingDialog;
    TextView mNotBuyTv;
    RtkPlanDescWidget mPlanAWg;
    RtkPlanDescWidget mPlanBWg;
    TextView mRcSnTv;
    TextView mRtkRtcmContent;
    Toolbar mToolbar;

    static {
    }

    private static void Kkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void SY() {
    }

    private void Uk() {
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setBackgroundColor(this.getResources().getColor(0x7F06034E));  // color:toolbar_bg_black
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            final RtkPurchaseActivity ewE;

            {
                RtkPurchaseActivity.this = rtkPurchaseActivity0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseActivity rtkPurchaseActivity0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPlanViewModel rtkPlanViewModel0) {

        class com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.2 implements Runnable {
            final RtkPurchaseActivity ewE;
            final RtkPlanViewModel ewF;

            com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.2(RtkPurchaseActivity rtkPurchaseActivity0, RtkPlanViewModel rtkPlanViewModel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPlanViewModel rtkPlanViewModel0) {
        this.mPlanAWg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, rtkPlanViewModel0);
        this.mPlanBWg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, rtkPlanViewModel0);
        LogUtil.d("RTKSET", "refreshPlanState isRtcmOpen: " + rtkPlanViewModel0.evH + " planA: " + rtkPlanViewModel0.evF.toString() + " \n PlanB: " + rtkPlanViewModel0.evG.toString());
        this.mNotBuyTv.setVisibility((rtkPlanViewModel0.aNm() == NetworkServiceAccountState.BOUND ? 8 : 0));
        if((rtkPlanViewModel0.evG.aNs()) && !rtkPlanViewModel0.evG.isExpired() || ("00000000000000".equals(this.ewC))) {
            this.mBuyBtn.setEnabled(false);
            this.mBuyBtn.setTextColor(AndUtil.jb(0x7F060084));  // color:color_btn_gray
        }
        else {
            this.mBuyBtn.setEnabled(true);
            this.mBuyBtn.setTextColor(AndUtil.jb(0x7F060389));  // color:white
        }
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_rtk_refresh_plan", new RefreshEvent());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void aLb() {
        if(this.mLoadingDialog != null && (this.mLoadingDialog.isShowing())) {
            this.mLoadingDialog.dismiss();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void aNW() {
    }

    private void aNX() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void aNY() {
    }

    private void aNZ() {
    }

    private void aOa() {

        class com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.3 implements SingleButtonCallback {
            final RtkPurchaseActivity ewE;

            com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.3() {
                RtkPurchaseActivity.this = rtkPurchaseActivity0;
                super();
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.4 implements SingleButtonCallback {
            final RtkPurchaseActivity ewE;

            com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.4(RtkPurchaseActivity rtkPurchaseActivity0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void aOb() {

        class com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.5 implements SingleButtonCallback {
            final RtkPurchaseActivity ewE;

            com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.5(RtkPurchaseActivity rtkPurchaseActivity0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    public void checkBuyPlan() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public Context getContext() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void iT(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$View
    public void ij(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isFullscreenTheme() {
        return true;
    }

    private boolean isNetworkAvailable() {
    }

    public static void lambda$Cg4XT7P5CWNK8M-HJtNhglv_CJg(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$_8cN1hJ-sQWJ3GtSimVE7l-wZ2U(RtkPurchaseActivity rtkPurchaseActivity0, NetworkServicePlanType networkServicePlanType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$iG8je81gprV2dfIuLHOClDd9Pl8(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$p9JchfyatKH2XntXxP1DKcZF2OA(RtkPurchaseActivity rtkPurchaseActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Subscribe(tags = {@Tag("tag_rtk_plan_activate")}, thread = EventThread.MAIN_THREAD)
    public void onEventActivatePlan(ActivateEvent rtkPlanDescWidget$ActivateEvent0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPlanDescWidget$ActivateEvent0.evE.aNq());
    }

    @OnClick({0x7F0A0C00})  // id:rtk_purchase_province_btn
    public void showProvince() {
        this.startActivity(WebviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getApplication(), "List of Provinces", "https://www.qxwz.com/map-cover.html"));
    }
}

