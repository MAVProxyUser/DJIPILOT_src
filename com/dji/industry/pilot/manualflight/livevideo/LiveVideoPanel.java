package com.dji.industry.pilot.manualflight.livevideo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector.OnTranslateGestureListener;
import com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalResolution;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.domain.model.PointF;
import com.dji.industry.pilot.domain.model.RectF;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.livevideo.VideoProxyView;
import com.dji.industry.pilot.flightbase.setting.payload.view.PayloadInfoWidget;
import com.dji.industry.pilot.manualflight.camera.AreaMeteringView.Mode;
import com.dji.industry.pilot.manualflight.camera.AreaMeteringView;
import com.dji.industry.pilot.manualflight.camera.CenterTargetView;
import com.dji.industry.pilot.manualflight.camera.CenterTargetViewIr;
import com.dji.industry.pilot.manualflight.camera.HyperanalyticStub;
import com.dji.industry.pilot.manualflight.camera.LaserRangingView;
import com.dji.industry.pilot.manualflight.camera.RoiView;
import com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateView;
import com.dji.industry.pilot.manualflight.livevideo.helper.DualLightVideoHelper;
import com.dji.industry.pilot.manualflight.livevideo.widgets.CameraParametersDisplay;
import com.dji.industry.pilot.manualflight.livevideo.widgets.ExposeFocusView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.FocusRingWheel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.GimbalMoveControllerWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.GimbalResetButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.OnTrackingModeSelectedListener;
import com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.TrackingMode;
import com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RequestGimbalControlButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar;
import com.dji.industry.pilot.manualflight.livevideo.widgets.SdCardDisplayWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.SpotlightGimbalModeButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.SpotlightTrackingView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.CameraLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.fovlayer.VideoFovLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.laserinfo.LaserInfoLazyWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGuideDialog;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadSettingPanel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalDigitalZoomWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2SettingPanel;
import com.dji.industry.pilot.tracking.TrackingObjectARView;
import com.dji.industry.pilot.tracking.smarttrack.SmartTrackService;
import com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView;
import com.dji.industry.pilot.utils.CameraUtils;
import com.dji.industry.pilot.utils.GimbalSourceManager;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.DualLight245DisplaySwitchView;
import com.dji.industry.pilot.view.DualLight247DisplaySwitchView;
import com.dji.industry.pilot.view.GD610StreamSwitcherView;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.dji.industry.pilot.view.WM245MulitTimesTextView;
import com.dji.industry.pilot.view.diagnostics.DiagnosticsRecyclerView;
import com.dji.industry.reporter.Reporter;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.FocusStatus;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo.MFDemarcateState;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.MultiRcUtils.MultiRcEnableListener;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.DULGridLine;
import dji.ui.internal.Events.CameraHyperanalyticPanelControlEvent;
import dji.ui.internal.Events.CameraMfDemarcateEvent;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import dji.ui.widget.HistogramWidget;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class LiveVideoPanel extends BaseLiveVideoPanel implements View.OnClickListener, OnTranslateGestureListener, OnCheckedChangeListener, KeyView, View, OnTrackingModeSelectedListener, IScreenShotView, MultiRcEnableListener {
    private static final String TAG;
    private float XA;
    private float XB;
    private CompositeDisposable cCd;
    private ThermalMeasurementMode cKL;
    private ViewState dDf;
    private DJIKey dSV;
    private KeyPresenter drg;
    private DJIKey dsx;
    private DJIKey dvq;
    private CameraMode dwF;
    private CameraType dwG;
    private DJIKey dwy;
    CameraInteractor dzs;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private boolean eRz;
    Presenter eWD;
    private DJIKey eXU;
    private Subscription eYy;
    private int eZB;
    private int eZC;
    private ViewTreeObserver.OnGlobalLayoutListener eZM;
    private FocusStatus eZm;
    private boolean faA;
    private int faB;
    private PIPPosition faC;
    private Vibrator faD;
    private TranslateGestureDetector faE;
    private LiveVideoMediator faF;
    private DJIKey faG;
    private DJIKey faH;
    private DJIKey faI;
    private DJIKey faJ;
    private DJIKey faK;
    private DJIKey faL;
    private DJIKey faM;
    private DJIKey faN;
    private DJIKey faO;
    private DJIKey faP;
    private DJIKey faQ;
    private DJIKey faR;
    private DJIKey faS;
    private DJIKey faT;
    private DJIKey faU;
    private boolean faV;
    private boolean faW;
    private CameraVideoStreamSource faX;
    private ExposureMode faY;
    private ExposureCompensation faZ;
    private boolean fae;
    private static final float far;
    private static final float fas;
    private static final int fat;
    private int[] fau;
    private int[] fav;
    private float faw;
    private float fax;
    private boolean fay;
    private boolean faz;
    private int fbA;
    private Animation fbB;
    private Disposable fbC;
    private Disposable fbD;
    private MFDemarcateState fbE;
    private FlightControllerKey fbF;
    private boolean fbG;
    private boolean fbH;
    private MultiRcGuideDialog fbI;
    private CompositeDisposable fbJ;
    private PointF fbK;
    private PayloadInfoWidget fbL;
    private boolean fbM;
    private boolean fbN;
    private SimpleDialog fbO;
    private SimpleDialog fbP;
    Point fbQ;
    private Disposable fbR;
    Rect fbS;
    private Size fbT;
    private Point fbU;
    private ShootPhotoMode fba;
    private ResolutionAndFrameRate fbb;
    private RightDial fbc;
    private boolean fbd;
    private boolean fbe;
    private boolean fbf;
    private boolean fbg;
    private boolean fbh;
    private Boolean fbi;
    XT2SettingPanel fbj;
    HyperanalyticStub fbk;
    private int fbl;
    GD610StreamSwitcherView fbm;
    DualLight245DisplaySwitchView fbn;
    DualLight247DisplaySwitchView fbo;
    HistogramWidget fbp;
    private TrackingMode fbq;
    private boolean fbr;
    private boolean fbs;
    private boolean fbt;
    private boolean fbu;
    private Subscription fbv;
    private MFDemarcateView fbw;
    private FocusMode fbx;
    private boolean fby;
    private int fbz;
    private boolean isProductConnected;
    AreaMeteringView mAreaMeteringView;
    CameraLayer mCameraLayerView;
    CameraParametersDisplay mCameraParametersDisplay;
    WM245MulitTimesTextView mCameraZoomMultiTimes;
    ImageView mControlGimbalIV;
    TextView mCurrentMulti;
    android.view.View mEdgeRectView;
    ExposeFocusView mExposeFocusView;
    LinearLayout mFocusFocalContainer;
    FocusRingWheel mFocusRingWheel;
    VideoFovLayer mFovLayerView;
    SpotlightGimbalModeButton mGimbalModeButton;
    GimbalMoveControllerWidget mGimbalMoveView;
    GimbalResetButton mGimbalResetButton;
    ImageView mIvTrackSendRect;
    LaserInfoLazyWidget mLaserInfoLazyWidget;
    LaserRangingView mLaserRangingView;
    android.view.View mLayer;
    LeftActionBar mLeftActionBar;
    RelativeLayout mLivevideoPanelLayout;
    NavigationLEDButton mNavigationLEDButton;
    PayloadActionBar mPayloadActionBar;
    ImageView mPayloadBtn;
    PayloadSettingPanel mPayloadSettingPanel;
    ImageButton mQuickActionBtn;
    RequestGimbalControlButton mRequestGimbalControlButton;
    RightActionBar mRightActionBar;
    SdCardDisplayWidget mSDCardStateWidget;
    SmartTrackView mSmartTrackView;
    RoiView mSpotMeteringView;
    SpotlightTrackingView mSpotlightTrackingView;
    TextView mTapMoveCenterTv;
    LinearLayout mTempLaserView;
    LinearLayout mTempLaserViewOld;
    ThermalDigitalZoomWidget mThermalDigitalZoomWidget;
    TrackingObjectARView mTrackingObjectARView;
    CenterTargetView mTvCenterTag;
    CenterTargetViewIr mTvCenterTagIr;
    TextView mTvExposeCenter;
    TextView mTvExposePoint;
    android.view.View mWaypointC1EditBtn;
    TextView mZoomPointIv;
    ZoomScaleWidget mZoomScaleWidget;

    static {
    }

    public LiveVideoPanel(Context context0) {
    }

    public LiveVideoPanel(Context context0, AttributeSet attributeSet0) {
    }

    public LiveVideoPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public float Cccc(float f) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public float Ccccc(float f) {
    }

    private void Illllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.15 implements SetCallback {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.15(LiveVideoPanel liveVideoPanel0) {
            }

            private void bgr() {
            }

            public static void lambda$O3VJ4XzPiFwtuHCrM9rTQosgqU8(com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.15 liveVideoPanel$150) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Illlllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.16 implements SetCallback {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.16(LiveVideoPanel liveVideoPanel0) {
            }

            private void bgr() {
            }

            public static void lambda$pUc9alCCLQ3_KK7yju0yJozaljY(com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.16 liveVideoPanel$160) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d("LiveVideoPanel", "set shootPhotoMode failure " + dJIError0.toString(), new Object[0]);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    protected boolean Kkkkkkkkk(float f, float f1) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.8 extends AnimatorListenerAdapter {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.8() {
                LiveVideoPanel.this = liveVideoPanel0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.7 extends AnimatorListenerAdapter {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.7(LiveVideoPanel liveVideoPanel0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void OO00000(Integer integer0) throws Exception {
    }

    private void OO000000(Integer integer0) throws Exception {
    }

    private static void Uuuuuuuuu(Throwable throwable0) throws Exception {
        DJILog.saveLog(("checkCanSurpassGca timeout, throwable=" + throwable0.getMessage()), LiveVideoPanel.TAG);
        ToastBox.dh(AndUtil.iY(0x7F111232));  // string:mission_common_time_out "Operation timed out"
    }

    private void Www(MotionEvent motionEvent0) {
    }

    static CameraIndex Wwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static CameraIndex Wwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static ViewState Wwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static Point Wwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static void Wwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public Rect Wwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public RectF Wwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static DULGridLine Wwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    static LiveVideoMediator Wwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
        return liveVideoPanel0.faF;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        if(this.fbk != null && this.eWD != null && swappableLayout$ViewState0 == ViewState.Maximal) {
            this.eWD.getCameraIndex();
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, float f, float f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, MotionEvent motionEvent0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
        return liveVideoPanel0.eZB;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    static ThermalMeasurementMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
        return liveVideoPanel0.cKL;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
        return cameraSetting$ThermalMeasurementMode0 == ThermalMeasurementMode.AREA_METERING ? Observable.just(Boolean.valueOf(true)) : this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode.AREA_METERING);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, float f, float f1) {
        view0.post(new -..Lambda.LiveVideoPanel.nEEMKKZ1HAxPrhLJc6zpsfWL_Tk(this, view0, f, f1));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
        if(cameraSetting$ThermalMeasurementMode0 != ThermalMeasurementMode.DISABLED) {
            this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode.DISABLED).retry(2L).doOnComplete(new -..Lambda.LiveVideoPanel.Z3TIkeka84wFxpvC87y-TS9Ob84(this)).subscribe();
            return;
        }
        this.mAreaMeteringView.setMode(Mode.Normal);
        if(this.mAreaMeteringView.getVisibility() == 0) {
            this.mAreaMeteringView.hide();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) throws Exception {
        this.fbK = pointF0;
        if(this.getTextureSize() != null && (this.avT())) {
            int v = (this.getWidth() - this.getTextureSize().getWidth()) / 2 + ((int)(((float)this.getTextureSize().getWidth()) * pointF0.x));
            int v1 = (this.getHeight() - this.getTextureSize().getHeight()) / 2 + ((int)(((float)this.getTextureSize().getHeight()) * pointF0.y));
            if(this.fbz != v || this.fbA != v1) {
                this.fbz = v;
                this.fbA = v1;
                if(this.eZm == FocusStatus.FOCUSING) {
                    if(CameraUtils.wN(this.eWD.getCameraIndex().value())) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mExposeFocusView, ((float)this.fbz), ((float)this.fbA));
                        return;
                    }
                    this.z(this.fbz, this.fbA);
                }
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    static PIPPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
        if(!this.fbd) {
            return;
        }
        if((!this.eWD.bdb() || this.faB == DisplayMode.MSX.value() || this.faB == DisplayMode.THERMAL_ONLY.value() ? this.fay : false)) {
            if(this.fbr) {
                this.mSpotMeteringView.bcX();
                this.mAreaMeteringView.hide();
                return;
            }
            if(cameraSetting$ThermalMeasurementMode0 == ThermalMeasurementMode.DISABLED) {
                this.mSpotMeteringView.bcX();
                this.mAreaMeteringView.hide();
                return;
            }
            if(cameraSetting$ThermalMeasurementMode0 == ThermalMeasurementMode.AREA_METERING) {
                LogUtil.e("state area metering", new Object[0]);
                if(this.fbq == TrackingMode.None) {
                    this.mAreaMeteringView.show();
                    this.mSpotMeteringView.bcX();
                    return;
                }
            }
            if(cameraSetting$ThermalMeasurementMode0 == ThermalMeasurementMode.SPOT_METERING) {
                this.mSpotMeteringView.showView();
                this.mAreaMeteringView.hide();
                return;
            }
            if(cameraSetting$ThermalMeasurementMode0 == ThermalMeasurementMode.AREA_METERING) {
                this.mAreaMeteringView.show();
                this.mSpotMeteringView.bcX();
                return;
            }
        }
        else {
            this.mSpotMeteringView.bcX();
            this.mAreaMeteringView.hide();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    static ThermalMeasurementMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusStatus settingsDefinitions$FocusStatus0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.1 implements Consumer {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.1(LiveVideoPanel liveVideoPanel0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar$OnTrackingModeSelectedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode leftActionBar$TrackingMode0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, android.view.View view0) {
        if(view0 == null) {
            return false;
        }
        if(this.fau == null) {
            this.fau = new int[2];
        }
        view0.getLocationOnScreen(this.fau);
        if(this.fav == null) {
            this.fav = new int[2];
            this.getLocationOnScreen(this.fav);
        }
        int[] arr_v = this.fav;
        int v = arr_v[0] + ((int)f);
        int v1 = arr_v[1] + ((int)f1);
        if(v >= this.fau[0] && v <= this.fau[0] + view0.getLayoutParams().width && (v1 >= this.fau[1] && v1 <= this.fau[1] + view0.getLayoutParams().height)) {
            return true;
        }
        if(view0.equals(this.mEdgeRectView)) {
            this.bfL();
        }
        return false;
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
        if(!this.fbd) {
            return true;
        }
        if(this.avT()) {
            this.fbi = null;
            this.faF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(translateGestureDetector0);
            if((CameraUtils.wW(this.duJ.value())) && this.fbq != TrackingMode.Hotspot) {
                if((CameraUtils.isDualLightCamera(this.dwG)) && (this.faB == DisplayMode.PIP.value() || this.faB == DisplayMode.VISUAL_ONLY.value())) {
                    return true;
                }
                this.mAreaMeteringView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(translateGestureDetector0.Rs(), ((float)((this.getWidth() - this.mAreaMeteringView.getWidth()) / 2)));
            }
        }
        return true;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0, int v, int v1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.3 implements Runnable {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.3(LiveVideoPanel liveVideoPanel0) {
            }

            @Override
            public void run() {
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwww(this.fbV);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s, Level diagnostics$Level0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPanel liveVideoPanel0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
        this.bfj();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraHyperanalyticPanelControlEvent events$CameraHyperanalyticPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMfDemarcateEvent events$CameraMfDemarcateEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0, Bitmap bitmap0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.dDf = swappableLayout$ViewState0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.mCameraLayerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.mCameraLayerView.is(this.eRz);
        this.mLaserInfoLazyWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.mLaserInfoLazyWidget.is(this.eRz);
        this.mFovLayerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.mFovLayerView.is(this.eRz);
        this.mSmartTrackView.Wwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        new SimpleEvent("view_state_change", swappableLayout$ViewState0, this.duJ.value()).send();
        PayloadInfoWidget payloadInfoWidget0 = this.fbL;
        if(payloadInfoWidget0 != null) {
            payloadInfoWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getViewState());
        }
        boolean z = true;
        this.mTrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dDf, 1);
        if(this.fbd) {
            HyperanalyticStub hyperanalyticStub0 = this.fbk;
            if(hyperanalyticStub0 != null) {
                hyperanalyticStub0.initView();
            }
            if(swappableLayout$ViewState0 == ViewState.Medium && (this.eWD.isThermalCamera()) && !this.eWD.bdb()) {
                this.v(this.getWidth(), this.getHeight());
            }
            int v = 8;
            this.mPayloadBtn.setVisibility((!this.faz || swappableLayout$ViewState0 != ViewState.Maximal ? 8 : 0));
            this.bfZ();
            this.mNavigationLEDButton.Wwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0 == ViewState.Maximal);
            this.mPayloadActionBar.setVisibility((PayloadDataRepository.getInstance().getPayloadIndex() != this.eWD.getCameraIndex().value() || swappableLayout$ViewState0 != ViewState.Maximal ? 8 : 0));
            this.mPayloadSettingPanel.setVisibility((PayloadDataRepository.getInstance().getPayloadIndex() != this.eWD.getCameraIndex().value() || swappableLayout$ViewState0 != ViewState.Maximal ? 8 : 0));
            this.mGimbalModeButton.setForceInvisible(swappableLayout$ViewState0 != ViewState.Maximal);
            this.mGimbalResetButton.setForceInvisible(swappableLayout$ViewState0 != ViewState.Maximal);
            RequestGimbalControlButton requestGimbalControlButton0 = this.mRequestGimbalControlButton;
            if(swappableLayout$ViewState0 == ViewState.Maximal) {
                z = false;
            }
            requestGimbalControlButton0.setForceInvisible(z);
            this.mLayer.setVisibility((swappableLayout$ViewState0 == ViewState.Maximal ? 0 : 8));
            android.view.View view0 = this.mWaypointC1EditBtn;
            if((this.fbG) && swappableLayout$ViewState0 == ViewState.Maximal) {
                v = 0;
            }
            view0.setVisibility(v);
            if(swappableLayout$ViewState0 == ViewState.Maximal) {
                this.bfA();
                this.eWD.bdU();
            }
            else {
                this.bfz();
                this.eWD.bdV();
            }
        }
        else {
            HyperanalyticStub hyperanalyticStub1 = this.fbk;
            if(hyperanalyticStub1 != null) {
                hyperanalyticStub1.initView();
            }
            if(swappableLayout$ViewState0 == ViewState.Medium && (this.eWD.isThermalCamera()) && !this.eWD.bdb()) {
                this.v(this.getWidth(), this.getHeight());
            }
            this.bfZ();
            if(swappableLayout$ViewState0 == ViewState.Maximal) {
                this.eWD.bdU();
            }
            else {
                this.eWD.bdV();
            }
            this.bfz();
        }
        this.bfu();
        this.bfn();
        this.bfj();
        this.onEventCheckUserGuide(null);
        this.eWD.bdB();
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    private static void aZ(android.view.View view0) {
    }

    public boolean aqj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel, com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public boolean avT() {
    }

    private void ba(android.view.View view0) {
        GimbalSourceManager.getInstance().Kkkk(new byte[]{1, 0, 0, 0});
        if(this.dDm != null) {
            this.dDm.setVisibility(8);
        }
    }

    private void bb(android.view.View view0) {
    }

    private void bc(android.view.View view0) {
        this.bfG();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void beE() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.10 implements Runnable {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.10(LiveVideoPanel liveVideoPanel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void beF() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.11 implements Runnable {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.11(LiveVideoPanel liveVideoPanel0) {
            }

            @Override
            public void run() {
                this.fbV.mTvExposeCenter.setVisibility(8);
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void beG() {
    }

    private void beH() {
    }

    private void beI() {
    }

    public void beJ() {
        this.eRz = false;
    }

    private boolean beL() {
    }

    private void bfA() {
    }

    public void bfB() {
    }

    private boolean bfC() {
    }

    private void bfD() {
    }

    private void bfE() {
    }

    private void bfF() {
    }

    private void bfG() {
    }

    private void bfH() {
    }

    private void bfI() {
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.mQuickActionBtn.getLayoutParams();
        if(relativeLayout$LayoutParams0.leftMargin < 0) {
            return;
        }
        ChangeBounds changeBounds0 = new ChangeBounds();
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup)this.mQuickActionBtn.getParent()), changeBounds0);
        relativeLayout$LayoutParams0.leftMargin = -this.mQuickActionBtn.getWidth() * 2;
        this.mQuickActionBtn.setLayoutParams(relativeLayout$LayoutParams0);
    }

    private void bfJ() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.9 implements Consumer {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.9() {
                LiveVideoPanel.this = liveVideoPanel0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void bfK() {
    }

    protected void bfL() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.12 implements Consumer {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.12(LiveVideoPanel liveVideoPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    protected boolean bfM() {
        if(this.fbi == null) {
            this.fbi = Boolean.valueOf(this.eWD.bdu());
        }
        return this.fbi.booleanValue();
    }

    public void bfN() {
    }

    private void bfO() {
    }

    private void bfP() {
    }

    private void bfQ() {
    }

    private void bfR() {
    }

    private void bfS() {
    }

    private void bfT() {
        HyperanalyticStub hyperanalyticStub0 = this.fbk;
        if(hyperanalyticStub0 != null) {
            hyperanalyticStub0.setVisibility(8);
        }
    }

    private void bfU() {
    }

    private void bfV() {
    }

    private void bfW() {
    }

    private void bfX() {
    }

    public void bfY() {
    }

    private void bfZ() {
        HyperanalyticStub hyperanalyticStub0 = this.fbk;
        if(hyperanalyticStub0 == null) {
            return;
        }
        hyperanalyticStub0.setVisibility((this.getViewState() != ViewState.Maximal || !this.fbs || (CameraMode.MEDIA_DOWNLOAD.equals(this.dwF)) ? 8 : 0));
        if(this.fbk.getVisibility() == 0) {
            this.fbk.bcU();
        }
    }

    private void bfi() {
    }

    private void bfj() {
    }

    private void bfk() {
    }

    private void bfl() {
    }

    private void bfm() {
        if(this.fbo == null) {
            return;
        }
        if(this.dDf == ViewState.Maximal && (CommonUtil.isWM247Camera(this.duJ.value()))) {
            this.fbo.setVisibility(0);
            return;
        }
        this.fbo.setVisibility(8);
    }

    private void bfn() {
    }

    private void bfo() {
    }

    private void bfp() {
    }

    private void bfq() {
    }

    private void bfr() {
    }

    private void bfs() {
    }

    private void bft() {
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.mVideoView.getLayoutParams();
        this.x(relativeLayout$LayoutParams0.width, relativeLayout$LayoutParams0.height);
    }

    private void bfu() {
    }

    private void bfv() {
    }

    private void bfw() {
    }

    private boolean bfx() {
    }

    private void bfy() {
    }

    private void bfz() {
        this.mLeftActionBar.hide();
        this.mRightActionBar.hide();
        this.mNavigationLEDButton.Wwwwwwwwwwwwwwwwwwwww(false);
        this.mGimbalModeButton.setForceInvisible(true);
        this.mGimbalResetButton.setForceInvisible(true);
        this.mRequestGimbalControlButton.setForceInvisible(true);
        this.ia(true);
        this.mPayloadActionBar.setVisibility(8);
        PayloadInfoWidget payloadInfoWidget0 = this.fbL;
        if(payloadInfoWidget0 != null) {
            payloadInfoWidget0.setVisibility(8);
        }
    }

    private boolean bga() {
    }

    private void bgb() {
        this.bfu();
        this.bgc();
    }

    private void bgc() {
    }

    private void bgd() {
    }

    private void bge() {
    }

    private void bgf() {
    }

    private void bgg() {
    }

    private void bgh() {
    }

    private void bgi() throws Exception {
        this.mAreaMeteringView.setMode(Mode.Normal);
        if(this.mAreaMeteringView.getVisibility() == 0) {
            this.mAreaMeteringView.hide();
        }
    }

    private void bgj() throws Exception {
    }

    private void bgk() throws Exception {
    }

    private void bgl() throws Exception {
    }

    private void bgm() {
    }

    private void bgn() {
    }

    private void bgo() {
    }

    private void bgp() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String bgq() {
    }

    private void bu(Boolean boolean0) throws Exception {
    }

    private void bv(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            if(!this.beL()) {
                String s = AndUtil.iY(0x7F111400);  // string:multi_rc_success_surpass_gca "Obtained control of current gimbal"
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType.GIMBAL, s);
                this.bfP();
            }
            Reporter.getInstance().fN("DPilot_gimbalcontrol");
            return;
        }
        DJILog.saveLog(("middlelayer: setLiveVideoStream: videoStream is not null, mCameraIndex=" + this.duJ.name() + ", MultiRcAuthority.getInstance()=" + MultiRcAuthority.getInstance().toString()), "MultiRcLog");
        MultiRcManager.getInstance().agt();
    }

    private ObservableSource bw(Boolean boolean0) throws Exception {
    }

    private void bx(Boolean boolean0) throws Exception {
        if((boolean0.booleanValue()) && this.fbq == TrackingMode.Hotspot) {
            this.mAreaMeteringView.setMode(Mode.HeatTracking);
            this.mAreaMeteringView.show();
        }
    }

    private ObservableSource by(Boolean boolean0) throws Exception {
        return !boolean0.booleanValue() || this.fbq != TrackingMode.Hotspot ? Observable.just(Boolean.valueOf(false)) : this.eWD.Wwwwwwwwwwwwwwwwwwwwww(this.mAreaMeteringView.getAxisRect());
    }

    private void bz(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void dw(boolean z) {
    }

    private Animation getAutoFocusAnim() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public int getLayout() {
    }

    private android.view.View getNoVideoMessageView() {
        if(this.avT()) {
            if(this.dDn != null) {
                this.dDn.setVisibility(8);
            }
            if(MultiRcManager.getInstance().Mm(this.duJ)) {
                this.bfi();
                this.bringChildToFront(this.dDm);
                ((LinearLayout)this.dDm.findViewById(0x7F0A0737)).setVisibility(0);  // id:ll_enter_fpv_view
                ((TextView)this.dDm.findViewById(0x7F0A0921)).setText(0x7F111031);  // id:no_video_reason_tv
                Button button0 = (Button)this.dDm.findViewById(0x7F0A01AB);  // id:btn_enter_fpv_view
                button0.setText(0x7F1100FC);  // string:app_retry "Retry"
                button0.setOnClickListener(new -..Lambda.LiveVideoPanel.Z2-XgvKJrmdzUIMGKsmqGNkOv-Y(this));
                return this.dDm;
            }
            if(MultiRcManager.getInstance().Gz()) {
                this.bfi();
                this.bringChildToFront(this.dDm);
                ((LinearLayout)this.dDm.findViewById(0x7F0A0737)).setVisibility(0);  // id:ll_enter_fpv_view
                ((TextView)this.dDm.findViewById(0x7F0A0921)).setText(0x7F11010C);  // id:no_video_reason_tv
                Button button1 = (Button)this.dDm.findViewById(0x7F0A01AB);  // id:btn_enter_fpv_view
                button1.setText(0x7F11010B);  // string:base_livevideo_enter_fpv_view "Enter Camera View"
                button1.setOnClickListener(new -..Lambda.LiveVideoPanel.Vi9uz6qsD3R3m6gwfxvhooezPN4(this));
                return this.dDm;
            }
            this.bfi();
            this.bringChildToFront(this.dDm);
            ((LinearLayout)this.dDm.findViewById(0x7F0A0737)).setVisibility(8);  // id:ll_enter_fpv_view
            this.dDm.bringToFront();
            return this.dDm;
        }
        if(this.dDn == null) {
            ViewStub viewStub0 = (ViewStub)this.findViewById(0x7F0A091E);  // id:no_video_min_window_vs
            if(viewStub0 != null) {
                this.dDn = viewStub0.inflate();
            }
        }
        if(this.dDm != null) {
            this.dDm.setVisibility(8);
        }
        return this.dDn;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public Size getTextureSize() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$View
    public void hQ(boolean z) {
    }

    public void hR(boolean z) {
    }

    @Override  // dji.midware.util.MultiRcUtils$MultiRcEnableListener
    public void hS(boolean z) {
    }

    private void hW(boolean z) {
    }

    private void hX(boolean z) {
        if(z) {
            this.mTvExposeCenter.setVisibility(8);
            this.mTvExposePoint.setVisibility(8);
            if(this.eWD.bdw()) {
                this.faF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode.TAP_ZOOM);
            }
            else {
                this.faF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode.FOCUS);
            }
            this.bfE();
            return;
        }
        this.mZoomPointIv.setVisibility(8);
        this.mZoomPointIv.clearAnimation();
        this.faF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode.NORMAL);
    }

    private void hY(boolean z) {
    }

    private void hZ(boolean z) {
    }

    private void ia(boolean z) {
    }

    private void initialize() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void initializeInjector() {
        if(this.isInEditMode()) {
            return;
        }
        DaggerLiveVideoComponent.bdq().Illllllllllllllllllllllll(((AppActivity)this.getContext()).getAppComponent()).Kkkk(((AppActivity)this.getContext()).getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LiveVideoModule(this)).bdr().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$5dMahh8u2NYUJKPPtrBpiYmFgek(LiveVideoPanel liveVideoPanel0, CameraHyperanalyticPanelControlEvent events$CameraHyperanalyticPanelControlEvent0) {
    }

    public static void lambda$6SH5VNnN7PLHlFuaBDg-A503LXY(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$6TT63M9xnF2pxMtR7FyRidhXqBU(LiveVideoPanel liveVideoPanel0) {
    }

    public static ObservableSource lambda$B3aw0cWB8lLfGTohe0qxpAW3N9U(LiveVideoPanel liveVideoPanel0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    public static void lambda$BIuKcMCgIQLjiArMC-uTRWBUum4(LiveVideoPanel liveVideoPanel0, CameraMfDemarcateEvent events$CameraMfDemarcateEvent0) {
    }

    public static ObservableSource lambda$BZnl9x8TCt7hPzC8GQwgLvHfGW4(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$C4-ZPHAUPuGsReXEULTmemjKhBc(LiveVideoPanel liveVideoPanel0, PointF pointF0) {
    }

    public static void lambda$DVvVp42eWob3-dQobh6ibwh7cSI(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$ESKVEiO3oqgUBlbwcSUCwj4YaLc(LiveVideoPanel liveVideoPanel0) {
        liveVideoPanel0.bgp();
    }

    public static void lambda$KjyleGC_6zUURyQALkW5Jt7yv2o(LiveVideoPanel liveVideoPanel0, Integer integer0) {
        liveVideoPanel0.OO00000(integer0);
    }

    public static void lambda$LLkemH1_ure-fMFk3uCkrZtGQ6k(LiveVideoPanel liveVideoPanel0) {
    }

    public static boolean lambda$LZRVjsEAf1Rmfl23rNg9qGyrVuM(LiveVideoPanel liveVideoPanel0, android.view.View view0, MotionEvent motionEvent0) {
    }

    public static ObservableSource lambda$MUTw-v5YAqa6M0jdnQdPKcE8moU(LiveVideoPanel liveVideoPanel0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    public static void lambda$P7o0WN3-G-9sVVpr0JRjpm9uRlo(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$R4MTNzx31Ec0JATLDHGpMiZRPNE(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$T9TIj-d2lxK2-XPAQ0nV7MiH7z0(LiveVideoPanel liveVideoPanel0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$UDdTZt_wou1GM1QDr392MnA3fOk(LiveVideoPanel liveVideoPanel0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$Vi9uz6qsD3R3m6gwfxvhooezPN4(LiveVideoPanel liveVideoPanel0, android.view.View view0) {
    }

    public static void lambda$Xm_sSmrOjI5TuhIMK98N--OrG8k(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$YLELplujgOqFlQbhSOzJI6k2Ar0(LiveVideoPanel liveVideoPanel0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    public static void lambda$Z2-XgvKJrmdzUIMGKsmqGNkOv-Y(LiveVideoPanel liveVideoPanel0, android.view.View view0) {
        liveVideoPanel0.bb(view0);
    }

    public static void lambda$Z3TIkeka84wFxpvC87y-TS9Ob84(LiveVideoPanel liveVideoPanel0) {
    }

    public static ObservableSource lambda$ZLnAFvQDy841-cw6cxLJTTLknaE(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$ZlB57MxRoibH0o8XwZHOTeVNZf8(Throwable throwable0) {
    }

    public static void lambda$bMc0MuS_4hL3LWCqg6ym5o06vmw(List list0, SingleEmitter singleEmitter0, Bitmap bitmap0) {
    }

    public static void lambda$c6kFqTL6i4sl55d2VVa9CwZCqCE(LiveVideoPanel liveVideoPanel0, Integer integer0) {
        liveVideoPanel0.OO000000(integer0);
    }

    public static void lambda$chOd_fJKX7G3mjzdUc6fwr9NRP4(LiveVideoPanel liveVideoPanel0, android.view.View view0) {
    }

    public static void lambda$ei-rqIX_iFzo9Ki9mw_qf6M7_98(LiveVideoPanel liveVideoPanel0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$eitF7rt_877gXgqSd5f9WT-CJnE(LiveVideoPanel liveVideoPanel0, FocusStatus settingsDefinitions$FocusStatus0) {
    }

    public static void lambda$elshRIyIZL6eQP5DygmYW_iUkGQ(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$geOT6aF6Pzim-q4s_Al44yDfN9o(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$hMGy0pvGXP-YTHkWoXyfrI37ne8(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$lWdCdRRJ-XLkAvqGtBPttuJl4Tc(LiveVideoPanel liveVideoPanel0, SmartTrackState smartTrackState0) {
    }

    public static void lambda$mKs4Ul_Nwpnv5v7Lxc0GJnXWTLQ(LiveVideoPanel liveVideoPanel0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$mnbVlR-_dd93waDwtXmPLzmXs3o(LiveVideoPanel liveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$nEEMKKZ1HAxPrhLJc6zpsfWL_Tk(LiveVideoPanel liveVideoPanel0, android.view.View view0, float f, float f1) {
    }

    public static void lambda$pe5hs_XMUcHnIAFMWW4djQqzPlg(LiveVideoPanel liveVideoPanel0, int v, int v1, ThermalProfile cameraSetting$ThermalProfile0) {
    }

    public static void lambda$sUYFdnFIYUBFUSvMElomD7BUhHQ(LiveVideoPanel liveVideoPanel0) {
    }

    public static void lambda$u3mj7m8Ri0yvW2CTs7klTSKGk9A(LiveVideoPanel liveVideoPanel0, FocusMode settingsDefinitions$FocusMode0) {
        liveVideoPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$FocusMode0);
    }

    public static Boolean lambda$vASfAtF1M3msCcUDw3bxnDPFAlA(LiveVideoPanel liveVideoPanel0, Integer integer0, Integer integer1) {
        return liveVideoPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, integer1);
    }

    public static void lambda$xNxKFqifMqY23qGqZMO_XnTdtg0(LiveVideoPanel liveVideoPanel0, ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    public static void lambda$yLG4AAzprgEwTFuAkUpOS8oXjJM(LiveVideoPanel liveVideoPanel0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    public static void lambda$ysQeZl12rk9L6tpOuqwnzwTtyvw(android.view.View view0) {
    }

    public void mo(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onDetachedFromWindow() {
    }

    public void onDiagnosticsViewContentChanged(DiagnosticsRecyclerView diagnosticsRecyclerView0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public boolean onDoubleTap(MotionEvent motionEvent0) {
        if((this.avT()) && (this.fbd) && this.faF != null && (CameraUtils.wP(this.eWD.getCameraIndex().value())) && SmartTrackService.getInstance().getCurrentState() != SmartTrackState.SPOTLIGHT && !this.faA && !this.fbN) {
            boolean z = this.faF.Wwww(motionEvent0);
            if(z) {
                this.mTapMoveCenterTv.clearAnimation();
                this.mTapMoveCenterTv.setAlpha(1.0f);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTapMoveCenterTv, motionEvent0.getX(), motionEvent0.getY());
                this.mTapMoveCenterTv.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() {
                    final LiveVideoPanel fbV;

                    @Override  // android.animation.AnimatorListenerAdapter
                    public void onAnimationEnd(Animator animator0) {
                    }

                    @Override  // android.animation.AnimatorListenerAdapter
                    public void onAnimationStart(Animator animator0) {
                    }
                }).setDuration(1000L).start();
            }
            return z;
        }
        return false;
    }

    public void onEventCameraUserGuideOnClose(SimpleEvent simpleEvent0) {
    }

    public void onEventCheckUserGuide(SimpleEvent simpleEvent0) {
    }

    public void onEventHyperanalyticVisible(SimpleEvent simpleEvent0) {
    }

    public void onEventPayLoadInfoWidgetShow(Boolean boolean0) {
    }

    public void onEventSetActionVisible(SimpleEvent simpleEvent0) {
    }

    public void onEventShowLimitEdgeRectView(SimpleEvent simpleEvent0) {
    }

    public void onEventToggleGimbalFineTuneView(Boolean boolean0) {
    }

    @Subscribe(tags = {@Tag("tag_xt2_msx_setting_visible_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventToggleXT2MsxLevelSetting(SimpleEvent simpleEvent0) {
        if(simpleEvent0.getCameraIndex() != this.eWD.getCameraIndex().value()) {
            return;
        }
        this.fbt = ((Boolean)simpleEvent0.getValue()).booleanValue();
    }

    public void onEventToggleXT2OffsetSetting(SimpleEvent simpleEvent0) {
    }

    public void onEventUpdateCurrentMulti(SimpleEvent simpleEvent0) {
    }

    @Subscribe(tags = {@Tag("tag_update_live_mediator_tap_mode")}, thread = EventThread.MAIN_THREAD)
    public void onEventUpdateLiveMediatorTapMode(SimpleEvent simpleEvent0) {
        if(simpleEvent0.getValue() != null && this.faF != null && simpleEvent0.getCameraIndex() == this.duJ.value()) {
            if(this.dwG == CameraType.DJICameraTypeWM247) {
                return;
            }
            this.faF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TapMode)simpleEvent0.getValue()));
            this.bfE();
        }
    }

    public void onEventUpdateLiveVideoPanel(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onLongPress(MotionEvent motionEvent0) {
        if((this.avT()) && (this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) && !this.faF.isTracking() && !this.faF.bfb() && this.mExposeFocusView.getVisibility() != 0 && (this.fbd)) {
            this.mTvExposePoint.setVisibility(8);
            this.faF.hT(true);
            this.Www(motionEvent0);
            this.faD.vibrate(100L);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        if((this.fbd) && !this.faA) {
            this.bfF();
            this.bfE();
            if((this.avT()) && !this.awb()) {
                TapMode liveVideoMediator$TapMode0 = this.faF.bfc();
                if(TapMode.TAP_ZOOM == liveVideoMediator$TapMode0) {
                    if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                        this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(motionEvent0);
                        return this.faF.Wwwww(motionEvent0);
                    }
                }
                else if(TapMode.TAP_MOVE_CENTER == liveVideoMediator$TapMode0) {
                    if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                        this.Kkkkkkkkkkkkkkkkkkkkkkkkk(motionEvent0);
                        return this.faF.Wwwww(motionEvent0);
                    }
                }
                else if(TapMode.FOCUS == liveVideoMediator$TapMode0) {
                    if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                        this.fby = true;
                        this.z(((int)motionEvent0.getX()), ((int)motionEvent0.getY()));
                        return this.faF.Wwwww(motionEvent0);
                    }
                }
                else if(TapMode.NORMAL == liveVideoMediator$TapMode0 && (this.eWD.avQ()) && (this.bfx()) && this.dwF != CameraMode.RECORD_VIDEO) {
                    if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                        if(this.faY == ExposureMode.MANUAL && this.dwG != CameraType.DJIPayloadCamera) {
                            Builder diagnostics$Builder0 = new Builder(DiagnosticsType.CAMERA).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING).gv("Manual exposure is enabled. Metering is disabled.");
                            RxBus.aWN().post(diagnostics$Builder0.apo());
                            return false;
                        }
                        this.Kkkkkkkkkkkkkkkkkkkkkkkk(motionEvent0);
                        return this.faF.Wwwww(motionEvent0);
                    }
                }
                else if(TapMode.NEW_EXPOSE == liveVideoMediator$TapMode0) {
                    if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                        if(this.faY == ExposureMode.MANUAL && this.dwG != CameraType.DJIPayloadCamera) {
                            Builder diagnostics$Builder1 = new Builder(DiagnosticsType.CAMERA).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING).gv("Manual exposure is enabled. Metering is disabled.");
                            RxBus.aWN().post(diagnostics$Builder1.apo());
                            return false;
                        }
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mExposeFocusView, motionEvent0.getX(), motionEvent0.getY());
                        return this.faF.Wwwww(motionEvent0);
                    }
                }
                else if(TapMode.NEW_FOCUS != liveVideoMediator$TapMode0 && TapMode.NEW_EXPOSE_FOCUS != liveVideoMediator$TapMode0) {
                    if(TapMode.NONE == liveVideoMediator$TapMode0) {
                        if(this.faV) {
                            ToastBox.iU(0x7F110795);  // string:fpv_cant_metering_ae "AE locked. Metering disabled."
                            return false;
                        }
                    }
                    else if((this.fay) && this.fbq != TrackingMode.Hotspot && (this.faB == DisplayMode.THERMAL_ONLY.value() || this.faB == DisplayMode.MSX.value() || !this.eWD.bdb()) && (this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY()))) {
                        if((CameraUtils.wX(this.duJ.value())) && this.cKL != ThermalMeasurementMode.SPOT_METERING) {
                            this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode.SPOT_METERING).retry(3L).subscribe();
                        }
                        else if(this.cKL != ThermalMeasurementMode.SPOT_METERING && this.cKL != ThermalMeasurementMode.DISABLED) {
                            this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode.SPOT_METERING).retry(3L).subscribe();
                        }
                        this.mSpotMeteringView.Wwwwww(motionEvent0);
                        return false;
                    }
                }
                else if(this.Kkkkkkkkk(motionEvent0.getX(), motionEvent0.getY())) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mExposeFocusView, motionEvent0.getX(), motionEvent0.getY());
                    return this.faF.Wwwww(motionEvent0);
                }
            }
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.5 implements Runnable {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.5(LiveVideoPanel liveVideoPanel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onWaypointEditOnFlyChange(Boolean boolean0) {
    }

    private void qP(int v) {
    }

    private void s(int v, int v1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.13 implements Runnable {
            final int dDY;
            final LiveVideoPanel fbV;
            final int val$height;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.13(LiveVideoPanel liveVideoPanel0, int v, int v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void setControlGimbal(boolean z) {
        this.fbe = this.fbd;
        this.fbd = z;
        this.bgb();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void setLiveVideoStream(LiveVideoStream liveVideoStream0) {
        super.setLiveVideoStream(liveVideoStream0);
        if(liveVideoStream0 != null) {
            DJILog.saveLog(("middlelayer: setLiveVideoStream: videoStream is not null, mCameraIndex=" + this.duJ.name() + ", MultiRcAuthority.getInstance()=" + "MultiRcAuthority{mMultiRcCount=0, mMultiRcAppsCount=0, mRcsOnlineState=[false, false], mAppsOnlineState=[false, false], mControlFlight=false, mLockControlFlight=false, mProhibitControlFlight=false, mControlGimbalsState=[false, false, false], mOtherRcControlGimbalsState=[false, false, false]}"), "MultiRcLog");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority.getInstance());
            return;
        }
        this.fbe = false;
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    protected void u(int v, int v1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.2 implements Consumer {
            final int dDY;
            final LiveVideoPanel fbV;
            final int fbW;
            final int fbX;
            final int fbY;
            final int fbZ;
            final int val$height;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.2(LiveVideoPanel liveVideoPanel0, int v, int v1, int v2, int v3, int v4, int v5) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
                float f = this.fbV.dwG == CameraType.DJICameraTypeGD610TripleLight ? 1.333333f : DualLightVideoHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraSetting$ThermalProfile0);
                int v = this.fbV.getHeight();
                int v1 = this.fbV.getWidth();
                RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwwww(this.fbV).getLayoutParams();
                relativeLayout$LayoutParams0.width = (int)(((float)this.dDY) * (((float)v) * 1.0f / (((float)this.val$height) * 1.0f)));
                relativeLayout$LayoutParams0.height = v;
                relativeLayout$LayoutParams0.leftMargin = -(relativeLayout$LayoutParams0.width - v1) / 2;
                relativeLayout$LayoutParams0.rightMargin = -(relativeLayout$LayoutParams0.width - v1) / 2;
                relativeLayout$LayoutParams0.addRule(13, -1);
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwww(this.fbV).setLayoutParams(relativeLayout$LayoutParams0);
                this.fbV.w(((int)(((float)relativeLayout$LayoutParams0.height) * f)), relativeLayout$LayoutParams0.height);
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fbV, ((int)(((float)relativeLayout$LayoutParams0.height) * f)), relativeLayout$LayoutParams0.height);
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fbV, ((int)(((float)relativeLayout$LayoutParams0.height) * f)), relativeLayout$LayoutParams0.height);
                float f1 = f * ((float)v);
                int[] arr_v = new int[2];
                int v2 = ((int)(((float)this.dDY) - f1)) / 2;
                arr_v[0] = this.fbW + v2;
                arr_v[1] = this.fbX - v2;
                this.fbV.mSpotMeteringView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, new int[]{this.fbY, this.fbZ});
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.fbV.mAreaMeteringView.getLayoutParams();
                frameLayout$LayoutParams0.width = (int)f1;
                frameLayout$LayoutParams0.height = v;
                this.fbV.mAreaMeteringView.setLayoutParams(frameLayout$LayoutParams0);
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.fbV.mEdgeRectView.getLayoutParams();
                this.fbV.mAreaMeteringView.Kkkkkkkkkkkkkkkk(((float)viewGroup$LayoutParams0.width), ((float)viewGroup$LayoutParams0.height));
                if(this.fbV.dDl != null) {
                    RelativeLayout.LayoutParams relativeLayout$LayoutParams1 = new RelativeLayout.LayoutParams(((int)f1), v);
                    relativeLayout$LayoutParams1.addRule(13, -1);
                    LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwww(this.fbV).setLayoutParams(relativeLayout$LayoutParams1);
                }
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    private void v(int v, int v1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.4 implements Consumer {
            final LiveVideoPanel fbV;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.4(LiveVideoPanel liveVideoPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
                float f = 1.333333f;
                if(cameraSetting$ThermalProfile0.aoX() == null) {
                    f = 1.25f;
                }
                else if(cameraSetting$ThermalProfile0.aoX() == ThermalResolution.RESOLUTION_336x256) {
                    f = 1.3125f;
                }
                else if(cameraSetting$ThermalProfile0.aoX() == ThermalResolution.RESOLUTION_640x512 || cameraSetting$ThermalProfile0.aoX() != ThermalResolution.RESOLUTION_384x288 && cameraSetting$ThermalProfile0.aoX() != ThermalResolution.RESOLUTION_1024x768) {
                    f = 1.25f;
                }
                int v = this.fbV.getHeight();
                LogUtil.d(("panelHeight " + v), new Object[0]);
                RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)LiveVideoPanel.Wwwwwwwwwwwwwwwwwwww(this.fbV).getLayoutParams();
                relativeLayout$LayoutParams0.width = (int)(((float)v) * f);
                relativeLayout$LayoutParams0.height = v;
                relativeLayout$LayoutParams0.addRule(13, -1);
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwww(this.fbV).setLayoutParams(relativeLayout$LayoutParams0);
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fbV, relativeLayout$LayoutParams0.width, relativeLayout$LayoutParams0.height);
                int v1 = (this.fbV.getWidth() - relativeLayout$LayoutParams0.width) / 2;
                int v2 = relativeLayout$LayoutParams0.width + v1;
                int v3 = (this.fbV.getHeight() - relativeLayout$LayoutParams0.height) / 2;
                this.fbV.mSpotMeteringView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new int[]{v1, v2}, new int[]{v3, relativeLayout$LayoutParams0.height + v3});
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.fbV.mAreaMeteringView.getLayoutParams();
                viewGroup$LayoutParams0.width = relativeLayout$LayoutParams0.width;
                viewGroup$LayoutParams0.height = relativeLayout$LayoutParams0.height;
                int v4 = this.fbV.mEdgeRectView.getWidth() <= relativeLayout$LayoutParams0.width ? this.fbV.mEdgeRectView.getWidth() : relativeLayout$LayoutParams0.width;
                LiveVideoPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fbV, ((int)(((float)v4) / 0.85f)), relativeLayout$LayoutParams0.height);
                this.fbV.mAreaMeteringView.setLayoutParams(viewGroup$LayoutParams0);
                this.fbV.mAreaMeteringView.Kkkkkkkkkkkkkkkk(((float)v4), ((float)this.fbV.mEdgeRectView.getHeight()));
                LiveVideoPanel.Wwwwwwwwwwwwwwwwww(this.fbV);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void w(int v, int v1) {
    }

    private void x(int v, int v1) {
    }

    private Point y(int v, int v1) {
    }

    private void z(int v, int v1) {
        if((this.avT()) && (this.bfC())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mZoomPointIv, ((float)v), ((float)v1));
            if(this.fbC != null && !this.fbC.isDisposed()) {
                this.fbC.dispose();
            }
            this.fbC = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LiveVideoPanel.sUYFdnFIYUBFUSvMElomD7BUhHQ(this), 2500L, TimeUnit.MILLISECONDS);
        }
    }

    class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.14 implements ViewTreeObserver.OnGlobalLayoutListener {
        android.graphics.RectF eZN;
        final LiveVideoPanel fbV;

        com.dji.industry.pilot.manualflight.livevideo.LiveVideoPanel.14() {
            LiveVideoPanel.this = liveVideoPanel0;
            super();
            this.eZN = new android.graphics.RectF();
        }

        @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
        public void onGlobalLayout() {
        }
    }

}

