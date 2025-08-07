package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent.ComponentKey;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.camera.HyperanalyticInfoView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.FocusModeLazyWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DualLight245MSXWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.FFCWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.IsothermButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2DisplayModeWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxLevelWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2SettingButton;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import dji.ui.internal.Events.EnableAFCEvent;
import dji.ui.utils.UILibSharedPreferences;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

public class RightActionBar extends RelativeLayout implements OnCheckedChangeListener, KeyView {
    private static final String TAG;
    private CompositeDisposable cCd;
    private KeyPresenter drg;
    private CameraMode dwF;
    private DJIKey dwy;
    private boolean eBR;
    private boolean eBS;
    private Presenter eWD;
    private DJIKey eXU;
    private DJIKey eZe;
    private boolean faA;
    private DJIKey faG;
    private DJIKey faI;
    private ExposureMode faY;
    private FocusMode fbx;
    private FlatCameraMode fcQ;
    private boolean feH;
    private OnCheckedChangeListener feK;
    private Disposable feM;
    private CameraIndex feS;
    private boolean ffL;
    private boolean ffM;
    private boolean ffN;
    private int ffO;
    private int ffP;
    private DJIKey ffQ;
    private CompositeSubscription ffR;
    private boolean ffS;
    AeLockWidget mAeLockWidget;
    AverageMeteringWidget mAverageMeteringWidget;
    DisplayModeWidget mDisplayModeWidget;
    DualLight245MSXWidget mDualLight245MSXWidget;
    FFCWidget mFFCWidget;
    FocusDistanceButton mFocusDistanceButton;
    FocusModeLazyWidget mFocusRingBtn;
    private Handler mHandler;
    HyperanalyticInfoView mHyperanalyticInfoView;
    IsothermButton mIsothermButton;
    CheckableImageButton mOpticalZoomBtn;
    View mSpace;
    ThermalMeteringButton mThermalMeteringBtn;
    DigitalZoomWidget mThermalScaleFl;
    XT2DisplayModeWidget mXT2DisplayModeWidget;
    XT2MsxLevelWidget mXT2MsxLevelWidget;
    XT2SettingButton mXT2SettingButton;
    CheckableImageButton mZoomExposeBtn;

    public RightActionBar(Context context0) {
    }

    public RightActionBar(Context context0, AttributeSet attributeSet0) {
    }

    public RightActionBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    private void QQOOOOOOOO(Integer integer0) throws Exception {
    }

    private void QQOOOOOOOOO(Integer integer0) throws Exception {
    }

    private void Www(int v, boolean z) {
        if(CommonUtil.isGD610Camera(this.eWD.getCameraIndex().value())) {
            if(z) {
                switch(v) {
                    case 0: {
                        UILibSharedPreferences.Wwwwwwwwwwwwwwwww(this.getContext(), true);
                        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode.AFC).subscribe(-..Lambda.RightActionBar.LwUAS86p7ZL3ZSXKa4xQppMjZ8M.INSTANCE));
                        DJILog.d("RightActionBar", "onFocusModeChange setAFC index:" + this.feS.value(), new Object[0]);
                        return;
                    }
                    case 1: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                UILibSharedPreferences.Wwwwwwwwwwwwwwwww(this.getContext(), false);
                this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode.AUTO).subscribe();
                DJILog.d("RightActionBar", "onFocusModeChange setAFS index:" + this.feS.value(), new Object[0]);
                return;
            }
            this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode.MANUAL).subscribe();
            DJILog.d("RightActionBar", "onFocusModeChange setMANUAL index:" + this.feS.value(), new Object[0]);
            return;
        }
        this.eWD.hK(z).subscribe();
    }

    private void Wwwwwwww(View view0, boolean z) {
    }

    private void Wwwwwwwwww(boolean z, boolean z1) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.1 implements Consumer {
            final RightActionBar ffT;

            com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.1(RightActionBar rightActionBar0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.2 implements Consumer {
            final RightActionBar ffT;

            com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.2() {
                RightActionBar.this = rightActionBar0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0) {
        DJILog.d("RightActionBar", "updateFocusMode:" + settingsDefinitions$FocusMode0.name(), new Object[0]);
        switch(com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.3.ffU[settingsDefinitions$FocusMode0.ordinal()]) {
            case 1: {
                this.mFocusRingBtn.bir();
                this.bhi();
                return;
            }
            case 2: {
                this.mFocusRingBtn.bis();
                this.bhi();
                return;
            }
            case 3: {
                this.mFocusRingBtn.setChecked(true);
                this.bhi();
                return;
            }
            default: {
                this.bhi();
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        if(this.eWD.getCameraIndex() != null && events$CameraSettingExposurePanelControlEvent0.getIndex() == this.eWD.getCameraIndex().value()) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
            this.if((this.eBR) || (this.eBS));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {
    }

    static OnCheckedChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RightActionBar rightActionBar0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EnableAFCEvent events$EnableAFCEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Boolean boolean0) throws Exception {
    }

    private void aGF() {
    }

    private static void bK(Boolean boolean0) throws Exception {
        DJILog.d("RightActionBar", "set FocusMode.AFC:" + boolean0, new Object[0]);
    }

    private void bL(Boolean boolean0) throws Exception {
        this.mZoomExposeBtn.setVisibility(0);
        this.mZoomExposeBtn.setOnCheckedChangeListener(this);
        this.mZoomExposeBtn.setChecked(boolean0.booleanValue());
        this.ffP = this.mZoomExposeBtn.getVisibility();
        this.bhk();
    }

    private boolean bfC() {
    }

    public void bfN() {
    }

    public void bgS() {
    }

    private void bhg() {
        if(this.eWD.bdb()) {
            Disposable disposable0 = this.eWD.bel().subscribe(new -..Lambda.RightActionBar.0okhjwHvWrS5JOwJDVUhNmA9i-E(this));
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    private void bhh() {
        this.mXT2MsxLevelWidget.setVisibility((!this.ffS || this.ffO != DisplayMode.MSX.value() ? 4 : 0));
    }

    private void bhi() {
    }

    public boolean bhj() {
        return this.mFocusRingBtn.bit() ^ 1;
    }

    private void bhk() {
    }

    private void bhl() {
        this.init();
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    public void hide() {
    }

    public void if(boolean z) {
    }

    private void ig(boolean z) {
    }

    private void ih(boolean z) {
    }

    private void init() {
    }

    public static void lambda$0okhjwHvWrS5JOwJDVUhNmA9i-E(RightActionBar rightActionBar0, Integer integer0) {
    }

    public static void lambda$53EsX7VVKhUVLxCqldaFYpkGFo0(RightActionBar rightActionBar0, boolean z, boolean z1, Boolean boolean0) {
    }

    public static void lambda$LHh-O8z5m77nj3vKLVvgUYtpnAo(RightActionBar rightActionBar0, EnableAFCEvent events$EnableAFCEvent0) {
    }

    public static void lambda$Ss2z0-w80bbF7XM8sJxuwEVFCN8(RightActionBar rightActionBar0, Boolean boolean0) {
        rightActionBar0.bL(boolean0);
    }

    public static void lambda$SxfHMhXOR3lP0PNdtNe2BOrQ0Xc(RightActionBar rightActionBar0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$dVuYU4phgv3no8yA6XyNFSLE3A4(RightActionBar rightActionBar0, int v, boolean z) {
    }

    public static void lambda$f4_XIj3TNGIxuoEKqJ_K9wvIfig(RightActionBar rightActionBar0, Integer integer0) {
    }

    public static void lambda$sHSnsrsZ_lVFV0GnsgE48pDvvnM(RightActionBar rightActionBar0, int v, boolean z) {
        rightActionBar0.Kkkkkkkkkkkkkkkkkkkkkkkkkk(v, z);
    }

    public static void lambda$yWoSOf3TRASmRZ2UI33H8sS3nrg(RightActionBar rightActionBar0, int v, boolean z) {
        rightActionBar0.Kkkkkkkkkkkkkkkkkkkkkkkkk(v, z);
    }

    public static void lambda$yykeX1Ryn-CENiNXIT-T_I965-U(RightActionBar rightActionBar0) {
    }

    public static void lambda$zWoBrehYYDbkSZcrSATP-tTjpuo(RightActionBar rightActionBar0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventChangePointFocus(CameraIndex cameraIndex0) {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        if(droneEvent0 != null && droneEvent0.anQ() == ComponentKey.Camera && !this.feH) {
            if(this.feM != null && !this.feM.isDisposed()) {
                this.feM.dispose();
                this.cCd.Wwwwwwwwwwwwwwwwwwwwwww(this.feM);
            }
            this.feM = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.RightActionBar.yykeX1Ryn-CENiNXIT-T_I965-U(this), 1L, TimeUnit.SECONDS);
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.feM);
        }
    }

    public void onEventDualGimbalSync(Boolean boolean0) {
    }

    public void onEventEnableTempMetering(Boolean boolean0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener checkableImageButton$OnCheckedChangeListener0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(!dJIKey0.equals(this.dwy)) {
            if(dJIKey0.equals(this.faG)) {
                this.bhi();
                return;
            }
            if(dJIKey0.equals(this.faI)) {
                this.bhi();
                return;
            }
            if(dJIKey0.equals(this.eZe)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fbx);
                return;
            }
            if(dJIKey0.equals(this.eXU)) {
                if((this.eWD.bdO()) && !this.faA) {
                    this.mFocusRingBtn.setVisibility(0);
                    return;
                }
                this.mFocusRingBtn.setVisibility(8);
                return;
            }
            if(dJIKey0.equals(this.ffQ)) {
                if(this.fcQ == FlatCameraMode.INTERNAL_AI_SPOT_CHECKING) {
                    this.mFocusRingBtn.setTopMode(true);
                    this.mFocusRingBtn.setAlpha(0.5f);
                    return;
                }
                this.mFocusRingBtn.setTopMode(false);
                this.mFocusRingBtn.setAlpha(1.0f);
            }
        }
        else if(!this.eWD.isThermalCamera()) {
            this.bhk();
            return;
        }
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.RightActionBar.3 {
        static final int[] ffU;

        static {
        }
    }

}

