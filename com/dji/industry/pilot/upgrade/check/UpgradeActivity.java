package com.dji.industry.pilot.upgrade.check;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.datareporter.reporter.UpgradeReporter;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeAnimatorPlayer;
import com.dji.industry.pilot.upgrade.check.widget.UpgradeSyncStepView;
import com.dji.industry.pilot.upgrade.check.widget.UpgradeSyncTab;
import com.mikepenz.iconics.IconicsColor;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.IconicsSize;
import com.mikepenz.iconics.typeface.library.googlematerial.GoogleMaterial.Icon;
import dji.dbox.upgrade.logics.DJIFirVerComparator.Callback;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.data.config.Dpad.DpadProductType;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.List;

public class UpgradeActivity extends ThemedActivity implements View.OnClickListener, View {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class State extends Enum {
        public static final enum State gsA;
        public static final enum State gsB;
        public static final enum State gsC;
        public static final enum State gsD;
        public static final enum State gsE;
        public static final enum State gsF;
        private static final State[] gsG;
        public static final enum State gsw;
        public static final enum State gsx;
        public static final enum State gsy;
        public static final enum State gsz;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
            return (State[])State.gsG.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class WAIT extends Enum {
        public static final enum WAIT gsH;
        public static final enum WAIT gsI;
        public static final enum WAIT gsJ;
        public static final enum WAIT gsK;
        public static final enum WAIT gsL;
        public static final enum WAIT gsM;
        private static final WAIT[] gsN;

        static {
        }

        private WAIT(String s, int v) {
        }

        public static WAIT valueOf(String s) {
        }

        public static WAIT[] values() {
        }
    }

    private SimpleDialog eEN;
    private SimpleDialog eNR;
    private static final String gse;
    Presenter gsf;
    private boolean gsg;
    private SimpleDialog gsh;
    private SimpleDialog gsi;
    private SimpleDialog gsj;
    private SimpleDialog gsk;
    private SimpleDialog gsl;
    private SimpleDialog gsm;
    private UpgradeAnimatorPlayer gsn;
    private boolean gso;
    private long gsp;
    private long gsq;
    private State gsr;
    public static String gss;
    ImageView mAnimationHeader;
    TextView mBtnOk;
    TextView mDowningDesTextView;
    private Handler mHandler;
    RelativeLayout mLayoutProgress;
    TextView mNewVerCodeView;
    TextView mPrepareTipView;
    TextView mPrepareToMcTipView;
    ImageView mProductIconView;
    TextView mProgressChildTextView;
    TextView mProgressTextView;
    ProgressBar mProgressViewBar;
    LinearLayout mStartHeader;
    RelativeLayout mSyncUpgradeContainer;
    UpgradeSyncStepView mSyncUpgradeStepView;
    UpgradeSyncTab mSyncUpgradeTab;
    TextView mSyncUpgradeTip;
    TextView mSyncVersionTip;
    TextView mUpgradeReleaseNote;
    TextView mVerSizeView;
    ImageView mVoiceImageView;
    ImageView mWaitImageView;
    private int progress;
    Toolbar toolbar;

    static {
    }

    public UpgradeActivity() {
        this.gsg = true;
        this.progress = 0;
        this.gso = false;
        this.gsp = 0L;
        this.gsq = 0L;
        this.gsr = State.gsw;
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    private void Illllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllllllllllll(DialogInterface dialogInterface0) {
        this.gsi = null;
        this.bFG();
    }

    private void Illllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllllllllllllll(DialogInterface dialogInterface0) {
        this.bFG();
    }

    private void Illllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void J(Throwable throwable0) throws Exception {
    }

    private static void O0(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void O00(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void O000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void O0000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void O00000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void O000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void OO0(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void OO00(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void OO000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void OO0000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void OO00000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
        this.bFM();
    }

    private static void OO000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void OO0000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void OO00000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void OO000000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Q(android.view.View view0) {
    }

    private void QQO(ObservableEmitter observableEmitter0) throws Exception {
        if(ServiceConfig.isLDMEnabled()) {
            ToastBox.iT(0x7F111527);  // string:nfz_ldm_message "Network connection required, please turn off local data 
                                      // mode first."
            observableEmitter0.onNext(Boolean.valueOf(false));
            return;
        }
        if(this.gsf.bGu()) {
            new Builder(this).fY(0x7F110104).gj(0x7F11200A).gs(0x7F111F89).ad(false).gA(0x7F1100E0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeActivity.H8mYA016rm0UM05it2beclHPeTI(observableEmitter0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeActivity.EVXKJQ1tVZWaKQY33oUhBsh9UwM(observableEmitter0)).QY().show();  // string:app_warning "Warning"
            return;
        }
        observableEmitter0.onNext(Boolean.valueOf(true));
    }

    public static Intent QQOOOO(Context context0) {
        return new Intent(context0, UpgradeActivity.class);
    }

    private static void QQOOOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void QQOOOOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void QQOOOOOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void QQOOOOOOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Vm() {
        this.setSupportActionBar(this.toolbar);
        this.toolbar.setPopupTheme(this.bzv());
        this.toolbar.setBackgroundColor(0);
        this.toolbar.setTitle(0x7F112005);  // string:upgrade_title "Firmware Update"
        IconicsDrawable iconicsDrawable0 = new IconicsDrawable(this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon.gmd_arrow_back).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.CN(this.getResources().getColor(0x7F060055)));  // color:black_transparent
        this.toolbar.setNavigationIcon(iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.Wwwwwwwwwwwwwwwww(Integer.valueOf(18))));
        this.toolbar.setNavigationOnClickListener(new -..Lambda.UpgradeActivity.gWw5Pg2vbXKaBAxjga0vit4lHE4(this));
        this.bxW();
        this.bxV();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeActivity upgradeActivity0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeActivity upgradeActivity0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WAIT upgradeActivity$WAIT0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State upgradeActivity$State0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0, DpadProductType dpadProductType0) {
    }

    private void aWY() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFA() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFB() {
    }

    private void bFC() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFD() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFE() {
    }

    private void bFF() {
    }

    private void bFG() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFH() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFI() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFJ() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFK() {
    }

    private void bFL() {
        int v = (DJIUpStatusHelper.bIE()) || (NetworkUtil.QQOOOOOOO(this)) ? 0x7F111FE3 : 0x7F111FF2;  // string:upgrade_offline_timeout "Connection timeout. Please retry connecting the 
                                                                                                       // aircraft or remote controller."
        new Builder(this).Kkkkkkkkk(AndUtil.iY(v)).gs(0x7F1100F4).gA(0x7F1100E0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.UpgradeActivity.NVx3cJ5jMdiVJQb2sTuWG99bsB4.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.UpgradeActivity.jSidS3GeLMsJnRycFeWFxPtqBAg.INSTANCE).QY().show();  // string:app_ok "OK"
    }

    private void bFM() {
    }

    private Observable bFN() {
        return Observable.create(new -..Lambda.UpgradeActivity._lzWUpbvbl3NVLccEzmGUNqGSME(this));
    }

    private void bFO() {
    }

    private void bFP() {
    }

    private void bFQ() {
        if(NetworkUtil.QQOOOOOOOO(this)) {
            this.bFB();
            return;
        }
        this.gsf.bGf();
    }

    private boolean bFR() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFS() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFT() {
        this.mHandler.post(new -..Lambda.UpgradeActivity.iV3kpdN8A75IHXgkn3mOS7lw0UA(this));
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFU() {
    }

    private void bFV() {
    }

    private void bFW() {

        class com.dji.industry.pilot.upgrade.check.UpgradeActivity.1 implements Callback {
            final UpgradeActivity gst;

            com.dji.industry.pilot.upgrade.check.UpgradeActivity.1() {
                UpgradeActivity.this = upgradeActivity0;
                super();
            }

            @Override  // dji.dbox.upgrade.logics.DJIFirVerComparator$Callback
            public void GU() {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeActivity upgradeActivity0) {
            }

            @Override  // dji.dbox.upgrade.logics.DJIFirVerComparator$Callback
            public void kC(boolean z) {
            }

            public static void lambda$b3D0fVK7VFe9YJOB6hs28NiNON0(UpgradeActivity upgradeActivity0) {
            }
        }

    }

    private void bFX() {
    }

    private void bFY() {
    }

    private void bFZ() {
    }

    private boolean bFu() {
    }

    private boolean bFv() {
    }

    private boolean bFw() {
    }

    private boolean bFx() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFy() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void bFz() {
        String s;
        DJIUpDeviceType dJIUpDeviceType0 = DJIUpStatusHelper.cRr().cPn();
        if(!DJIUpDeviceType.isSupportCompareOffline(dJIUpDeviceType0)) {
            s = "Connect the aircraft (or remote controller if you have one) and confirm the aircraft battery level is over 50%.";
        }
        else if(dJIUpDeviceType0.isMc()) {
            s = "Connect the aircraft (or remote controller if you have one) and confirm the aircraft battery level is over 50%.";
        }
        else {
            s = "Connect the remote controller and confirm the battery level is over 30%.";
        }
        if(this.gsj == null) {
            this.gsj = new Builder(this).fY(0x7F110102).Kkkkkkkkk(s).gs(0x7F111F8B).ae(true).af(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.UpgradeActivity.UxXMCl8Zd0-BOludXFZz-4nN8gQ.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeActivity.v8X2o6QU9ns1iPHlLYl0iT8QOs4(this)).QY();  // string:app_tip "Tips"
        }
        if(this.gsj != null && !this.gsj.isShowing()) {
            this.gsj.show();
        }
    }

    private void bGa() {
    }

    private void bGb() {
        this.gsr = State.gsx;
        this.mStartHeader.setVisibility(8);
        this.mAnimationHeader.setVisibility(0);
        this.gsn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0809B0, null);  // drawable:upgrade_activity_download_progress_an
        this.vY(0);
        this.gsp = System.currentTimeMillis();
        UpgradeReporter.getInstance().ajW();
    }

    private void bH(android.view.View view0) {
    }

    private void cE(Boolean boolean0) throws Exception {
    }

    private void cF(Boolean boolean0) throws Exception {
    }

    private void cF(List list0) {
    }

    private void cG(Boolean boolean0) throws Exception {
        this.gsg = boolean0.booleanValue() != this.gsg;
        this.kz(this.gsg);
    }

    private void cG(List list0) {
    }

    private void cH(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.bFO();
        }
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void goBack() {
    }

    private void initView() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kA(boolean z) {
    }

    private void kB(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kP(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kQ(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kR(String s) {
    }

    private void kS(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kT(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kU(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kV(String s) {
    }

    private void kW(String s) {
    }

    private void kX(String s) {
    }

    private void kY(String s) {
    }

    private void kZ(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void kz(boolean z) {
    }

    public static void lambda$-sQmDxVQD8Wyp_3lRz4QUfZ4b7U(UpgradeActivity upgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$-wu42qSsmWjEPdACZ1fuOR3_7Ns(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$1J7RRurGenco8slgXQlP0Zl96H0(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$1pxoUqHb287zLcPCNJ2QiLDq_L0(UpgradeActivity upgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$2lvvBHbp0hsbEkOB--JuOQAcraI(UpgradeActivity upgradeActivity0, String s) {
    }

    public static void lambda$30owJt3o1u3mP31U5bLFT4SvVk8(UpgradeActivity upgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$3BndQ6NsXfL2i1v3368i8ZWCNuY(UpgradeActivity upgradeActivity0) {
        upgradeActivity0.bGb();
    }

    public static void lambda$3g_6v1atujdHsGFp1Wlr2GzgcVg(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$3jaROQWPJeMr59uBlRTUoJ7a0YM(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$5EHm2nId-PsjK-WA6LetimpVUzE(UpgradeActivity upgradeActivity0, int v) {
    }

    public static void lambda$5hHzVsQ1RRps43Gz1abJncmSNO4(UpgradeActivity upgradeActivity0, int v) {
    }

    public static void lambda$7OnzEUPTq66S3h5NLWgKgc_dGmY(UpgradeActivity upgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$8FfaPF8snA3jAYV7g7Puq1mihOw(UpgradeActivity upgradeActivity0, Throwable throwable0) {
    }

    public static void lambda$9SZBNe-_CBsBvdM64tDBEm3Dk9k(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
        upgradeActivity0.Illlllllllllllllllllll(dialogInterface0);
    }

    public static void lambda$A70p8WJ8dAa2ze93n4c4iNs_KAY(UpgradeActivity upgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$AYcrV9ZZiZNHgfqrSLtDqCTU0ZU(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$EVXKJQ1tVZWaKQY33oUhBsh9UwM(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        UpgradeActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$EkjiMdW_ne6ZHTqJtcE4d1SYxbA(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$F2gdd6HRTk1AdJzVipP4AkSN_3M(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$G70e0Jx6avF_vUlw3ZU-jac7PtE(UpgradeActivity upgradeActivity0, int v, List list0) {
    }

    public static void lambda$H8mYA016rm0UM05it2beclHPeTI(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        UpgradeActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$HMTfLSpMpEWHP00Falv_nHWB4nQ(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$IfPwK8LIlHeTTNSm1GJBwVqNS68(UpgradeActivity upgradeActivity0, int v) {
    }

    public static void lambda$JYHtJi-xpWjbloOtnomorH6EdaE(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        UpgradeActivity.OO000000000(materialDialog0, dialogAction0);
    }

    public static void lambda$NVx3cJ5jMdiVJQb2sTuWG99bsB4(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$SgMrvEpIQ0ZxiUcNW6SEvkxyi78(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$TH9GSM6Ro82xGK5NmcpvPhCkOYM(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        UpgradeActivity.OO0000000(materialDialog0, dialogAction0);
    }

    public static void lambda$TXIxwGyQIBnAjAFbTTBVhSZ2Pj0(UpgradeActivity upgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$Ua7etiQxBesqGTDxMAKRqPjnDGQ(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$UxXMCl8Zd0-BOludXFZz-4nN8gQ(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$WWH40U0VsitRVTqAXqYR2nvGK_U(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$XWQgrijxgS1uSl9PWzZ0GFR7Czk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ZL2EhjXKoSWsvl3eTPruTFdfPDI(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$_lzWUpbvbl3NVLccEzmGUNqGSME(UpgradeActivity upgradeActivity0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$aUwSb-Zmd273R13UUk5F-S-xJCg(UpgradeActivity upgradeActivity0, String s) {
        upgradeActivity0.kX(s);
    }

    public static void lambda$ashuGC6L-fpnhY-ETRPZeZFGp60(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$bxzocLI7xfbAqiXV6R52YLZc5RU(UpgradeActivity upgradeActivity0, String s) {
    }

    public static void lambda$eXPhd8CK07EbM7YDiX5eoHMGuTI(UpgradeActivity upgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$f6ZyRruE32ydWUcfq9dTBjIttTY(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        UpgradeActivity.O000(materialDialog0, dialogAction0);
    }

    public static void lambda$gIJ9ceAToN5axc5zWj2kogf5ues(UpgradeActivity upgradeActivity0, int v) {
    }

    public static void lambda$gWw5Pg2vbXKaBAxjga0vit4lHE4(UpgradeActivity upgradeActivity0, android.view.View view0) {
    }

    public static void lambda$iV3kpdN8A75IHXgkn3mOS7lw0UA(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$jSidS3GeLMsJnRycFeWFxPtqBAg(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$k-iZ7j-pAUV45-0eJA7UTU_vZBk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$kACC2ZT6x3eaE-liP3zvJjB6oz0(UpgradeActivity upgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$kdNCmHTf5IdoKY7jYq43xKNaE_0(UpgradeActivity upgradeActivity0, boolean z) {
    }

    public static void lambda$l1jqXu-KbVLHUPx9AvzsLdxmop8(UpgradeActivity upgradeActivity0) {
    }

    public static void lambda$lVpABcseEZ-HsH8QMOw4GesZzr8(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$sOs4PwOh5OEpeAEz0g2w5N7S2_4(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$v8X2o6QU9ns1iPHlLYl0iT8QOs4(UpgradeActivity upgradeActivity0, DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    private void saveLog(String s) {
    }

    private void vY(int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void vZ(int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void wa(int v) {
        this.mHandler.post(new -..Lambda.UpgradeActivity.5EHm2nId-PsjK-WA6LetimpVUzE(this, v));
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void wb(int v) {
    }

    private void wc(int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$View
    public void wd(int v) {
    }

    private void we(int v) {
        this.gsr = State.gsC;
        this.progress = v;
        this.bFF();
        if(this.gsf.bGk() != null && (this.gsf.bGk().isUpgrading())) {
            if(this.mStartHeader.isShown()) {
                this.mStartHeader.setVisibility(8);
                this.mAnimationHeader.setVisibility(0);
                this.gsn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0809B3, null);  // drawable:upgrade_activity_upgrade_progress_an
            }
            this.wc(v);
        }
    }

    private void wf(int v) {
    }

    private void wg(int v) {
    }

    private void wh(int v) {
        this.gsr = State.gsy;
        this.progress = v;
        if(this.mStartHeader.isShown()) {
            this.mStartHeader.setVisibility(8);
            this.mAnimationHeader.setVisibility(0);
            this.gsn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0809B0, null);  // drawable:upgrade_activity_download_progress_an
        }
        this.vY(v);
    }

    private void wi(int v) {
    }

    class com.dji.industry.pilot.upgrade.check.UpgradeActivity.2 {
        static final int[] gsu;
        static final int[] gsv;

        static {
        }
    }

}

