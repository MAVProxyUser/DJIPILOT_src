package com.dji.industry.pilot.manualflight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.hardware.display.DisplayManager.DisplayListener;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.layout.DJIDrawerLayout.DJISimpleDrawerListener;
import com.dji.industry.pandora.uikit.layout.DJIDrawerLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.data.model.CustomFunctionMode;
import com.dji.industry.pilot.datareporter.reporter.DbUpgradeReporter;
import com.dji.industry.pilot.datareporter.reporter.WindowChangeReporter;
import com.dji.industry.pilot.domain.event.DataUpgradeConnectMcEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.domain.event.HDMIDisplayEvent;
import com.dji.industry.pilot.domain.event.LiveVideoEvent;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcControlFlightListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcOnlineRcsCountListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.flightbase.checklist.FlightCheckList;
import com.dji.industry.pilot.flightbase.checklist.compass.CompassDialogManager;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoDisplay;
import com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager;
import com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraParam;
import com.dji.industry.pilot.flightbase.setting.SettingPanel;
import com.dji.industry.pilot.flightbase.setting.gimbal.items.CrossLine;
import com.dji.industry.pilot.flightbase.setting.gimbal.items.GimbalFineTuneView;
import com.dji.industry.pilot.flightbase.setting.hd.HDMISurfaceDisplay;
import com.dji.industry.pilot.flightbase.setting.hd.items.VideoStreamSourceHolder;
import com.dji.industry.pilot.flightbase.setting.rc.Rc5DButtonView.Rc5dCustomizationAction;
import com.dji.industry.pilot.flightbase.toobar.PreFlightWidget;
import com.dji.industry.pilot.homepage.widget.XT2NotSupportDialog;
import com.dji.industry.pilot.manualflight.camera.Camera2SettingAdvancedPanel;
import com.dji.industry.pilot.manualflight.camera.Camera2SettingExposurePanel;
import com.dji.industry.pilot.manualflight.camera.HyperanalyticTipUIDelegate;
import com.dji.industry.pilot.manualflight.camera.PilotCameraControlsWidget;
import com.dji.industry.pilot.manualflight.camera.PilotCameraSettingAdvancedPanel;
import com.dji.industry.pilot.manualflight.camera.PilotCameraSettingExposurePanel;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.WatermarkWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView;
import com.dji.industry.pilot.manualflight.map.ManualMapPanel;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.pano.util.PanoramaUtils;
import com.dji.industry.pilot.upgrade.database.widget.DataUpgradeDialog;
import com.dji.industry.pilot.upgrade.database.widget.UpgradeConnectTipDialog;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import com.dji.industry.pilot.view.FullScreenBatteryView;
import com.dji.industry.pilot.view.LiveShareWidget;
import com.dji.industry.pilot.view.P4RIndexChangeAlertView;
import com.dji.industry.pilot.view.SwappableLayout.Behavior;
import com.dji.industry.pilot.view.SwappableLayout.SwapListener;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.dji.industry.pilot.view.SwappableLayout;
import com.dji.industry.pilot.view.diagnostics.MessageBoxManager.MessageBoxIconListener;
import com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel;
import com.dji.industry.reporter.Reporter;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.camera.PanoramaCaptureResult;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.util.MultiRcUtils;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.ThermalCameraSceneSettingPanelEvent;
import dji.ui.internal.Events.ThermalCameraSceneSettingWidgetEvent;
import dji.ui.internal.Events.WatermarkCustomPreviewWidgetEvent;
import dji.ui.widget.controls.CameraCaptureWidget.PanoramaCaptureListener;
import dji.ui.widget.controls.PlaybackWidget.OnPlaybackListener;
import dji.ui.widget.controls.PlaybackWidget;
import dji.ui.widget.dashboard.CompassWidget;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public abstract class BaseFpvActivity extends AppActivity implements MultiRcControlFlightListener, MultiRcGimbalStateListener, MultiRcOnlineRcsCountListener, View, MessageBoxIconListener, OnPlaybackListener {
    public class BaseSwapBehavior extends Behavior {
        final BaseFpvActivity eSb;

        protected BaseSwapBehavior(BaseFpvActivity baseFpvActivity0) {
        }

        @Override  // com.dji.industry.pilot.view.SwappableLayout$Behavior
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
        }

        @Override  // com.dji.industry.pilot.view.SwappableLayout$Behavior
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
        }

        @Override  // com.dji.industry.pilot.view.SwappableLayout$Behavior
        public boolean aM(android.view.View view0) {
        }

        private void aZy() {
            BaseFpvActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSb, false);
        }

        public static void lambda$jYo3cRJFJjQFE6Z8EaCWSWRNJrM(BaseSwapBehavior baseFpvActivity$BaseSwapBehavior0) {
        }
    }

    public PopupWindow cns;
    private SimpleDialog dUG;
    private DataUpgradeDialog eEP;
    private DataUpgradeDialog eEQ;
    private DataUpgradeDialog eER;
    private UpgradeConnectTipDialog eES;
    private XT2NotSupportDialog eEX;
    private static boolean eQA;
    protected SwappableLayout eQB;
    protected android.view.View eQC;
    private android.view.View eQD;
    private PreFlightWidget eQE;
    private android.view.View eQF;
    private PlaybackWidget eQG;
    private CrossLine eQH;
    protected LiveVideoFPVPanel eQI;
    protected PilotCameraControlsWidget eQJ;
    protected ManualMapPanel eQK;
    protected LiveVideoPanel eQL;
    protected FlightInfoDisplay eQM;
    protected FlightCheckList eQN;
    private SettingPanel eQO;
    private FpvLivePanel eQP;
    protected CompassWidget eQQ;
    private android.view.View eQR;
    private android.view.View eQS;
    private android.view.View eQT;
    protected LiveVideoPanel eQU;
    private PilotCameraControlsWidget eQV;
    private android.view.View eQW;
    private android.view.View eQX;
    private MultiRcGimbalSourceChangeView eQY;
    public android.view.View eQZ;
    public static long eQz;
    private ManualVideoPanelManager eRA;
    private SimpleDialog eRB;
    private CommonAlertDialog eRC;
    private DisplayManager eRD;
    private HDMISurfaceDisplay eRE;
    private Disposable eRF;
    private Disposable eRG;
    private Disposable eRH;
    private Object eRI;
    private boolean eRJ;
    private boolean eRK;
    private boolean eRL;
    private boolean eRM;
    private AircraftUpgradeUIDelegate eRN;
    private HyperanalyticTipUIDelegate eRO;
    private SwapListener eRP;
    private boolean eRQ;
    private volatile boolean eRR;
    private volatile boolean eRS;
    private volatile boolean eRT;
    private float eRU;
    private static final int eRV;
    private PanoramaCaptureListener eRW;
    private Observable eRX;
    private View.OnClickListener eRY;
    android.view.View eRZ;
    public ImageView eRa;
    public TextView eRb;
    private android.view.View eRc;
    private WatermarkWidget eRd;
    public LiveShareWidget eRe;
    private P4RIndexChangeAlertView eRf;
    private boolean eRg;
    private DJISimpleDrawerListener eRh;
    Presenter eRi;
    private Subscription eRj;
    private Subscription eRk;
    private Subscription eRl;
    private android.view.View eRm;
    PilotCameraSettingExposurePanel eRn;
    Camera2SettingExposurePanel eRo;
    PilotCameraSettingAdvancedPanel eRp;
    Camera2SettingAdvancedPanel eRq;
    PlaybackWidget eRr;
    com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel.ViewState eRs;
    ViewState eRt;
    ViewState eRu;
    ViewState eRv;
    ThermalSettingPanel eRw;
    GimbalFineTuneView eRx;
    private FullScreenBatteryView eRy;
    private volatile boolean eRz;
    private final DisplayManager.DisplayListener eSa;
    private CameraIndex eiy;
    protected DJIDrawerLayout mDrawerLayout;
    public ImageView mIvToSelectVideo;
    ViewGroup mMainContainer;

    static {
    }

    private void IIllll(Integer integer0) {
        if(((int)integer0) == 0) {
            this.eRb.setVisibility(8);
            return;
        }
        this.eRb.setVisibility(0);
        if(((int)integer0) < 100) {
            this.eRb.setText(String.valueOf(integer0));
            return;
        }
        this.eRb.setText("");
    }

    private void Illlllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illllllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRi.qv(CustomFunctionMode.CUSTOM_MODE_T.value()).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.BaseFpvActivity.CU2bYJrY9R5iX5qZ1Dop5nIMB7w(this)));
    }

    private void Illlllllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        LiveShareStreamManager.getInstance().avc();
        super.onBackPressed();
    }

    private void Kkkkkkkk(android.view.View view0, int v) {
    }

    private void Kkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkk(DialogInterface dialogInterface0) {
        this.eRK = false;
    }

    private void Kkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    public void O(Boolean boolean0) {
    }

    private void OO0000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void OO00000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Ooooo(String s, String s1) {

        class com.dji.industry.pilot.manualflight.BaseFpvActivity.9 implements OnClickListener {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.9() {
                BaseFpvActivity.this = baseFpvActivity0;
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

    private void P(Boolean boolean0) throws Exception {
    }

    private ObservableSource Q(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.onHideCompass(this.eQK);
            TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
            return io.reactivex.Observable.just(Boolean.valueOf(false)).delay(300L, timeUnit0);
        }
        return io.reactivex.Observable.just(boolean0);
    }

    private void R(Boolean boolean0) throws Exception {
    }

    private void S(Boolean boolean0) throws Exception {
        if(!GlobalParamsManager.getInstance().bNF() && (this.mIsShowing)) {
            this.eRi.aZS();
        }
    }

    private void T(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRi.aet().subscribe(-..Lambda.BaseFpvActivity.kGn9c1eWIO0RqMtqHvWtInCdocE.INSTANCE));
            return;
        }
    }

    private void U(Boolean boolean0) throws Exception {
    }

    private void V(Boolean boolean0) throws Exception {
    }

    private void W(Boolean boolean0) throws Exception {
    }

    private void Wwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    public void Wwwwwww(ViewGroup viewGroup0) {
        this.eRz = false;
        FullScreenBatteryView fullScreenBatteryView0 = this.eRy;
        if(fullScreenBatteryView0 != null) {
            viewGroup0.removeView(fullScreenBatteryView0);
        }
        this.eRy = null;
    }

    private void Wwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        if(this.isFinishing()) {
            DJILog.d("BaseFpvActivity", " initThermalCameraSettingPanelInRx isFinishing :true", new Object[0]);
            singleEmitter0.onError(new RuntimeException("BaseFpvActivity is Finishing: initThermalCameraSettingPanelInRx"));
            return;
        }
        if(this.eRT) {
            singleEmitter0.onSuccess(this.eQV);
            return;
        }
        android.view.View view0 = this.getLayoutInflater().inflate(0x7F0D038F, null);  // layout:viewstub_view_camera2_controls
        this.eRT = true;
        singleEmitter0.onSuccess(view0);
    }

    public void Wwwwwwww(ViewGroup viewGroup0) {
    }

    private void Wwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private boolean Wwwwwwwww(Bundle bundle0) {
    }

    private boolean Wwwwwwwww(MotionEvent motionEvent0) {
    }

    public void Wwwwwwwww(android.view.View view0, boolean z) {
    }

    protected abstract void Wwwwwwwwww(Bundle arg1);

    protected void Wwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private Boolean Wwwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    static String Wwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static HDMISurfaceDisplay Wwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static void Wwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
        return baseFpvActivity0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static android.view.View Wwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static SettingPanel Wwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
        baseFpvActivity0.aYO();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        if(this.eQY == null) {
            if(this.isFinishing()) {
                DJILog.e("BaseFpvActivity", " showMultiRcGimbalSourceSelectView isFinishing :true", new Object[0]);
                return;
            }
            this.eQY = (MultiRcGimbalSourceChangeView)((ViewStub)this.findViewById(0x7F0A0484)).inflate();  // id:fpv_rc_gimbal_source_stub
        }
        if(this.eQY.getVisibility() != 0) {
            this.eQY.Wwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
            this.eQY.show();
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    protected LiveVideoFPVPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
        return baseFpvActivity0.mCompositeDisposable;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, MotionEvent motionEvent0) {
    }

    protected LiveVideoPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        if(this.isFinishing()) {
            DJILog.e("BaseFpvActivity", " getInflatedLiveVideoPanel1 isFinishing :true", new Object[0]);
            return null;
        }
        if(this.eQL == null) {
            this.eQL = (LiveVideoPanel)((ViewStub)this.findViewById(0x7F0A0778)).inflate();  // id:manual_liveVideo_panel1_stub
            this.eQL.setTag(0x7F0A0F0A, swappableLayout$ViewState0);  // id:tag_view_state
            this.eQL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
            DJILog.saveLog(("middlelayer: getInflatedLiveVideoPanel1: MultiRcAuthority.getInstance()=" + MultiRcAuthority.getInstance().toString()), "MultiRcLog");
            this.eQL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority.getInstance());
        }
        return this.eQL;
    }

    static SwapListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    protected LiveVideoPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level diagnostics$Level0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
        LiveVideoPanel liveVideoPanel0 = this.eQL;
        if(liveVideoPanel0 != null) {
            liveVideoPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority0);
        }
        LiveVideoPanel liveVideoPanel1 = this.eQU;
        if(liveVideoPanel1 != null) {
            liveVideoPanel1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority0);
        }
        ThermalSettingPanel thermalSettingPanel0 = this.eRw;
        if(thermalSettingPanel0 != null) {
            thermalSettingPanel0.hide();
        }
        this.aYK();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, float f, float f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
        baseFpvActivity0.aYo();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    @Override  // com.dji.industry.pilot.view.diagnostics.MessageBoxManager$MessageBoxIconListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level diagnostics$Level0) {
    }

    @Override  // dji.ui.widget.controls.PlaybackWidget$OnPlaybackListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        if(!this.eRi.bai()) {
            return;
        }
        if(this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraMode0)) {
            Diagnostics diagnostics0 = new Builder(DiagnosticsType.CAMERA).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Insert).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.ABNORMAL).gv(AndUtil.iY(0x7F1111FA)).apo();  // string:master_enter_playback_slave_no_video "Playback for Primary remote controller 
                                                                                                                                                                                                                 // in progress. Disconnected from Liveview for Secondary remote controller"
            RxBus.aWN().post(diagnostics0);
            return;
        }
        if(this.eRi.bag()) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.aZd().subscribe(new -..Lambda.BaseFpvActivity.8pBC3hE0qlvw93SjvXLJJQUAKp4(this)));
            return;
        }
        String s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111EC9, new Object[]{this.eRi.bah()});  // string:tips_media_download_not_supported "%s camera does not support viewing media 
                                                                                                     // libraries"
        new com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder(this).Kkkkkkkkk(s).gs(0x7F1100F4).QY().show();  // string:app_ok "OK"
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information information0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingWidgetEvent events$ThermalCameraSceneSettingWidgetEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidgetEvent events$WatermarkCustomPreviewWidgetEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, DialogInterface dialogInterface0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1, boolean z, boolean z1, boolean z2) {

        class com.dji.industry.pilot.manualflight.BaseFpvActivity.10 implements OnClickListener {
            final boolean eFm;
            final int eFn;
            final int eFp;
            final boolean eFq;
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.10(BaseFpvActivity baseFpvActivity0, int v, int v1, boolean z, boolean z1) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
                this.eSb.eRi.aRU();
                DbUpgradeReporter.getInstance().QQOO("1", String.valueOf(this.eFn));
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }


        class com.dji.industry.pilot.manualflight.BaseFpvActivity.11 implements OnClickListener {
            final boolean eFm;
            final int eFn;
            final int eFp;
            final boolean eFq;
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.11(BaseFpvActivity baseFpvActivity0, boolean z, int v, int v1, boolean z1) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    static HDMISurfaceDisplay Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0, HDMISurfaceDisplay hDMISurfaceDisplay0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis gimbalAxis0) throws Exception {
        LogUtil.d(("control " + gimbalAxis0), new Object[0]);
        return gimbalAxis0 == GimbalAxis.PITCH ? this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis.YAW) : this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis.PITCH);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0, Integer integer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0, String s, OnClickListener commonAlertDialog$OnClickListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFpvActivity baseFpvActivity0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information information0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        subscriber0.onNext(Boolean.valueOf(false));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingWidgetEvent events$ThermalCameraSceneSettingWidgetEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidgetEvent events$WatermarkCustomPreviewWidgetEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        LiveShareStreamManager.getInstance().avc();
        singleEmitter0.onSuccess(Boolean.valueOf(false));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OnClickListener commonAlertDialog$OnClickListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0) {
        if(missionWorkMode0 == null) {
            return;
        }
        if(missionWorkMode0 == MissionWorkMode.EDIT) {
            if(this.eQQ != null && this.eQQ.getVisibility() == 0) {
                this.eQQ.performClick();
            }
            this.aYz();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwapListener swappableLayout$SwapListener0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information information0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Rc5dCustomizationAction rc5DButtonView$Rc5dCustomizationAction0) {
        LogUtil.d(this.TAG, "handle5DButtonEvent:" + rc5DButtonView$Rc5dCustomizationAction0.name());
        if(z) {
            switch(com.dji.industry.pilot.manualflight.BaseFpvActivity.14.eSc[rc5DButtonView$Rc5dCustomizationAction0.ordinal()]) {
                case 1: {
                    this.handleRCButtonEvent(1);
                    return;
                }
                case 2: {
                    this.eRi.ho(true);
                    return;
                }
                case 3: {
                    this.eRi.ho(false);
                    return;
                }
                case 4: {
                    this.eRi.aZY();
                    return;
                }
                case 5: {
                    RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("event_change_point_focus", this.eiy);
                    return;
                }
                case 6: {
                    this.eRi.baa();
                    return;
                }
                case 7: {
                    this.eRi.hp(true);
                    return;
                }
                case 8: {
                    this.eRi.hp(false);
                    return;
                }
                case 9: {
                    this.eRi.hq(true);
                    return;
                }
                case 10: {
                    this.eRi.hq(false);
                    return;
                }
                case 11: {
                    this.eRi.bab();
                    return;
                }
                case 12: {
                    this.eRi.bac();
                    return;
                }
                case 13: {
                    this.eRi.bad();
                    return;
                }
                case 14: {
                    this.eRi.bae();
                    return;
                }
                case 15: {
                    this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.YAW_AND_PITCH, ResetDirection.CENTER).subscribe();
                    return;
                }
                case 16: {
                    this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.YAW_AND_PITCH, ResetDirection.UP_OR_DOWN).subscribe();
                    return;
                }
                case 17: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.eRi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.YAW, ResetDirection.CENTER).subscribe();
            return;
        }
    }

    private ObservableSource X(Boolean boolean0) throws Exception {
    }

    private static void Y(Boolean boolean0) throws Exception {
    }

    private void Z(Boolean boolean0) throws Exception {
    }

    private boolean aE(android.view.View view0) {
    }

    private SingleSource aF(android.view.View view0) throws Exception {
    }

    private SingleSource aG(android.view.View view0) throws Exception {
    }

    private SingleSource aH(android.view.View view0) throws Exception {
    }

    private static void aI(android.view.View view0) {
    }

    private void aJ(android.view.View view0) {
    }

    private void aK(android.view.View view0) {
    }

    private boolean aL(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aRA() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aRD() {
    }

    private boolean aRE() {
    }

    private void aRF() {
    }

    protected abstract int aXU();

    protected abstract boolean aXV();

    protected void aXW() {
    }

    private void aXX() {
    }

    private void aXY() {
    }

    private boolean aXZ() {
    }

    private boolean aYA() {
        boolean z = MultiRcManager.getInstance().Mm(this.eiy);
        return this.eiy != CameraIndex.FPV && !this.eRz && !this.aYa() ? z : false;
    }

    private void aYB() {
        if(this.eRJ) {
            this.eRJ = false;
            CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
            TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
            Scheduler scheduler0 = AndroidSchedulers.eiu();
            -..Lambda.BaseFpvActivity.c-RXI5iMa_FUiGBfJDxmgVdpwB8 -$$Lambda$BaseFpvActivity$c-RXI5iMa_FUiGBfJDxmgVdpwB80 = new -..Lambda.BaseFpvActivity.c-RXI5iMa_FUiGBfJDxmgVdpwB8(this);
            compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(io.reactivex.Observable.just(Boolean.valueOf(true)).delay(200L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$BaseFpvActivity$c-RXI5iMa_FUiGBfJDxmgVdpwB80));
        }
    }

    private boolean aYC() {
        com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder simpleDialog$Builder0 = new com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder(this);
        simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseFpvActivity.8NJXJ3wUGP9bIbvd2jVs7pEcf-M(this));
        simpleDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseFpvActivity.TnqSLGMf-V7Vaz_hGoCpWzMs37c(this));
        if(!this.eRi.aec()) {
            simpleDialog$Builder0.Kkkkkkkkk("Fly the aircraft to a suitable altitude for taking photos.");
            simpleDialog$Builder0.Kkkkkkkk("OK");
            simpleDialog$Builder0.QY().show();
            return false;
        }
        if(this.eRi.bal()) {
            simpleDialog$Builder0.Kkkkkkkkk("Flight route task in progress. Unable to take Panorama");
            simpleDialog$Builder0.Kkkkkkkk("OK");
            simpleDialog$Builder0.QY().show();
            return false;
        }
        if(this.eRi.bam() != RcModeChannel.CHANNEL_P) {
            simpleDialog$Builder0.Kkkkkkkkk("Switch aircraft to Position mode.");
            simpleDialog$Builder0.Kkkkkkkk("OK");
            simpleDialog$Builder0.QY().show();
            return false;
        }
        return this.eRJ;
    }

    private void aYD() {
    }

    private void aYE() {
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    protected Behavior aYF() {
    }

    private void aYG() {
        this.aYJ();
        this.aYI();
        this.aYK();
        this.aYH();
    }

    private void aYH() {
    }

    private void aYI() {
    }

    private void aYJ() {
    }

    private void aYK() {
    }

    private void aYL() {
    }

    private void aYM() {
    }

    private void aYN() {
        this.hi(true);
    }

    private void aYO() {
    }

    protected void aYP() {
    }

    private void aYQ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYR() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYS() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYT() {
        this.finish();
    }

    public void aYU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYW() {
    }

    private void aYX() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYY() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aYZ() {
        if(this.eRf != null && (this.eRf.isShowing())) {
            this.eRf.dismiss();
            this.eRf = null;
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public boolean aYa() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public boolean aYb() {
    }

    public void aYc() {
    }

    private void aYd() {
    }

    protected void aYe() {
    }

    private void aYf() {
    }

    private void aYg() {
    }

    private void aYh() {
    }

    private void aYi() {
        this.mDrawerLayout.setDrawerLockMode(1);
        this.eRh = new DJISimpleDrawerListener() {
            final BaseFpvActivity eSb;

            {
                BaseFpvActivity.this = baseFpvActivity0;
                super();
            }

            @Override  // com.dji.industry.pandora.uikit.layout.DJIDrawerLayout$DJISimpleDrawerListener
            public void Rx() {
                if(BaseFpvActivity.this.mDrawerLayout.B(0x800005)) {
                    BaseFpvActivity.this.mDrawerLayout.A(0x800005);
                }
            }

            @Override  // androidx.drawerlayout.widget.DrawerLayout$SimpleDrawerListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0) {
                BaseFpvActivity.this.mDrawerLayout.setDrawerLockMode(1);
                if(((view0 instanceof FlightCheckList)) && BaseFpvActivity.this.eQI != null) {
                    BaseFpvActivity.this.eQI.beW();
                }
                AndUtil.Kkkkkkkkkkkkkkkkkkkk(BaseFpvActivity.this);
                new SimpleEvent("tag_camera_close_drawer", Boolean.valueOf(true)).send();
            }

            @Override  // androidx.drawerlayout.widget.DrawerLayout$SimpleDrawerListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0) {
            }
        };
        this.mDrawerLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eRh);
    }

    private void aYj() {
    }

    private void aYk() {
        SwappableLayout swappableLayout0 = this.eQB;
        if(swappableLayout0 != null) {
            swappableLayout0.setOnInterceptTwoFingerListener(null);
            this.eQB.setOnTouchListener(null);
        }
    }

    private void aYl() {
        DJIDrawerLayout dJIDrawerLayout0 = this.mDrawerLayout;
        if(dJIDrawerLayout0 != null) {
            DJISimpleDrawerListener dJIDrawerLayout$DJISimpleDrawerListener0 = this.eRh;
            if(dJIDrawerLayout$DJISimpleDrawerListener0 != null) {
                dJIDrawerLayout0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDrawerLayout$DJISimpleDrawerListener0);
            }
        }
    }

    private void aYm() {
        if(this.isFinishing()) {
            DJILog.e("BaseFpvActivity", " initializeCameraControlWidget isFinishing :true", new Object[0]);
            return;
        }
        this.eQJ = (PilotCameraControlsWidget)((ViewStub)this.findViewById(0x7F0A07A0)).inflate();  // id:manual_right_camera1_control_stub
        this.eQJ.setPanoramaCaptureListener(this.eRW);
        this.eQJ.setCameraCaptureInjectObservable(this.eRX);
        this.eQG = (PlaybackWidget)this.eQJ.findViewById(0x7F0A1133);  // id:widget_camera_playback
        this.eQG.setOnPlaybackListener(this);
    }

    private void aYn() {
    }

    private void aYo() {
        this.Wwwwwww(this.eQB);
        this.Wwwwwwwww(this.eQD, true);
        this.Wwwwwwwww(this.eQC, this.aYA());
        android.view.View view0 = this.eQM.getView();
        if(view0 != null) {
            this.Wwwwwwwww(view0, true);
        }
        int v = 8;
        if(this.eQK.getVisibility() == 8) {
            this.eQK.setVisibility(0);
        }
        else if(this.eQK.getVisibility() != 0) {
            CompassWidget compassWidget0 = this.eQQ;
            if(compassWidget0 != null) {
                this.Wwwwwwwww(compassWidget0, true);
            }
        }
        LiveVideoPanel liveVideoPanel0 = this.eQL;
        if(liveVideoPanel0 != null) {
            liveVideoPanel0.hR(false);
        }
        LiveVideoPanel liveVideoPanel1 = this.eQU;
        if(liveVideoPanel1 != null) {
            liveVideoPanel1.hR(false);
        }
        LiveVideoFPVPanel liveVideoFPVPanel0 = this.eQI;
        if(liveVideoFPVPanel0 != null) {
            liveVideoFPVPanel0.hR(false);
        }
        android.view.View view1 = this.eQF;
        if(view1 != null) {
            view1.setVisibility(0);
        }
        android.view.View view2 = this.eQZ;
        if(view2 != null) {
            view2.setVisibility(0);
        }
        android.view.View view3 = this.eRc;
        if(view3 != null) {
            if(!this.eQK.aYa() && !this.eRz) {
                v = 0;
            }
            view3.setVisibility(v);
        }
    }

    private void aYp() {
    }

    private io.reactivex.Observable aYq() {
    }

    private Single aYr() {
        return this.eQW != null || this.eQJ == null ? Single.fE(Boolean.TRUE) : Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseFpvActivity.zxodydVnHJ2S5fDhBx58ONFs4d0(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekO()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Kkkkkkkkk(new -..Lambda.BaseFpvActivity.LWJZW8XhBI5xV-yVP28soaEuB2o(this));
    }

    private Single aYs() {
    }

    private Single aYt() {
    }

    private void aYu() {
    }

    private void aYv() {
        if(this.eiy == CameraIndex.CAMERA_1) {
            this.eQJ.bcY();
            return;
        }
        PilotCameraControlsWidget pilotCameraControlsWidget0 = this.eQV;
        if(pilotCameraControlsWidget0 != null) {
            pilotCameraControlsWidget0.bcY();
        }
    }

    private void aYw() {
    }

    protected FpvLivePanel aYx() {
    }

    protected void aYy() {
    }

    protected void aYz() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void aZa() {
    }

    private void aZb() {
    }

    private void aZc() {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("playback_position", (this.eRi.aec() ? "1" : "0"));
        Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_playback", hashMap0);
    }

    private Single aZd() {
    }

    private void aZe() {
    }

    private void aZf() {
    }

    private void aZg() {
    }

    private void aZh() {
    }

    private void aZi() {
    }

    private SettingPanel aZj() {
    }

    private Display aZk() {
    }

    private void aZl() {
        this.eRI = new Object() {
            final BaseFpvActivity eSb;

            public void onEventConnectMcDialog(DataUpgradeConnectMcEvent dataUpgradeConnectMcEvent0) {
            }

            public void onEventDataUpgradeSuccess(DataUpgradeSuccessEvent dataUpgradeSuccessEvent0) {
            }

            public void onEventLeftFragment(String s) {
            }

            public void onEventLiveShareUpdate(LiveVideoEvent liveVideoEvent0) {
            }

            public void onEventMinimizeOtherLiveView(SimpleEvent simpleEvent0) {
            }

            @Subscribe(tags = {@Tag}, thread = EventThread.MAIN_THREAD)
            public void onEventProfessionalButton(Event professionalRC$Event0) {
                try {
                    this.eSb.onEventProfessionalButton(professionalRC$Event0);
                }
                catch(Exception exception0) {
                    DJILog.e(BaseFpvActivity.Wwwwwwwwwwwwww(this.eSb), "onEventProfessionalButton Exception : " + exception0.getCause(), new Object[0]);
                }
            }

            public void onEventRCButton(RCButtonEvent rCButtonEvent0) {
            }

            public void onEventRestoreOtherLiveView(SimpleEvent simpleEvent0) {
            }

            public void onEventSwitchMapPanel(SimpleEvent simpleEvent0) {
            }

            public void onEventSwitchMapPanel(Boolean boolean0) {
            }

            public void onEventToggleGimbalFineTuneView(Boolean boolean0) {
            }

            @Subscribe(tags = {@Tag("event_toggle_hdmi_display")}, thread = EventThread.MAIN_THREAD)
            public void onEventToggleHDMIDisplay(HDMIDisplayEvent hDMIDisplayEvent0) {
                this.eSb.onEventToggleHDMIDisplay(hDMIDisplayEvent0);
            }

            public void onEventToggleIsothermSettingPanel(Boolean boolean0) {
            }

            public void onEventToggleRightDrawer(SimpleEvent simpleEvent0) {
            }

            public void onEventToggleSDRLog(Boolean boolean0) {
            }

            @Subscribe(tags = {@Tag("tag_update_live_video_panel")}, thread = EventThread.MAIN_THREAD)
            public void onEventUpdateCameraSettingPanel(SimpleEvent simpleEvent0) {
                this.eSb.aYK();
            }

            @Subscribe(tags = {@Tag("tag_watermark_widget_show")}, thread = EventThread.MAIN_THREAD)
            public void onEventWatermarkWidgetShow(Integer integer0) {
                BaseFpvActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSb, integer0);
            }

            public void onSelectVideoSource(ViewState swappableLayout$ViewState0) {
            }

            @Subscribe(tags = {@Tag("tag_on_setting_menu_close")}, thread = EventThread.MAIN_THREAD)
            public void onSettingMenuClose(Boolean boolean0) {
                this.eSb.onSettingMenuClose(boolean0);
            }

            public void onShowCompass(android.view.View view0) {
            }

            @Subscribe(thread = EventThread.MAIN_THREAD)
            public void onVideoFeedChanged(VideoStreamSourceHolder videoStreamSourceHolder0) {
                this.eSb.onVideoFeedChanged(videoStreamSourceHolder0);
            }
        };
    }

    public boolean aZm() {
    }

    protected boolean aZn() {
    }

    protected void aZo() {
    }

    private void aZp() {
    }

    private void aZq() {
    }

    private void aZr() throws Exception {
    }

    private void aZs() {
    }

    private void aZt() {
    }

    private void aZu() {
    }

    private boolean aZv() {
    }

    private void aa(Boolean boolean0) throws Exception {
    }

    private void ab(Boolean boolean0) throws Exception {
    }

    private void ac(Boolean boolean0) throws Exception {
    }

    protected void axo() {
        LiveVideoPanel liveVideoPanel0 = this.eQL;
        if(liveVideoPanel0 != null) {
            liveVideoPanel0.setVisibility(0);
        }
        LiveVideoPanel liveVideoPanel1 = this.eQU;
        if(liveVideoPanel1 != null) {
            liveVideoPanel1.setVisibility(0);
        }
        LiveVideoFPVPanel liveVideoFPVPanel0 = this.eQI;
        if(liveVideoFPVPanel0 != null) {
            liveVideoFPVPanel0.setVisibility(0);
        }
        FpvLivePanel fpvLivePanel0 = this.eQP;
        if(fpvLivePanel0 != null) {
            fpvLivePanel0.setVisibility(0);
        }
    }

    private void ayl() {
        if(this.cns == null) {
            this.cns = new PopupWindow(LayoutInflater.from(this).inflate(0x7F0D0357, null), ((int)AndUtil.getDimension(0x7F07068E)), -2, true);  // layout:view_message_box_list
            this.cns.setBackgroundDrawable(new ColorDrawable());
        }
    }

    private static Boolean bg(Object object0) throws Exception {
    }

    private static Boolean bh(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public CameraIndex getCurrentCameraIndex() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public final int getLayoutId() {
    }

    private void handleRCButtonEvent(int v) {
    }

    private void hg(boolean z) {
    }

    private void hh(boolean z) {
    }

    private void hi(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isFullscreenTheme() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    private static void jh(String s) throws Exception {
        if(s.contains("Atti")) {
            ToastBox.showToast(AndUtil.iY(0x7F110B97));  // string:fpv_toast_flyc_mode_atti_change_tripod "A mode switched to T mode in Flight 
                                                         // Mode configuration"
        }
    }

    public static SingleSource lambda$0H5wUw504mCm4l0H45Io1OopeqE(BaseFpvActivity baseFpvActivity0, android.view.View view0) {
    }

    public static void lambda$0Regnkp9X8F7-g0nwSLkZKJAirE(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$2VRwMWMC5MTa7RfPko4B4l6pjZY(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$3dLlnI946a5XMRywLqGgzENZ9Wo(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$4BW4Os1RKgrnidFWSi5jpXEIsrM(BaseFpvActivity baseFpvActivity0, Information information0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$4QxXhGHcy0BX1johDYeJwC3g7EA(BaseFpvActivity baseFpvActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static boolean lambda$4frImjVUbJtQ6bSJwRkkyawzCiU(BaseFpvActivity baseFpvActivity0, android.view.View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$6IGfCbPuj5xR19-S2YYG1KzzuNk(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        BaseFpvActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$7nLzK3Nz97XUTiNS6A_bn76O1pA(BaseFpvActivity baseFpvActivity0, SingleEmitter singleEmitter0) {
        baseFpvActivity0.Wwwwwwwww(singleEmitter0);
    }

    public static void lambda$8NJXJ3wUGP9bIbvd2jVs7pEcf-M(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
        baseFpvActivity0.Kkkkkkkkkkk(dialogInterface0);
    }

    public static void lambda$8XtMbyLWBPG-cgg6KQzHt6EM07k(BaseFpvActivity baseFpvActivity0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$8pBC3hE0qlvw93SjvXLJJQUAKp4(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$A0rb-hlSOkxYBuXQORWsH5XAt1Q(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$AQihoZgecDH8RBp1xtYfqFzR5Lw(WatermarkCustomPreviewWidgetEvent events$WatermarkCustomPreviewWidgetEvent0) {
    }

    public static void lambda$CU2bYJrY9R5iX5qZ1Dop5nIMB7w(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
        baseFpvActivity0.T(boolean0);
    }

    public static void lambda$DhB8EMsQylD-V4RTY2pcflkHYho(BaseFpvActivity baseFpvActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static boolean lambda$ErQ2eJ402PpEK5J9CLSwWLYwFOc(BaseFpvActivity baseFpvActivity0, android.view.View view0) {
    }

    public static void lambda$FQ7EjIuzJ-jvrHosVAUoDIOGAbw(BaseFpvActivity baseFpvActivity0, ObservableEmitter observableEmitter0) {
        baseFpvActivity0.OO00000000(observableEmitter0);
    }

    public static void lambda$H5gMdqhPo1apyZnk20O1InqlBCc(BaseFpvActivity baseFpvActivity0, ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    public static void lambda$H5jM0YFv8Awi1Ac51B0dUMmpZ9k(BaseFpvActivity baseFpvActivity0, LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$HDi7HfIoRcdXJUV-3B3-FLpk7S8(BaseFpvActivity baseFpvActivity0, android.view.View view0) {
    }

    public static void lambda$HW7Rzu5sYmJL0Ur7MXPxEn9meNc(BaseFpvActivity baseFpvActivity0, WatermarkCustomPreviewWidgetEvent events$WatermarkCustomPreviewWidgetEvent0) {
    }

    public static void lambda$K78237JfAwXeUasaAiNHJvcboTk(android.view.View view0) {
    }

    public static void lambda$KOoioJfML1KUvZal_PBYSVHqMC0(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$LICu2Eliv-DJNVjwKzoqC3QI3ZQ(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
    }

    public static ObservableSource lambda$MQTwhiYV9xkjAmvgHzzAtEzjyJw(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static boolean lambda$Mg8PBvdDyxiGkcVk-N8Uug9kTDE(BaseFpvActivity baseFpvActivity0, MotionEvent motionEvent0) {
    }

    public static void lambda$MlBUdSNollcwd8j9B_xkhRteY3k(BaseFpvActivity baseFpvActivity0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$NJnanbZuXdlIeESio1FDs6RG6iM(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
        baseFpvActivity0.Kkkkkkkkkkkkkkkk(dialogInterface0);
    }

    public static void lambda$OGb8NUCOZoLsUaUXPY7djz--0lY(BaseFpvActivity baseFpvActivity0, boolean z, DialogInterface dialogInterface0) {
    }

    public static void lambda$OU8Adj0tw5bSu0wSotW_9ZbV34E(BaseFpvActivity baseFpvActivity0, MultiRcAuthority multiRcAuthority0) {
    }

    public static void lambda$Oa1CcrmLo8d_YaiNpaGpFGPo1lQ(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$PQKOeX8Qu3u3K6jRCKoZmSaE6iA(BaseFpvActivity baseFpvActivity0, ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    public static void lambda$TnqSLGMf-V7Vaz_hGoCpWzMs37c(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$USIjVrzhv43WvBdL3quNhoiQI-Q(CompoundButton compoundButton0, boolean z) {
    }

    public static ObservableSource lambda$V-BgtyJvNdrOBP0d-aLYnjnG2oI(BaseFpvActivity baseFpvActivity0, GimbalAxis gimbalAxis0) {
    }

    public static void lambda$WDLWVNTlHqnHm4-gTxA7-xbWAog(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$XJ_Q8ag5OhTjFL4-D_s_wfaFFRw(ThermalCameraSceneSettingWidgetEvent events$ThermalCameraSceneSettingWidgetEvent0) {
    }

    public static void lambda$Y7urBnTWP64Vwu_lh7ytVAJgTxY(BaseFpvActivity baseFpvActivity0, android.view.View view0) {
    }

    public static void lambda$YuSxSB0WjWnhJtSj8KMYbTuWns4(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$_E0VqHF4lijKhjjHtbKa1YvNUOg(Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        BaseFpvActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscriber0, materialDialog0, dialogAction0);
    }

    public static void lambda$aK_NOsC6kJEe7C84T_n9-eaf45M(BaseFpvActivity baseFpvActivity0, Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$awEcIge_iOjiCM5uqKdm_WGo0Fc(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$bK6qI3xSVbXpGGZwZ2v66XBzD-M(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$c-RXI5iMa_FUiGBfJDxmgVdpwB8(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static SingleSource lambda$cLdjgE7ZjViW8S6SbG13e2ZmDtg(BaseFpvActivity baseFpvActivity0, android.view.View view0) {
    }

    public static void lambda$dEV5fdbNgiY9UzMtOP1z8feXBtA(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$eZAM4ynqm_U_IsTlrKaP6JAwERY(BaseFpvActivity baseFpvActivity0, MultiRcAuthority multiRcAuthority0) {
    }

    public static Boolean lambda$gD9H__pST0Wl3QIqgmVHiW5lkVk(Object object0) {
    }

    public static void lambda$hP_o3WDAio_5MSWnXl84r2j8ygY(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static Boolean lambda$hRiCtFOdlilM7XgoRoWFGwAfN-8(Object object0) {
        return (Boolean)object0;
    }

    public static ObservableSource lambda$hWpHOP4FewVGsqzX1G0Qv7HPwpk(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
        return baseFpvActivity0.Q(boolean0);
    }

    public static void lambda$i_moxExWyXjfhfcEJ84-KDNMzoI(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$icMXK9a7WIOmNXG1_UHyKLl8EKI(BaseFpvActivity baseFpvActivity0) {
    }

    public static void lambda$io5-wQ7NxxqWDkVC4DuX85NaNKw(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$jxsehMLjLDeJWpiKSY2qosDTECY(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
        baseFpvActivity0.W(boolean0);
    }

    public static void lambda$kGn9c1eWIO0RqMtqHvWtInCdocE(String s) {
    }

    public static void lambda$kUWj5HsJzQTE8BTyGYydsTBMfkI(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$maMMpHsv1x00M_LLZFZYhZHTJGw(BaseFpvActivity baseFpvActivity0, Boolean boolean0) {
    }

    public static void lambda$mcHFwbw8CIgOPZQk9Qb-mygjzr4(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
        BaseFpvActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$ThermalCameraSceneSettingPanelEvent0);
    }

    public static void lambda$mzbzRVk9oFqI1rmnjbCLUGdfxFI(BaseFpvActivity baseFpvActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$oIngQBHa8Bs9RJjOCw6AMViYa_E(BaseFpvActivity baseFpvActivity0, Subscriber subscriber0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$omkPp0jZ3X57bLqTeusrchgb0-U(BaseFpvActivity baseFpvActivity0, int v) {
    }

    public static void lambda$pYuIt_4oA0QY5klXf-a-TH7vmHw(BaseFpvActivity baseFpvActivity0, ThermalCameraSceneSettingWidgetEvent events$ThermalCameraSceneSettingWidgetEvent0) {
        baseFpvActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$ThermalCameraSceneSettingWidgetEvent0);
    }

    public static void lambda$rVqKnhD5i_vM-IIDQAUl2ij2oHY(Boolean boolean0) {
    }

    public static boolean lambda$ryd7DRVKmp3w7u8ARiyg_zNb2sM(BaseFpvActivity baseFpvActivity0, Bundle bundle0) {
    }

    public static void lambda$tkQV_UBMfMeI02H70Zvg0RIN5XU(BaseFpvActivity baseFpvActivity0, DialogInterface dialogInterface0) {
        baseFpvActivity0.Kkkkkkkkkkkkkkk(dialogInterface0);
    }

    public static void lambda$vVEhLxPQImPgkcZKcRtBEVDUQbI(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
    }

    public static void lambda$vsT6ot4UIzJdN3RgbUMhuB-LzXs(BaseFpvActivity baseFpvActivity0, Information information0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        baseFpvActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(information0, materialDialog0, dialogAction0);
    }

    public static void lambda$xMv8TYCcYOZJZYWvr_WFax3ho3E(BaseFpvActivity baseFpvActivity0) {
    }

    public static Boolean lambda$yVDWBxLxFgT9anrkUqR2Q-lEta4(BaseFpvActivity baseFpvActivity0, Object[] arr_object) {
        return baseFpvActivity0.Wwwwwwwwwwwwww(arr_object);
    }

    public static void lambda$zLxz8-0piSy9mLZbYGsp1Tbs1cs(BaseFpvActivity baseFpvActivity0) {
    }

    public static ObservableSource lambda$zZ2za8xqZ6tljfwxxpV4kFKJOXk(BaseFpvActivity baseFpvActivity0, LEDsSettings lEDsSettings0) {
    }

    public static void lambda$zvfa0FJw8M6025Gs63O0VZ7B0Ss(BaseFpvActivity baseFpvActivity0, Subscriber subscriber0) {
    }

    public static void lambda$zxodydVnHJ2S5fDhBx58ONFs4d0(BaseFpvActivity baseFpvActivity0, SingleEmitter singleEmitter0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcOnlineRcsCountListener
    public void mo(int v) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.BaseFpvActivity.omkPp0jZ3X57bLqTeusrchgb0-U(this, v)));
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        LogUtil.w("ken", "onActivityResult requestCode:" + v);
        if(v == 33) {
            this.aYw();
            this.eRi.aZS();
            PlaybackWidget playbackWidget0 = this.eQG;
            if(playbackWidget0 != null) {
                playbackWidget0.setEnabled(false);
                TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
                Scheduler scheduler0 = AndroidSchedulers.eiu();
                -..Lambda.BaseFpvActivity.io5-wQ7NxxqWDkVC4DuX85NaNKw -$$Lambda$BaseFpvActivity$io5-wQ7NxxqWDkVC4DuX85NaNKw0 = new -..Lambda.BaseFpvActivity.io5-wQ7NxxqWDkVC4DuX85NaNKw(this);
                this.eRG = io.reactivex.Observable.just(Boolean.valueOf(true)).delay(1000L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$BaseFpvActivity$io5-wQ7NxxqWDkVC4DuX85NaNKw0);
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRG);
            }
            PlaybackWidget playbackWidget1 = this.eRr;
            if(playbackWidget1 != null) {
                playbackWidget1.setEnabled(false);
                TimeUnit timeUnit1 = TimeUnit.MILLISECONDS;
                Scheduler scheduler1 = AndroidSchedulers.eiu();
                -..Lambda.BaseFpvActivity.maMMpHsv1x00M_LLZFZYhZHTJGw -$$Lambda$BaseFpvActivity$maMMpHsv1x00M_LLZFZYhZHTJGw0 = new -..Lambda.BaseFpvActivity.maMMpHsv1x00M_LLZFZYhZHTJGw(this);
                this.eRH = io.reactivex.Observable.just(Boolean.valueOf(true)).delay(1000L, timeUnit1).observeOn(scheduler1).subscribe(-$$Lambda$BaseFpvActivity$maMMpHsv1x00M_LLZFZYhZHTJGw0);
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRH);
            }
        }
        VideoCameraManager.getInstance().resume();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        if(this.mDrawerLayout.B(0x800003)) {
            this.mDrawerLayout.A(0x800003);
            return;
        }
        if(this.mDrawerLayout.B(0x800005)) {
            this.mDrawerLayout.A(0x800005);
            return;
        }
        this.aYX();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    public void onEventConnectMcDialog(DataUpgradeConnectMcEvent dataUpgradeConnectMcEvent0) {
    }

    public void onEventDataUpgradeSuccess(DataUpgradeSuccessEvent dataUpgradeSuccessEvent0) {
        if(dataUpgradeSuccessEvent0 != null && (this.eEP != null && (this.eEP.isShowing()))) {
            this.eEP.dismiss();
        }
    }

    public void onEventLeftFragment(String s) {
    }

    public void onEventLiveShareUpdate(LiveVideoEvent liveVideoEvent0) {
    }

    public void onEventMinimizeOtherLiveView(SimpleEvent simpleEvent0) {
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {

        class com.dji.industry.pilot.manualflight.BaseFpvActivity.4 implements Consumer {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.4(BaseFpvActivity baseFpvActivity0) {
            }

            private static void Ssss(Throwable throwable0) throws Exception {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {

                class com.dji.industry.pilot.manualflight.BaseFpvActivity.4.1 implements OnClickListener {
                    final com.dji.industry.pilot.manualflight.BaseFpvActivity.4 eSd;

                    com.dji.industry.pilot.manualflight.BaseFpvActivity.4.1(com.dji.industry.pilot.manualflight.BaseFpvActivity.4 baseFpvActivity$40) {
                    }

                    private static void Ccccccccccc(Boolean boolean0) throws Exception {
                    }

                    private static void Sssssss(Throwable throwable0) throws Exception {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }

                    public static void lambda$EEKAebG7c7_Qu0U5X6dtcWFYC-8(Boolean boolean0) {
                    }

                    public static void lambda$eCmZ55C1ycECgdbxsU45fStXBhM(Throwable throwable0) {
                        com.dji.industry.pilot.manualflight.BaseFpvActivity.4.1.Sssssss(throwable0);
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            private static void ad(Boolean boolean0) throws Exception {
            }

            public static void lambda$BQPl6i6PAg-qk5nKlRW_apJrFY4(Boolean boolean0) {
            }

            public static void lambda$SQRNeKgNK6tPgu9mV4doyM21vkI(Throwable throwable0) {
            }
        }


        class com.dji.industry.pilot.manualflight.BaseFpvActivity.5 implements Consumer {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.5(BaseFpvActivity baseFpvActivity0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {

                class com.dji.industry.pilot.manualflight.BaseFpvActivity.5.1 implements OnClickListener {
                    final com.dji.industry.pilot.manualflight.BaseFpvActivity.5 eSe;

                    com.dji.industry.pilot.manualflight.BaseFpvActivity.5.1(com.dji.industry.pilot.manualflight.BaseFpvActivity.5 baseFpvActivity$50) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void onEventRCButton(RCButtonEvent rCButtonEvent0) {
        if(this.eRi.bao()) {
            return;
        }
        if(rCButtonEvent0.aoe()) {
            this.handleRCButtonEvent(rCButtonEvent0.aod());
        }
    }

    public void onEventRestoreOtherLiveView(SimpleEvent simpleEvent0) {
    }

    public void onEventSwitchMapPanel(SimpleEvent simpleEvent0) {
        if(this.eRm == this.eQK) {
            WindowChangeReporter.gb("6");
            this.onHideCompass(this.eQK);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(io.reactivex.Observable.empty().delay(300L, TimeUnit.MILLISECONDS, AndroidSchedulers.eiu()).doOnComplete(new -..Lambda.BaseFpvActivity.WDLWVNTlHqnHm4-gTxA7-xbWAog(this)).subscribe());
            return;
        }
        WindowChangeReporter.gb("4");
        this.eQK.bkg();
    }

    public void onEventSwitchMapPanel(Boolean boolean0) {
        if((boolean0.booleanValue()) && (this.eRM)) {
            this.aYX();
            return;
        }
        this.eRM = false;
    }

    public void onEventToggleGimbalFineTuneView(Boolean boolean0) {
    }

    public void onEventToggleHDMIDisplay(HDMIDisplayEvent hDMIDisplayEvent0) {
    }

    public void onEventToggleIsothermSettingPanel(Boolean boolean0) {
    }

    public void onEventToggleRightDrawer(SimpleEvent simpleEvent0) {
    }

    public void onEventToggleSDRLog(Boolean boolean0) {
    }

    private void onEventWatermarkWidgetShow(Integer integer0) {
    }

    public void onHideCompass(android.view.View view0) {

        class com.dji.industry.pilot.manualflight.BaseFpvActivity.8 extends AnimatorListenerAdapter {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.8() {
                BaseFpvActivity.this = baseFpvActivity0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onLowMemory() {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcControlFlightListener
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcGimbalStateListener
    public void onMultiRcControlGimbalStateChanged(MultiRcAuthority multiRcAuthority0) {
        if(!MultiRcUtils.getInstance().dJl()) {
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.BaseFpvActivity.eZAM4ynqm_U_IsTlrKaP6JAwERY(this, multiRcAuthority0)));
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onRestartFlight() {
        super.onRestartFlight();
        CompassDialogManager.getInstance().dismiss();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onSettingMenuClose(Boolean boolean0) {
        this.mDrawerLayout.A(0x800005);
    }

    public void onShowCompass(android.view.View view0) {

        class com.dji.industry.pilot.manualflight.BaseFpvActivity.6 extends AnimatorListenerAdapter {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.6() {
                BaseFpvActivity.this = baseFpvActivity0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class com.dji.industry.pilot.manualflight.BaseFpvActivity.7 extends AnimatorListenerAdapter {
            final BaseFpvActivity eSb;

            com.dji.industry.pilot.manualflight.BaseFpvActivity.7() {
                BaseFpvActivity.this = baseFpvActivity0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
    }

    public void onVideoFeedChanged(VideoStreamSourceHolder videoStreamSourceHolder0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onWindowFocusChanged(boolean z) {
    }

    private void q(CameraIndex cameraIndex0) {
        if(this.eiy != cameraIndex0) {
            this.eiy = cameraIndex0;
            HyperanalyticTipUIDelegate hyperanalyticTipUIDelegate0 = this.eRO;
            if(hyperanalyticTipUIDelegate0 != null) {
                hyperanalyticTipUIDelegate0.setKeyIndex(this.eiy.value());
            }
        }
    }

    public com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.View qq(int v) {
    }

    @Override  // com.dji.industry.pilot.view.diagnostics.MessageBoxManager$MessageBoxIconListener
    public void qr(int v) {
    }

    private void qs(int v) {
    }

    private boolean r(CameraIndex cameraIndex0) {
        if(this.eRi.Wwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0)) {
            LiveVideoStream liveVideoStream0 = VideoCameraManager.getInstance().axm();
            if(liveVideoStream0 != null && liveVideoStream0.getCameraIndex() == cameraIndex0) {
                return true;
            }
            VideoCameraParam videoCameraParam0 = new VideoCameraParam();
            videoCameraParam0.c(cameraIndex0);
            LiveVideoStream liveVideoStream1 = VideoCameraManager.getInstance().axn();
            if(liveVideoStream0 != null && liveVideoStream1 != null && liveVideoStream1.getCameraIndex() == cameraIndex0) {
                videoCameraParam0.c(liveVideoStream0.getCameraIndex());
            }
            else if(liveVideoStream1 != null) {
                videoCameraParam0.c(liveVideoStream1.getCameraIndex());
            }
            VideoCameraManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoCameraParam0);
            return true;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$View
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    class com.dji.industry.pilot.manualflight.BaseFpvActivity.12 implements DisplayManager.DisplayListener {
        final BaseFpvActivity eSb;

        com.dji.industry.pilot.manualflight.BaseFpvActivity.12(BaseFpvActivity baseFpvActivity0) {
        }

        @Override  // android.hardware.display.DisplayManager$DisplayListener
        public void onDisplayAdded(int v) {
        }

        @Override  // android.hardware.display.DisplayManager$DisplayListener
        public void onDisplayChanged(int v) {
        }

        @Override  // android.hardware.display.DisplayManager$DisplayListener
        public void onDisplayRemoved(int v) {
        }
    }


    class com.dji.industry.pilot.manualflight.BaseFpvActivity.14 {
        static final int[] cRl;
        static final int[] ctD;
        static final int[] eSc;

        static {
        }
    }


    class com.dji.industry.pilot.manualflight.BaseFpvActivity.2 implements PanoramaCaptureListener {
        final BaseFpvActivity eSb;

        com.dji.industry.pilot.manualflight.BaseFpvActivity.2(BaseFpvActivity baseFpvActivity0) {
        }

        @Override  // dji.ui.widget.controls.CameraCaptureWidget$PanoramaCaptureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaCaptureResult panoramaCaptureResult0) {
            Level diagnostics$Level0;
            new SimpleEvent("tag_set_action_bar_visible", Boolean.valueOf(true), this.eSb.eiy.value()).send();
            if(panoramaCaptureResult0 == null) {
                return;
            }
            if(panoramaCaptureResult0 == PanoramaCaptureResult.PANORAMA_CAPTURE_SUCCESS) {
                PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.PANORAMA_CAPTURE_SUCCESS);
                diagnostics$Level0 = Level.NOTIFY;
            }
            else {
                PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.PANORAMA_CAPTURE_STOP);
                diagnostics$Level0 = Level.WARNING;
            }
            RxBus.aWN().post(new Builder(DiagnosticsType.CAMERA).gv(PanoramaUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSb, panoramaCaptureResult0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics$Level0).ma(2180).apo());
        }

        @Override  // dji.ui.widget.controls.CameraCaptureWidget$PanoramaCaptureListener
        public void aZw() {
        }

        @Override  // dji.ui.widget.controls.CameraCaptureWidget$PanoramaCaptureListener
        public void aZx() {
        }

        @Override  // dji.ui.widget.controls.CameraCaptureWidget$PanoramaCaptureListener
        public void q(int v, int v1) {
        }

        @Override  // dji.ui.widget.controls.CameraCaptureWidget$PanoramaCaptureListener
        public void qt(int v) {
        }
    }


    class com.dji.industry.pilot.manualflight.BaseFpvActivity.3 implements View.OnClickListener {
        final BaseFpvActivity eSb;

        com.dji.industry.pilot.manualflight.BaseFpvActivity.3() {
            BaseFpvActivity.this = baseFpvActivity0;
            super();
        }

        private void Wwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
        }

        private void aPN() throws Exception {
            BaseFpvActivity.this.eQK.bkg();
        }

        public static void lambda$jB15oc7R_PDSlcjpcTWxbuWfAkU(com.dji.industry.pilot.manualflight.BaseFpvActivity.3 baseFpvActivity$30) {
        }

        public static void lambda$lMOrJP398lh3_bB-R20OFp8V_5E(com.dji.industry.pilot.manualflight.BaseFpvActivity.3 baseFpvActivity$30, RemoteControllerMode remoteControllerMode0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(android.view.View view0) {
        }
    }

}

