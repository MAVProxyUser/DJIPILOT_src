package com.dji.industry.pilot.upgrade2.firmware;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.upgrade.check.widget.UpgradeSelfDialog;
import com.dji.industry.pilot.upgrade2.firmware.adapters.ComponentVersionAdapter;
import com.dji.industry.pilot.upgrade2.firmware.behaviors.HeaderBehavior;
import com.dji.industry.pilot.upgrade2.firmware.view.FirmwareUpgradeComponentView;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.google.android.material.appbar.AppBarLayout;
import dji.upgrade.component.firmware.model.ComponentType;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.List;

public class FirmwareUpgradeActivity extends AppActivity implements View {
    private static final String gAU;
    Presenter gAV;
    private SimpleDialog gAW;
    private ComponentVersionAdapter gAX;
    private boolean gAY;
    private boolean gAZ;
    private SimpleDialog gsj;
    private SimpleDialog gsk;
    private static final SimpleDateFormat gtN;
    private SimpleDialog gvN;
    private SimpleDialog gxA;
    private boolean gxG;
    private static final int gxu;
    private SimpleDialog gxw;
    private SimpleDialog gxx;
    private SimpleDialog gxy;
    private SimpleDialog gxz;
    AppBarLayout mAppBarLayout;
    TextView mAutoUpgradeTips;
    NestedScrollView mAutoUpgradeWrapper;
    TextView mCancelDownloadBtn;
    FirmwareUpgradeCheckingStateView mCheckingStateView;
    private CompositeDisposable mCompositeDisposable;
    FirmwareUpgradeComponentView mMultiComponentView;
    TextView mPrepareTipsView;
    ProgressBar mProgressBar;
    TextView mProgressingTipsView;
    FirmwareUpgradeComponentView mSingleComponentView;
    Button mStartUpgradeBtn;
    Toolbar mToolbar;
    android.view.View mTutorialMaskView;
    android.view.View mUpgradeContainer;
    TextView mUpgradePercentView;
    Group mUpgradePrepareGroup;
    Group mUpgradeProgressGroup;
    TextView mUpgradeProgressStateView;
    android.view.View mVersionContainer;
    RecyclerView mVersionListRecyclerView;

    static {
    }

    private void Illll(DialogInterface dialogInterface0) {
    }

    private void Illllll(DialogInterface dialogInterface0) {
    }

    private void Illlllll(DialogInterface dialogInterface0) {
    }

    private void Illllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllll(DialogInterface dialogInterface0) {
        this.gxx = null;
    }

    private void Illllllllllll(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public Single Kkkkkkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    private static void Llllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Lllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Llllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Ooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Oooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Oooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Oooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ooooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Ss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Sss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Vm() {
    }

    private boolean Wwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(android.view.View view0, MotionEvent motionEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppBarLayout appBarLayout0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, SingleEmitter singleEmitter0) throws Exception {
        new Builder(this).ad(false).Kkkkkkkkk(s).Kkkkkkkk(s1).Kkkkkk(s2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FirmwareUpgradeActivity.LQTDrzealD2rypIk7GN5W8qGFfw(singleEmitter0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FirmwareUpgradeActivity.XgwA_QsVFA38PNtp5mq8E2NvgAU(singleEmitter0)).QY().show();
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel upgradeViewModel0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void bFA() {
    }

    private void bFP() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void bJm() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void bJn() {
    }

    private void bLQ() {
    }

    private boolean bLR() {
    }

    private void cR(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void cX(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void cY(List list0) {
        this.gAX.setNewData(list0);
        this.gAX.notifyDataSetChanged();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    private void kX(boolean z) {
    }

    private void kY(boolean z) {
        Behavior coordinatorLayout$Behavior0 = ((LayoutParams)this.mAppBarLayout.getLayoutParams()).getBehavior();
        if((coordinatorLayout$Behavior0 instanceof HeaderBehavior)) {
            ((HeaderBehavior)coordinatorLayout$Behavior0).setEnable(z);
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lH(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lI(String s) {

        class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.1 implements View.OnClickListener {
            final FirmwareUpgradeActivity gBa;

            com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.1(FirmwareUpgradeActivity firmwareUpgradeActivity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
                if(this.gBa.mAutoUpgradeWrapper.getVisibility() == 0) {
                    this.gBa.mAutoUpgradeWrapper.setVisibility(8);
                    return;
                }
                this.gBa.mAutoUpgradeWrapper.setVisibility(0);
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lJ(String s) {
    }

    public static void lambda$4C200hux21egnOEqVSjF14syL2w(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static boolean lambda$4OUooQrRHqH1S9_ojwAZLTLn00E(FirmwareUpgradeActivity firmwareUpgradeActivity0, android.view.View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$6SFONZWDl3rfLJu15RpJKfCkKoU(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$74xKqJQeZM_k69xI_ne3s3r1B7k(FirmwareUpgradeActivity firmwareUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$8NsAetp6iymiFq2D_J5XZSvw1a0(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$E21_-3Vr4HOM_8keyRCRflCVXD8(FirmwareUpgradeActivity firmwareUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$LQTDrzealD2rypIk7GN5W8qGFfw(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$PpogyaDfzmwYDaRU55jnu_mp4aY(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$R_AAdIbP3dwDZFFGcBVMpX0bRQg(FirmwareUpgradeActivity firmwareUpgradeActivity0, String s, String s1, String s2, SingleEmitter singleEmitter0) {
    }

    public static void lambda$T0js7x1eYuxlx8kPlnxDj4-UtpY(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
        firmwareUpgradeActivity0.Illlllllll(dialogInterface0);
    }

    public static void lambda$U9oYRDUeOSvos9mBv5_u_kY5u38(FirmwareUpgradeActivity firmwareUpgradeActivity0, AppBarLayout appBarLayout0, int v) {
    }

    public static void lambda$UuDfOc3sRaPHFn7CJvalQLnSBtY(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$XgwA_QsVFA38PNtp5mq8E2NvgAU(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$foIR4XDcIdXcbEEmYDcdPKnc9TA(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$hIWyuo_lGAGjknzZCUKUCoOJAcg(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
        firmwareUpgradeActivity0.Illlllllllll(dialogInterface0);
    }

    public static void lambda$i_c_4TzzLMG_jLMcL0jQdBmNrvc(FirmwareUpgradeActivity firmwareUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        firmwareUpgradeActivity0.Oooo(materialDialog0, dialogAction0);
    }

    public static void lambda$ioNrPs4DRfLON_m--rLSWT3cb7k(FirmwareUpgradeActivity firmwareUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ivM-5UIxG8jOb1-gpmEs6eSGWRI(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$ksMGBEBT8NkdypN_bTKZ71U8DbA(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$l0i5xD-C-ucjvZkatGmy_3Pjskg(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$mPr_wMvE8sa0mUdEcUDuwKxts3U(FirmwareUpgradeActivity firmwareUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$r5fCZodwO2wIyEuBlmv41oeuReo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$tWIjPyWJm2vV5iHuwy29MHg68ms(FirmwareUpgradeActivity firmwareUpgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$vSs2bdW_S2J8j19yzlA2sV99ma4(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$wfrauXC1KeJNfjN_Popc-eQytp0(FirmwareUpgradeActivity firmwareUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lc(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lu(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$View
    public void lv(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @OnClick({0x7F0A022A})  // id:cancel_download
    public void onClickCancelDownload(android.view.View view0) {
        if(this.gxz == null) {
            this.gxz = new Builder(this).gj(0x7F111F4C).gs(0x7F111F48).gA(0x7F111F47).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FirmwareUpgradeActivity.ioNrPs4DRfLON_m--rLSWT3cb7k(this)).QY();  // string:upgrade2_cancel_download_tips "Cancel download?"
        }
        if(!this.gxz.isShowing()) {
            this.gxz.show();
        }
    }

    public void onClickStartUpgrade(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.Vm();
        this.bLQ();
        this.mTutorialMaskView.setVisibility((this.bLR() ? 0 : 8));
        this.mAppBarLayout.addOnOffsetChangedListener(new -..Lambda.FirmwareUpgradeActivity.U9oYRDUeOSvos9mBv5_u_kY5u38(this));
        Behavior coordinatorLayout$Behavior0 = ((LayoutParams)this.mAppBarLayout.getLayoutParams()).getBehavior();
        if((coordinatorLayout$Behavior0 instanceof HeaderBehavior)) {
            ((HeaderBehavior)coordinatorLayout$Behavior0).setOnTouchListener(new -..Lambda.FirmwareUpgradeActivity.4OUooQrRHqH1S9_ojwAZLTLn00E(this));
        }
        this.gAV.onStart();
        UpgradeSelfDialog.kI(true);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2 {
        static final int[] gxJ;

        static {
            com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ = new int[UpgradeViewState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.IDEL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.INITIALIZING.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.CHECKING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.NEED_UPGRADE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.NEED_FORCE_UPGRADE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.NOT_SUPPORT_UPGRADE.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.PRODUCT_CONNECT_CLOSE.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.DOWNLOAD_START.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.DOWNLOADING.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.DOWNLOAD_SUCCESS.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.TRANSFERRING.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.TRANSFER_SUCCESS.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.UPGRADE_START.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.UPGRADING.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.DOWNLOAD_FAIL.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.UPGRADE_FAIL.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.TRANSFER_FAILED.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.UPGRADE_SUCCESS.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeActivity.2.gxJ[UpgradeViewState.UP_TO_DATE.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

