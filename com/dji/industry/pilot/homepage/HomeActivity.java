package com.dji.industry.pilot.homepage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.transition.TransitionManager;
import com.dji.active.ui.ActivateDataManager;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.datareporter.reporter.DbUpgradeReporter;
import com.dji.industry.pilot.domain.event.DataUpgradeConnectMcEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcControlFlightListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.gdpr.PrivacyDataType;
import com.dji.industry.pilot.gimbalontop.GimbalOnTopDetector.GimbalOnTopEvent;
import com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeVerifyDialog;
import com.dji.industry.pilot.homepage.widget.XT2NotSupportDialog;
import com.dji.industry.pilot.logics.FirmwareVersionDetectLogic.FirmwareVersionNoMatchEvent;
import com.dji.industry.pilot.logics.ProductSupportLogic.SupportEvent;
import com.dji.industry.pilot.login.LoginActivity;
import com.dji.industry.pilot.manualflight.ManualActivity;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.operator.SimpleMissionMonitor;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager;
import com.dji.industry.pilot.upgrade.check.widget.UpgradeSelfDialog;
import com.dji.industry.pilot.upgrade.database.widget.DataUpgradeDialog;
import com.dji.industry.pilot.upgrade.database.widget.UpgradeConnectTipDialog;
import com.dji.industry.pilot.utils.AppUpgradeUtils;
import com.dji.industry.pilot.utils.LauncherManager;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.product.Model;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.RequestDevice;
import dji.log.DJILog;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class HomeActivity extends ThemedActivity implements View {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AccessoryState extends Enum {
        public static final enum AccessoryState eFs;
        public static final enum AccessoryState eFt;
        public static final enum AccessoryState eFu;
        public static final enum AccessoryState eFv;
        public static final enum AccessoryState eFw;
        private static final AccessoryState[] eFx;

        static {
        }

        private AccessoryState(String s, int v) {
        }

        public static AccessoryState valueOf(String s) {
        }

        public static AccessoryState[] values() {
        }
    }

    private static final String TAG;
    private PopupWindow cns;
    private MultiRcControlFlightListener drr;
    private BaseDialog eEL;
    private Disposable eEM;
    private SimpleDialog eEN;
    private UpgradeSelfDialog eEO;
    private DataUpgradeDialog eEP;
    private DataUpgradeDialog eEQ;
    private DataUpgradeDialog eER;
    private UpgradeConnectTipDialog eES;
    private SimpleDialog eET;
    private SimpleDialog eEU;
    private SimpleDialog eEV;
    private DataUpgradeDialog eEW;
    private XT2NotSupportDialog eEX;
    private boolean eEY;
    private BaseDialog eEZ;
    Presenter eFa;
    private boolean eFb;
    private AccessLockerState eFc;
    private SecurityCodeVerifyDialog eFd;
    private Disposable eFe;
    private AccessoryState eFf;
    private WaypointMissionState eFg;
    private SimpleMissionMonitor eFh;
    private SimpleDialog eFi;
    private SimpleDialog eFj;
    private SimpleDialog eFk;
    TextView mCamera1Name;
    TextView mCamera2Name;
    TextView mCamera3Name;
    LinearLayout mConnectCamerasView;
    ImageView mFlightAcademy;
    android.view.View mHmsCard;
    ImageView mHomeMenu;
    ImageView mIvAccessoryContent;
    ImageView mIvAccessoryIcon;
    ImageView mIvConnectAircraft;
    ImageView mIvConnectCamera;
    ImageView mIvConnectCamera2;
    ImageView mIvConnectCamera3;
    ImageView mIvConnectFlightInfo;
    ImageView mMissionDisableMaskView;
    android.view.View mMissionStateTips;
    TextView mMissionStateTipsName;
    TextView mMissionStateTipsTitle;
    TextView mMissionWarningTv;
    android.view.View mPlaybackCard;
    android.view.View mPlaybackRound;
    TextView mTvConnectAircraft;
    ImageView mTvConnectCamerasImg;
    ImageView mTvConnectCamerasImg2;
    ImageView mTvConnectCamerasImg3;

    private static void Illllllllllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkkkkkkkkk(String s, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
        this.eEL = null;
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Mm(List list0) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Ooo(String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Oooo(String s, String s1) {
    }

    private void Ooooo(String s, String s1) {

        class com.dji.industry.pilot.homepage.HomeActivity.4 implements OnClickListener {
            final HomeActivity eFl;

            com.dji.industry.pilot.homepage.HomeActivity.4(HomeActivity homeActivity0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
                this.eFl.eFa.gP(false);
                DbUpgradeReporter.getInstance().QQOO("2", "0");
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Oooooo(String s, String s1) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void SP() {
        this.cns = new BasePopupWindow(LayoutInflater.from(Navigator.getCurrentActivity()).inflate(0x7F0D0188, null), -2, -2, true);  // layout:layout_flight_academy_guide
        this.cns.setBackgroundDrawable(new ColorDrawable(0));
    }

    private void Www(DialogInterface dialogInterface0) {
        LogUtil.d("HomeActivity", "version no match dialog dismiss");
        this.eFi = null;
    }

    private void Wwww(DialogInterface dialogInterface0) {
    }

    private void Wwwww(DialogInterface dialogInterface0) {
        LogUtil.d("HomeActivity", "P4R version dialog dismiss");
        this.eET = null;
    }

    private void Wwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwww(DialogInterface dialogInterface0) {
        this.eEU = null;
    }

    private void Wwwwwwww(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwww(boolean z, boolean z1) {
        if(this.eET == null) {
            Builder simpleDialog$Builder0 = new Builder(Navigator.getCurrentActivity());
            if((z) && (z1)) {
                simpleDialog$Builder0.Kkkkkkkkk(this.getString(0x7F111FE4, new Object[]{"remote controller and aircraft"}));  // string:upgrade_p4r_need_new_firmware_version "%s firmware out of date. Use DJI Assistant 
                                                                                                                              // 2 for Phantom and update to version V01.07.0116 or later for compatibility with 
                                                                                                                              // DJI Pilot."
            }
            else if(z1) {
                simpleDialog$Builder0.Kkkkkkkkk(this.getString(0x7F111FE4, new Object[]{"aircraft"}));  // string:upgrade_p4r_need_new_firmware_version "%s firmware out of date. Use DJI Assistant 
                                                                                                        // 2 for Phantom and update to version V01.07.0116 or later for compatibility with 
                                                                                                        // DJI Pilot."
            }
            else {
                simpleDialog$Builder0.Kkkkkkkkk(this.getString(0x7F111FE4, new Object[]{"remote controller"}));  // string:upgrade_p4r_need_new_firmware_version "%s firmware out of date. Use DJI Assistant 
                                                                                                                 // 2 for Phantom and update to version V01.07.0116 or later for compatibility with 
                                                                                                                 // DJI Pilot."
            }
            simpleDialog$Builder0.ad(false);
            simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.HomeActivity.l0ajUeM5aR8CQYGDwagX4xe_m_k.INSTANCE);
            simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HomeActivity.iXeSRYh-gYJZoWLcsrTYu8h30cc(this));
            simpleDialog$Builder0.gs(0x7F1100F5);  // string:app_okay "OK"
            this.eET = simpleDialog$Builder0.QY();
            this.eET.show();
        }
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeActivity homeActivity0) {
        homeActivity0.aRF();
    }

    static PopupWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeActivity homeActivity0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ImageView imageView0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerState accessLockerState0) throws Exception {
        if(this.eFc != accessLockerState0) {
            this.eFc = accessLockerState0;
            if(this.eFc == AccessLockerState.LOCKED) {
                this.aRK();
                return;
            }
            if(this.eFd != null && (this.eFd.isShowing())) {
                this.eFd.dismiss();
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1, boolean z) {

        class com.dji.industry.pilot.homepage.HomeActivity.3 implements OnClickListener {
            final HomeActivity eFl;
            final int eFn;
            final int eFp;
            final boolean eFq;

            com.dji.industry.pilot.homepage.HomeActivity.3(HomeActivity homeActivity0, int v, int v1, boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1, boolean z, boolean z1, boolean z2) {

        class com.dji.industry.pilot.homepage.HomeActivity.2 implements OnClickListener {
            final HomeActivity eFl;
            final boolean eFm;
            final int eFn;
            final boolean eFo;
            final int eFp;
            final boolean eFq;

            com.dji.industry.pilot.homepage.HomeActivity.2(HomeActivity homeActivity0, boolean z, int v, boolean z1, int v1, boolean z2) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
                this.eFl.eFa.gP(this.eFm);
                DbUpgradeReporter.getInstance().QQOO((this.eFm ? "3" : "2"), String.valueOf(this.eFn));
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUpgrade appUpgrade0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0, String s) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
        if((UpgradeSelfDialog.Wwwwwww(dJICompatibilityUpgradeManager$RequestDevice0.anL(), dJICompatibilityUpgradeManager$RequestDevice0.cPG())) && !UpgradeSelfManager.getInstance().isUpgrading() && (this.eEO == null || !this.eEO.isShowing())) {
            Activity activity0 = Navigator.getCurrentActivity();
            if(activity0 != null) {
                this.eEO = new UpgradeSelfDialog(activity0, dJICompatibilityUpgradeManager$RequestDevice0);
                this.eEO.setOnDismissListener(new -..Lambda.HomeActivity.L0HAKIUStaG4mx9RJ3v8T-jg7mY(this));
                this.eEO.show();
            }
        }
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1) {

        class com.dji.industry.pilot.homepage.HomeActivity.5 implements OnClickListener {
            final HomeActivity eFl;
            final boolean eFr;

            com.dji.industry.pilot.homepage.HomeActivity.5(HomeActivity homeActivity0, boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    public void aAT() {

        class com.dji.industry.pilot.homepage.HomeActivity.1 implements Runnable {
            final HomeActivity eFl;

            com.dji.industry.pilot.homepage.HomeActivity.1(HomeActivity homeActivity0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRA() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRB() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRC() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRD() {
    }

    private boolean aRE() {
    }

    private void aRF() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRG() {
        this.startActivityForResult(LoginActivity.QQOOOO(this), 1000);
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRH() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRI() {
    }

    private void aRJ() {
    }

    private void aRK() {
    }

    private void aRL() {
    }

    private void aRM() {
        if(this.eFe != null && !this.eFe.isDisposed()) {
            this.eFe.dispose();
        }
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRN() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void aRO() {
    }

    private void aRP() {
    }

    private boolean aRQ() {
    }

    private void aRu() {
    }

    private void aRv() {
    }

    private void aRw() {
    }

    private void aRx() {
    }

    private void aRy() {
        this.mMissionDisableMaskView.setVisibility(0);
        this.mMissionStateTips.setVisibility(0);
        this.mMissionStateTips.setBackground(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0x7F080938));  // drawable:shape_rect_black
        this.mMissionWarningTv.setVisibility(0);
        this.mMissionWarningTv.setText(0x7F111A1B);  // string:setting_multi_rc_can_not_auto_fly "Current RC does not have aircraft flight 
                                                     // control. Unable to enter Mission Flight"
        this.mMissionWarningTv.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F08053A), null, null, null);  // drawable:ic_warning
        this.mMissionStateTipsTitle.setVisibility(8);
        this.mMissionStateTipsName.setVisibility(8);
    }

    private boolean aRz() {
        if(PilotWaypointMissionOperator.getInstance().bkY()) {
            Disposable disposable0 = PilotWaypointMissionOperator.getInstance().bld().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HomeActivity.xY7p2C08-aqzlLHEvtsykliVMDI(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            return true;
        }
        return false;
    }

    private void ax(android.view.View view0) {
    }

    private void ay(android.view.View view0) {
    }

    private void cleanup() {
        LauncherManager.gED = false;
    }

    public void enteryFlightAcademy() {
    }

    protected void flightInfoEntrance(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gG(boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gH(boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gI(boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gJ(boolean z) {
    }

    private void gK(boolean z) {
        if(ActivityCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            this.eFa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUpgradeUtils.bNb(), z);
        }
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gL(boolean z) {
        if(this.eFb) {
            return;
        }
        if(z) {
            TransitionManager.beginDelayedTransition(((ViewGroup)this.mRootLayout));
        }
        this.mPlaybackCard.setVisibility(0);
        this.mHmsCard.setVisibility(0);
        this.mPlaybackRound.setVisibility(8);
        this.eFb = true;
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gM(boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void gN(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void iB(String s) {
    }

    private void iC(String s) {
        if(TextUtils.isEmpty(s)) {
            return;
        }
        this.mIvConnectAircraft.setVisibility(8);
        this.mTvConnectAircraft.setVisibility(8);
        this.gN(this.eFa.aSc());
        if(s.equals("Aircraft not connected.")) {
            this.mTvConnectAircraft.setTextColor(this.getResources().getColor(0x7F06016F));  // color:homepage_flight_camera_connect_aircraft_gray
            this.mTvConnectAircraft.setText(s);
            this.mTvConnectAircraft.setVisibility(0);
            return;
        }
        if(s.equals(Model.INSPIRE_2.getDisplayName())) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08073D));  // drawable:product_inspire2
        }
        else if(s.equals("M200")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08073E));  // drawable:product_m200
        }
        else if(s.equals("M210 RTK")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080741));  // drawable:product_m210_rtk
        }
        else if(s.equals("M210")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080740));  // drawable:product_m210
        }
        else if(s.equals("M200 V2")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08073F));  // drawable:product_m200_v2
        }
        else if(s.equals("M210 V2")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080743));  // drawable:product_m210_v2
        }
        else if(s.equals("M210 RTK V2")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080742));  // drawable:product_m210_rtk_v2
        }
        else if(s.equals("Matrice 600")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080745));  // drawable:product_m600
        }
        else if(s.equals("Mavic Pro")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080747));  // drawable:product_mavic_pro
        }
        else if((s.equals("Mavic 2 Enterprise")) || (s.equals("Mavic 2 Enterprise Dual"))) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080746));  // drawable:product_mavic2_enterprise
        }
        else if(s.equals("Phantom 4")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080748));  // drawable:product_p4
        }
        else if(s.equals("Phantom 4 Advanced")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080749));  // drawable:product_p4a
        }
        else if(s.equals("Phantom 4 Pro")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08074A));  // drawable:product_p4p
        }
        else if(s.equals("Phantom 4 Pro V2.0")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08074B));  // drawable:product_p4p2
        }
        else if(s.equals("Phantom 4 RTK")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F08074C));  // drawable:product_p4r
        }
        else if(s.equals("Matrice 300 RTK")) {
            this.mIvConnectAircraft.setBackground(this.getResources().getDrawable(0x7F080744));  // drawable:product_m300_rtk
        }
        else {
            if(s.equals("Mavic 2 Enterprise Advanced")) {
                this.mIvConnectAircraft.setBackgroundResource(0x7F08074D);  // drawable:product_wm247
                goto label_64;
            }
            this.mTvConnectAircraft.setVisibility(0);
            this.mTvConnectAircraft.setTextColor(this.getResources().getColor(0x7F060171));  // color:homepage_flight_connect_status_black
            this.mTvConnectAircraft.setText(s);
            return;
        }
    label_64:
        this.mIvConnectAircraft.setVisibility(0);
        LogUtil.saveLog("HomeActivity", "aircraft:" + s);
        this.aRw();
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$View
    public void iD(String s) {
    }

    private void initialize() {
        this.aRv();
        this.eFa.onStart();
        this.gK(false);
        this.aRJ();
        try {
            RxBus.aWN().register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    private void l(Boolean boolean0) throws Exception {
        if((this.mHasFocus) && !ActivateDataManager.getInstance().IB()) {
            Navigator.as(this);
        }
    }

    public static void lambda$-WnFYauG952Y7v185MQpZCdynd0(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$1ocLLEQX1JEFPIl9pL-KJjMAzbQ(HomeActivity homeActivity0, PrivacyDataType privacyDataType0) {
        homeActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(privacyDataType0);
    }

    public static void lambda$2r52-6DHbw-UL73zRQUSLKG9oEA(HomeActivity homeActivity0, Boolean boolean0) {
        homeActivity0.l(boolean0);
    }

    public static void lambda$2sJq7iOntz587UGCmtujuJKqGlQ(HomeActivity homeActivity0, boolean z, DialogInterface dialogInterface0) {
    }

    public static void lambda$312DDxigVIYu_O8rdXhY5e9-LvM(HomeActivity homeActivity0, android.view.View view0, Boolean boolean0) {
    }

    public static void lambda$ATkqNVW5wOmCo7mqaqOU1uN9QeI(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$C57SWFI4xhs9GBiPrZSbpf5Z35I(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
        homeActivity0.Wwww(dialogInterface0);
    }

    public static void lambda$Dbn4woDMzW5bJuZL-80zkdNuwYc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$EPZIoPHTeQJG8Pnt0PpmP90KT0U(HomeActivity homeActivity0, int v) {
        homeActivity0.qc(v);
    }

    public static void lambda$HndrhTVFgMeCPneqIvob5DeiEbc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$IJtXMRdD6q5NGs-J6AUXGC6UMpA(Context context0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        HomeActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, materialDialog0, dialogAction0);
    }

    public static void lambda$IkeUPYsHqB_9CzXeDsbGXUBSlE8(HomeActivity homeActivity0, WaypointMissionState waypointMissionState0, List list0) {
    }

    public static void lambda$KPpOBtIoWls9IxWFUzHJKV16dIk(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$KaIvqDc78WvOFfpGdXdpVrbGACE(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$L0HAKIUStaG4mx9RJ3v8T-jg7mY(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$L6BC0fAyFPPehYN9RufUkXC7bmQ(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
        homeActivity0.Kkkkkkkkkkkkkkkkkkkkkkkkk(dialogInterface0);
    }

    public static void lambda$PGps2a39PBT56ndJ4b10S0KwwRE(HomeActivity homeActivity0) {
    }

    public static void lambda$QpgJJ2Sw_4JzouKpW7wzGqf6x2g(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$VsjPVWtzXyvxle-_SivxZrEBGD0(HomeActivity homeActivity0, android.view.View view0) {
    }

    public static void lambda$WBIhpV9ZO6c_LniDwC3ouBnkDyI(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$WPCkebZoEK1NfBDwCJnfh0ZDTKU(HomeActivity homeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$Zlof0g0FK5flGoc-tiz5RsqBF84(String s, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$b-MeJ92jainJY0uPM4Sh0-KPtzY(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$d4ptXgOidU6RUq7b2h3-cZxB_kE(DialogInterface dialogInterface0, int v) {
    }

    public static void lambda$eurlhs9cJ1ybiv8LvO3ndl7pT6E(HomeActivity homeActivity0, AccessLockerState accessLockerState0) {
    }

    public static void lambda$gHi7_lGulGnSYJmd6w6o35QMHvk(HomeActivity homeActivity0, MultiRcAuthority multiRcAuthority0) {
        homeActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority0);
    }

    public static void lambda$hxlafFungauVJCsMe8ab28e6Ib0(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$iXeSRYh-gYJZoWLcsrTYu8h30cc(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$itTe4Eazlv_MlKdr6j-Wx-V876A(HomeActivity homeActivity0) {
    }

    public static void lambda$jyM-lVPtRAJd8657PG0kWYpk8JM(HomeActivity homeActivity0, android.view.View view0) {
    }

    public static void lambda$l0ajUeM5aR8CQYGDwagX4xe_m_k(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$mZA6w0-9yG-mwbd8um10-rpWfAU(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
    }

    public static boolean lambda$ntFFC3EX2lQJ5-Ha-Me6s5E1AGc(HomeActivity homeActivity0) {
    }

    public static void lambda$pIrA6-Zh-dT8q6XwHhx2pZ3OjGk(HomeActivity homeActivity0, Boolean boolean0) {
    }

    public static void lambda$xLVxs3bHk-clFwvoV4ss66TcABo(HomeActivity homeActivity0, DialogInterface dialogInterface0) {
        homeActivity0.Wwwwwwww(dialogInterface0);
    }

    public static void lambda$xY7p2C08-aqzlLHEvtsykliVMDI(HomeActivity homeActivity0, Boolean boolean0) {
        homeActivity0.n(boolean0);
    }

    private void m(Boolean boolean0) throws Exception {
    }

    private void n(Boolean boolean0) throws Exception {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftConnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    protected void onClickEntrance(android.view.View view0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isFinishing()) {
            DJILog.e("HomeActivity", "onCreate isFinishing == true", new Object[0]);
            return;
        }
        this.initialize();
        Looper.myQueue().addIdleHandler(new -..Lambda.HomeActivity.ntFFC3EX2lQJ5-Ha-Me6s5E1AGc(this));
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // android.app.Activity
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.drr);
        SimpleMissionMonitor simpleMissionMonitor0 = this.eFh;
        if(simpleMissionMonitor0 != null) {
            simpleMissionMonitor0.destroy();
        }
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventDataUpgradeSuccess(DataUpgradeSuccessEvent dataUpgradeSuccessEvent0) {
        if(dataUpgradeSuccessEvent0 != null && (this.eEP != null && (this.eEP.isShowing()))) {
            this.eEP.dismiss();
        }
    }

    @Subscribe(tags = {@Tag("tag_restart_manual_flight_page")}, thread = EventThread.MAIN_THREAD)
    public void onEventRestartManual(Boolean boolean0) {
        LogUtil.e(("tag_restart_manual_flight_page" + boolean0), new Object[0]);
        if(!boolean0.booleanValue() && this.eFa.acB() == 0) {
            return;
        }
        if(this.eEM != null && !this.eEM.isDisposed()) {
            this.eEM.dispose();
        }
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        -..Lambda.HomeActivity.2r52-6DHbw-UL73zRQUSLKG9oEA -$$Lambda$HomeActivity$2r52-6DHbw-UL73zRQUSLKG9oEA0 = new -..Lambda.HomeActivity.2r52-6DHbw-UL73zRQUSLKG9oEA(this);
        this.eEM = Single.fE(Boolean.valueOf(true)).Www(500L, timeUnit0).subscribe(-$$Lambda$HomeActivity$2r52-6DHbw-UL73zRQUSLKG9oEA0);
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventShowConnectMc(DataUpgradeConnectMcEvent dataUpgradeConnectMcEvent0) {
        if(dataUpgradeConnectMcEvent0 != null && !this.eFa.aRS() && !this.eFa.gO(false)) {
            this.Ooooo(dataUpgradeConnectMcEvent0.getTitle(), dataUpgradeConnectMcEvent0.getContent());
        }
    }

    public void onEventShowDbUpgradeDialog(DataUpgradeEvent dataUpgradeEvent0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onFirmwareVersionNoMatchEvent(FirmwareVersionNoMatchEvent firmwareVersionDetectLogic$FirmwareVersionNoMatchEvent0) {
        if(firmwareVersionDetectLogic$FirmwareVersionNoMatchEvent0 == FirmwareVersionNoMatchEvent.NEED_UPGRADE_RC245_TO_ENCRYPTION_VERSION && Navigator.getCurrentActivity() != null && this.eFi == null) {
            Activity activity0 = Navigator.getCurrentActivity();
            if(!(activity0 instanceof ManualActivity) && !(activity0 instanceof HomeActivity)) {
                return;
            }
            Builder simpleDialog$Builder0 = new Builder(Navigator.getCurrentActivity());
            simpleDialog$Builder0.gj(0x7F111712);  // string:rc245_need_upgrade_when_using_encryption "Parsing image failed. Remote controller 
                                                   // firmware out of date. Upgrade to version v01.01.0000 or later to view image. Update 
                                                   // firmware when prompted"
            simpleDialog$Builder0.ad(false);
            if((activity0 instanceof ManualActivity)) {
                simpleDialog$Builder0.gs(0x7F110C0B);  // string:go_to_upgrade "Go to Update"
                simpleDialog$Builder0.gA(0x7F1100F5);  // string:app_okay "OK"
                simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HomeActivity.IJtXMRdD6q5NGs-J6AUXGC6UMpA(activity0));
            }
            else {
                simpleDialog$Builder0.gs(0x7F1100F5);  // string:app_okay "OK"
            }
            simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HomeActivity.KPpOBtIoWls9IxWFUzHJKV16dIk(this));
            this.eFi = simpleDialog$Builder0.QY();
            this.eFi.show();
        }
    }

    public void onGimbalOnTopEvent(GimbalOnTopEvent gimbalOnTopDetector$GimbalOnTopEvent0) {
    }

    public boolean onLongClickEntrance(android.view.View view0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onNewIntent(Intent intent0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        return menuItem0.getItemId() == 0x7F0A0074 ? true : super.onOptionsItemSelected(menuItem0);  // id:action_settings
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onPause() {
        super.onPause();
        this.eEY = false;
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onPostCreate(Bundle bundle0) {
    }

    public void onProductSupportEvent(SupportEvent productSupportLogic$SupportEvent0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onWindowFocusChanged(boolean z) {
    }

    public void pZ(int v) {
    }

    private void qa(int v) {
        ImageView imageView1;
        TextView textView0;
        ImageView imageView0;
        switch(v) {
            case 1: {
                imageView0 = this.mTvConnectCamerasImg2;
                textView0 = this.mCamera2Name;
                imageView1 = this.mIvConnectCamera2;
                imageView0.setVisibility(8);
                textView0.setVisibility(8);
                imageView1.setVisibility(8);
                return;
            }
            case 2: {
                imageView0 = this.mTvConnectCamerasImg3;
                textView0 = this.mCamera3Name;
                imageView1 = this.mIvConnectCamera3;
                imageView0.setVisibility(8);
                textView0.setVisibility(8);
                imageView1.setVisibility(8);
                return;
            }
            default: {
                imageView0 = this.mTvConnectCamerasImg;
                textView0 = this.mCamera1Name;
                imageView1 = this.mIvConnectCamera;
                imageView0.setVisibility(8);
                textView0.setVisibility(8);
                imageView1.setVisibility(8);
                return;
            }
        }
    }

    private void qb(int v) {
    }

    private void qc(int v) {
    }

    public void showMenu() {
    }

    public void signOut() {

        class com.dji.industry.pilot.homepage.HomeActivity.6 implements OnClickListener {
            final HomeActivity eFl;

            com.dji.industry.pilot.homepage.HomeActivity.6(HomeActivity homeActivity0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }
}

