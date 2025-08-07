package com.dji.industry.pilot.upgrade.check.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.Unbinder;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeManager;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager;
import com.hwangjr.rxbus.RxBus;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener.UploadFailReason;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeStatusListener;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.DJIUpP4Event;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeService;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class UpgradeTipBannerView extends DividerRelativeLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeTipViewEvent extends Enum {
        public static final enum UpgradeTipViewEvent Go;
        public static final enum UpgradeTipViewEvent Hide;
        public static final enum UpgradeTipViewEvent Show;
        private static final UpgradeTipViewEvent[] gtK;

        static {
        }

        private UpgradeTipViewEvent(String s, int v) {
        }

        public static UpgradeTipViewEvent valueOf(String s) {
            return (UpgradeTipViewEvent)Enum.valueOf(UpgradeTipViewEvent.class, s);
        }

        public static UpgradeTipViewEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeViewStatus extends Enum {
        public static final enum UpgradeViewStatus CollectDeviceCfgComplete;
        public static final enum UpgradeViewStatus CollectFail;
        public static final enum UpgradeViewStatus CollectProductTypeComplete;
        public static final enum UpgradeViewStatus CollectProductTypeStart;
        public static final enum UpgradeViewStatus CollectVersionComplete;
        public static final enum UpgradeViewStatus CollectVersionStart;
        public static final enum UpgradeViewStatus ConnectClose;
        public static final enum UpgradeViewStatus ConnectOK;
        public static final enum UpgradeViewStatus DismissTimeReduce;
        public static final enum UpgradeViewStatus DownloadComplete;
        public static final enum UpgradeViewStatus DownloadFail;
        public static final enum UpgradeViewStatus DownloadProgress;
        public static final enum UpgradeViewStatus DownloadStart;
        public static final enum UpgradeViewStatus FINISH;
        public static final enum UpgradeViewStatus LogCollectComplete;
        public static final enum UpgradeViewStatus LogCollectStart;
        public static final enum UpgradeViewStatus LogUploadComplete;
        public static final enum UpgradeViewStatus LogUploadStart;
        public static final enum UpgradeViewStatus None;
        public static final enum UpgradeViewStatus RegisterListener;
        public static final enum UpgradeViewStatus UnusedArg;
        public static final enum UpgradeViewStatus UpgradeComplete;
        public static final enum UpgradeViewStatus UpgradeFail;
        public static final enum UpgradeViewStatus UpgradeProgress;
        public static final enum UpgradeViewStatus UpgradeStart;
        public static final enum UpgradeViewStatus UploadComplete;
        public static final enum UpgradeViewStatus UploadFail;
        public static final enum UpgradeViewStatus UploadProgress;
        public static final enum UpgradeViewStatus UploadStart;
        public static final enum UpgradeViewStatus WaitTimeout;
        public static final enum UpgradeViewStatus ZipComplete;
        public static final enum UpgradeViewStatus ZipFail;
        public static final enum UpgradeViewStatus ZipStart;
        private static final UpgradeViewStatus[] gtL;
        int index;

        static {
        }

        private UpgradeViewStatus(String s, int v, int v1) {
        }

        public static UpgradeViewStatus valueOf(String s) {
        }

        public static UpgradeViewStatus[] values() {
        }
    }

    public static final String TAG;
    private Disposable csu;
    private Unbinder dxm;
    private DJIUpDownloadListener gsU;
    private DJIUpgradeListener gsV;
    private final int gsW;
    private int gsX;
    private int gsY;
    private String gtA;
    private String gtB;
    private final int gtC;
    private int gtD;
    private static int gtE;
    private static int gtF;
    private final int gtG;
    private int gtH;
    public static DJIUpP4Event gtx;
    private DJIUpgradeP4Manager gty;
    private SimpleDialog gtz;
    TextView mArrowImageView;
    private Handler mHandler;
    ProgressBar mPgsView;
    TextView mTipDescView;
    TextView mTipMcAndAcUpgradeSync;
    TextView mTipVersionView;
    ImageView mUpgradeNotifyIcon;

    static {
    }

    public UpgradeTipBannerView(Context context0) {
    }

    public UpgradeTipBannerView(Context context0, AttributeSet attributeSet0) {
    }

    public UpgradeTipBannerView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllllllllll(DialogInterface dialogInterface0) {
    }

    private static void QQOOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static int Wwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static int Wwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
        return upgradeTipBannerView0.gtD;
    }

    static void Wwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0, String s) {
        upgradeTipBannerView0.gtB = s;
        return s;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0, int v) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView upgradeTipBannerView0, boolean z) {
        upgradeTipBannerView0.setUpgradeNewVersionMode(z);
    }

    public void am(int v, int v1) {
        int v2;
        this.kJ(false);
        if(v == UpgradeTipBannerView.gtE) {
            v2 = 0x7F111FF4;  // string:upgrade_tip_downloading "Downloading the upgrade package(%s)"
        }
        else {
            this.mArrowImageView.setVisibility(0);
            this.mArrowImageView.setText(0x7F11103F);  // string:home_upgrade_details "Details"
            this.mPgsView.setVisibility(4);
            if(DJIUpStatusHelper.cRr() != null) {
                this.gtA = UpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatusHelper.cRr().cPn());
                DJIUpCfgModel dJIUpCfgModel0 = DJIUpStatusHelper.cRr().cPm();
                DJIUpStatus dJIUpStatus0 = DJIUpStatusHelper.cRk();
                if(dJIUpStatus0 != null && (dJIUpCfgModel0 != null && dJIUpStatus0.cPp() == null)) {
                    this.gtB = DJIUpStatusHelper.cRr().cPk();
                }
            }
            if(!TextUtils.isEmpty(this.gtB) && !UpgradeSelfManager.getInstance().isUpgrading()) {
                this.mTipVersionView.setVisibility(0);
                this.mTipVersionView.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FFD, new Object[]{this.gtA, this.gtB}));  // string:upgrade_tip_new_upgrade_desc "%1$s %2$s"
            }
            else {
                this.mTipVersionView.setVisibility(8);
            }
            v2 = 0x7F111FFE;  // string:upgrade_tip_upgrading "Updating(%s)"
        }
        this.mTipDescView.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, new Object[]{v1 + "%"}));
    }

    private void bGM() {
        this.gty = DJIUpgradeService.getInstance().bGk();
        LogUtil.d("UpgradeTipsView", "registerUpgradeListener upgradeP4Manager is null:" + (this.gty == null));
        DJIUpgradeP4Manager dJIUpgradeP4Manager0 = this.gty;
        if(dJIUpgradeP4Manager0 != null) {
            dJIUpgradeP4Manager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIUpgradeStatusListener() {
                final UpgradeTipBannerView gtI;

                {
                    UpgradeTipBannerView.this = upgradeTipBannerView0;
                    super();
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeStatusListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpP4Event dJIUpgradeService$DJIUpP4Event0) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeStatusListener
                public void bHf() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeStatusListener
                public void bHg() {
                }
            });
            this.gty.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gsV);
            this.gty.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gsU);
            return;
        }
        this.mHandler.sendEmptyMessageDelayed(UpgradeViewStatus.RegisterListener.ordinal(), 4000L);
    }

    private void bGN() {
    }

    public void bGO() {
    }

    private boolean bGP() {
        return (NetworkUtil.isNetworkAvailable(this.getContext())) || DJIUpStatusHelper.aRR() != null && (DJIUpStatusHelper.aRR().isOffline());
    }

    private void bGQ() {
    }

    private boolean bGR() {
    }

    public void bGS() {
    }

    public void bGT() {
    }

    private void bGU() {
    }

    private void bGV() {
    }

    private void bGW() {
    }

    private void bGX() {
    }

    private boolean bGY() {
    }

    private boolean bGZ() {
    }

    private void bHa() {
        this.setClickable(false);
        this.mTipDescView.setText(0x7F111FF6);  // string:upgrade_tip_finish "Update Successful"
        this.kJ(false);
        if((TextUtils.isEmpty(this.gtB)) || (UpgradeSelfManager.getInstance().isUpgrading())) {
            this.mTipVersionView.setVisibility(8);
        }
        if(UpgradeSelfManager.getInstance().isUpgrading()) {
            UpgradeSelfManager.getInstance().kG(false);
        }
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        Scheduler scheduler0 = AndroidSchedulers.eiu();
        -..Lambda.UpgradeTipBannerView.HPI7Q42Q2BRwsh1Jz5DxluLFnfY -$$Lambda$UpgradeTipBannerView$HPI7Q42Q2BRwsh1Jz5DxluLFnfY0 = new -..Lambda.UpgradeTipBannerView.HPI7Q42Q2BRwsh1Jz5DxluLFnfY(this);
        this.csu = Observable.just(Boolean.valueOf(true)).delay(5L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$UpgradeTipBannerView$HPI7Q42Q2BRwsh1Jz5DxluLFnfY0);
    }

    private void bHb() {
    }

    private void bHc() {
    }

    static int bHd() {
        return UpgradeTipBannerView.gtE;
    }

    static int bHe() {
    }

    private String cH(List list0) {
    }

    private void cL(Boolean boolean0) throws Exception {
    }

    private void init() {
    }

    private void initListener() {
        LogUtil.d("UpgradeTipsView", "initListener");
        if(!this.isInEditMode()) {
            this.gsU = new DJIUpDownloadListener() {
                final UpgradeTipBannerView gtI;

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
                public void onDownloadComplete() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
                public void onDownloadFail(String s) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
                public void onDownloadProgress(int v) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
                public void onDownloadStart() {
                }
            };
            this.gsV = new DJIUpgradeListener() {
                final UpgradeTipBannerView gtI;

                {
                    UpgradeTipBannerView.this = upgradeTipBannerView0;
                    super();
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectDeviceCfgComplete() {
                    LogUtil.d("UpgradeTipsView", "onCollectDeviceCfgComplete ");
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessageDelayed(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.CollectDeviceCfgComplete.ordinal()), 2000L);
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectFail(String s) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectProductTypeComplete() {
                    LogUtil.d("UpgradeTipsView", "onCollectProductTypeComplete ");
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessageDelayed(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.CollectProductTypeComplete.ordinal()), 700L);
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectProductTypeStart() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectVersionComplete() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onCollectVersionStart() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUpgradeComplete() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUpgradeFail(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
                    LogUtil.d("UpgradeTipsView", "onUpgradeFail:" + dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0.name());
                    String s = UpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0);
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessage(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.UpgradeFail.ordinal(), s));
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUpgradeProgress(String s, int v) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUploadComplete() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUploadFail(UploadFailReason dJIUpgradeListener$UploadFailReason0, Ccode ccode0) {
                    LogUtil.d("UpgradeTipsView", "UploadFailReason:" + dJIUpgradeListener$UploadFailReason0.name());
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessage(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.UpgradeFail.ordinal(), ccode0));
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUploadProgress(int v) {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onUploadStart() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onWaitTimeout() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onZipComplete() {
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onZipFail() {
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessage(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.UpgradeFail.ordinal()));
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onZipProgress(int v) {
                    UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).sendMessage(UpgradeTipBannerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerView.this).obtainMessage(UpgradeViewStatus.UpgradeProgress.ordinal(), 0, UpgradeViewStatus.UnusedArg.ordinal()));
                }

                @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
                public void onZipStart() {
                }
            };
            return;
        }
        LogUtil.d("UpgradeTipsView", "isInEditMode");
    }

    private boolean isComplete() {
        return this.mTipDescView.getText().equals(AndUtil.iY(0x7F111FF6));  // string:upgrade_tip_finish "Update Successful"
    }

    private void kJ(boolean z) {
    }

    public static void lambda$44sxmpdmWdt0kQzKSvE7-nzWPZ4(UpgradeTipBannerView upgradeTipBannerView0, View view0) {
    }

    public static void lambda$7H2wsHcnl8l72uIPgwh0PT91T3Q(UpgradeTipBannerView upgradeTipBannerView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$HPI7Q42Q2BRwsh1Jz5DxluLFnfY(UpgradeTipBannerView upgradeTipBannerView0, Boolean boolean0) {
    }

    public static void lambda$tfSWJrZZvd9U3DJiJ_X1_cm8GMY(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    private void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.bGN();
        Handler handler0 = this.mHandler;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
        }
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        RxBus.aWN().unregister(this);
        this.dxm.unbind();
        super.onDetachedFromWindow();
    }

    public void onDroneEventChange(DroneEvent droneEvent0) {
    }

    public void onEventP4Event(DJIUpP4Event dJIUpgradeService$DJIUpP4Event0) {
    }

    public void onEventTipViewEvent(UpgradeTipViewEvent upgradeTipBannerView$UpgradeTipViewEvent0) {
    }

    private void setUpgradeCheckingMode(String s) {
    }

    private void setUpgradeNewVersionMode(boolean z) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    class com.dji.industry.pilot.upgrade.check.widget.UpgradeTipBannerView.4 implements Handler.Callback {
        final UpgradeTipBannerView gtI;

        com.dji.industry.pilot.upgrade.check.widget.UpgradeTipBannerView.4(UpgradeTipBannerView upgradeTipBannerView0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class com.dji.industry.pilot.upgrade.check.widget.UpgradeTipBannerView.5 {
        static final int[] gtJ;

        static {
        }
    }

}

