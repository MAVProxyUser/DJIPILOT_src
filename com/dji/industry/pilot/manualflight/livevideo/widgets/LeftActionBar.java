package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.DroneEvent.ComponentKey;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Pair;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.view.StabilizationNoticeDialog;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.gimbal.BothControlGimbals;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.GimbalKey;
import dji.keysdk.MobileNetworkKey;
import dji.thirdparty.afinal.core.Arrays;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

public class LeftActionBar extends LinearLayout implements View.OnClickListener, OnCheckedChangeListener, KeyView {
    public interface OnTrackingModeSelectedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackingMode extends Enum {
        public static final enum TrackingMode Hotspot;
        public static final enum TrackingMode None;
        public static final enum TrackingMode Spotlight;
        private static final TrackingMode[] feU;

        static {
            TrackingMode.None = new TrackingMode("None", 0);
            TrackingMode.Spotlight = new TrackingMode("Spotlight", 1);
            TrackingMode.Hotspot = new TrackingMode("Hotspot", 2);
            TrackingMode.feU = new TrackingMode[]{TrackingMode.None, TrackingMode.Spotlight, TrackingMode.Hotspot};
        }

        private TrackingMode(String s, int v) {
        }

        public static TrackingMode valueOf(String s) {
        }

        public static TrackingMode[] values() {
        }
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    private final String[] dWA;
    private Disposable dWB;
    private MobileNetworkLinkType dXQ;
    private DJIKey dXR;
    private DJIKey dXS;
    private boolean dXT;
    private KeyPresenter drg;
    private Presenter eWD;
    private DJIKey eXU;
    private boolean faA;
    private static final int feG;
    private boolean feH;
    private boolean feI;
    private int feJ;
    private OnCheckedChangeListener feK;
    private boolean feL;
    private Disposable feM;
    private Disposable feN;
    private DJIKey feO;
    private DJIKey feP;
    private int feQ;
    private StabilizationNoticeDialog feR;
    private CameraIndex feS;
    private CompositeDisposable mCompositeDisposable;
    View mCtrlGimbalMark1;
    View mCtrlGimbalMark2;
    View mCtrlGimbalMark3;
    View mCtrlGimbalsMarksLL;
    CheckableImageButton mDualGimbalBtn;
    GimbalStabilizationButton mGimbalStabilizationButton;
    HotSpotButton mHotSpotBtn;
    View mMultiGimbalsRl;
    TrackModeButton mTrackingBtn;

    static {
        LeftActionBar.TAG = LeftActionBar.class.getSimpleName();
    }

    public LeftActionBar(Context context0) {
    }

    public LeftActionBar(Context context0, AttributeSet attributeSet0) {
    }

    public LeftActionBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftActionBar leftActionBar0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftActionBar leftActionBar0) {
        return leftActionBar0.feJ;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftActionBar leftActionBar0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1, int v1, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftActionBar leftActionBar0, int v, boolean z, boolean z1) {
    }

    private void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.feO = GimbalKey.create("Mode", this.eWD.getCameraIndex().gimbalIndex());
        this.eXU = CameraKey.create("SuperResolutionState", this.eWD.getCameraIndex().gimbalIndex());
        this.dXR = MobileNetworkKey.createLinkKey("SwitchLinkType", 0);
        this.dXS = MobileNetworkKey.createLinkKey("SwitchLinkType", 1);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.feO);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eXU);
        this.feP = MobileNetworkKey.createLinkKey("LteLinkState");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.feO);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.feP);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dXR);
        this.drg.onStart();
    }

    private void atd() {
    }

    private void awS() {
    }

    public void bgS() {
    }

    private void bgZ() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.2 implements Consumer {
            final LeftActionBar feT;

            com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.2(LeftActionBar leftActionBar0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BothControlGimbals bothControlGimbals0) throws Exception {
                this.feT.mDualGimbalBtn.setOnCheckedChangeListener(null);
                this.feT.mDualGimbalBtn.setChecked(bothControlGimbals0.isBothControl());
                this.feT.mDualGimbalBtn.setOnCheckedChangeListener(this.feT);
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_dual_gimbal_sync", Boolean.valueOf(bothControlGimbals0.isBothControl()));
                LeftActionBar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.feT).ok(2);
                this.feT.mCtrlGimbalsMarksLL.setVisibility((bothControlGimbals0.isBothControl() ? 0 : 8));
                if(bothControlGimbals0.isBothControl()) {
                    int[] arr_v = bothControlGimbals0.getCtrlGimbals();
                    for(int v = 0; v < 3; ++v) {
                        int v1 = new int[]{0, 1, 2}[v];
                        View view0 = this.qS(v1);
                        if(view0 != null) {
                            view0.setVisibility((arr_v == null || Arrays.binarySearch(arr_v, v1) < 0 ? 8 : 0));
                        }
                    }
                }
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BothControlGimbals)object0));
            }

            View qS(int v) {
                switch(v) {
                    case 0: {
                        return this.feT.mCtrlGimbalMark1;
                    }
                    case 1: {
                        return this.feT.mCtrlGimbalMark2;
                    }
                    case 2: {
                        return this.feT.mCtrlGimbalMark3;
                    }
                    default: {
                        return null;
                    }
                }
            }
        }

    }

    private void bha() {
    }

    public void hide() {
    }

    private void ie(boolean z) {
        if(z) {
            SharedPreferencesUtil.putBoolean("tag_gimbal_stabilization_not_notice", true, false);
        }
        this.onStabilizationStateChanged(GimbalStabilizationState.Normal);
    }

    private void init() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.1 implements Consumer {
            final LeftActionBar feT;

            com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.1() {
                LeftActionBar.this = leftActionBar0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            private void ad(Boolean boolean0) {
            }

            public static void lambda$K95S2fQaRi2waQYbBToiifIKCeI(com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.1 leftActionBar$10, Boolean boolean0) {
            }
        }

    }

    public static void lambda$2ihG-RWPgzXPCdJs_rSgi63unt0(LeftActionBar leftActionBar0, int v, boolean z, boolean z1, int v1, Boolean boolean0) {
    }

    public static void lambda$K8DafV0RJUlwiVf6rshUn024Sgg(LeftActionBar leftActionBar0, boolean z, Boolean boolean0) {
    }

    public static void lambda$b-FfUI5O4gUav1Tm_9w64Ms0328(LeftActionBar leftActionBar0, int v, Boolean boolean0) {
    }

    public static void lambda$lN3_aQlMMDTMfIdQ-Wy_VZ6-fsg(LeftActionBar leftActionBar0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
        CheckableImageButton checkableImageButton1 = this.mDualGimbalBtn;
        if(checkableImageButton0 == checkableImageButton1) {
            checkableImageButton1.setOnCheckedChangeListener(null);
            this.mDualGimbalBtn.setChecked(((boolean)(((int)z) ^ 1)));
            this.mDualGimbalBtn.setOnCheckedChangeListener(this);
            if(CommonUtil.isPM430Platform()) {
                this.bha();
                return;
            }
            this.eWD.hN(((boolean)(((int)z))));
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(0x7F0A06D7 == view0.getId()) {  // id:liveVideo_left_bar_gimbal_stabilization
            if(this.mGimbalStabilizationButton.getCurState() == GimbalStabilizationState.Close) {
                if(SharedPreferencesUtil.getBoolean("tag_gimbal_stabilization_not_notice", false, false)) {
                    this.onStabilizationStateChanged(GimbalStabilizationState.Normal);
                    return;
                }
                if(this.feR == null) {
                    this.feR = new StabilizationNoticeDialog(this.getContext());
                    this.feR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LeftActionBar.TZQb95c6H0pU3aXoiJ1HbIn2g48(this));
                }
                if(this.feR != null && !this.feR.isShowing()) {
                    this.feR.show();
                    return;
                }
            }
            else {
                this.onStabilizationStateChanged(GimbalStabilizationState.Close);
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        if(droneEvent0 != null && droneEvent0.anQ() == ComponentKey.Camera && !this.feH) {
            if(this.feM != null && !this.feM.isDisposed()) {
                this.feM.dispose();
                this.cCd.Wwwwwwwwwwwwwwwwwwwwwww(this.feM);
            }
            this.feM = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LeftActionBar.lN3_aQlMMDTMfIdQ-Wy_VZ6-fsg(this), 1L, TimeUnit.SECONDS);
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.feM);
        }
    }

    public void onEventDualGimbalSync(Boolean boolean0) {
    }

    public void onEventGimbalModeSync(Pair pair0) {
    }

    public void onEventRCButton(Event professionalRC$Event0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void onSpotlightChanged(Pair pair0) {
    }

    private void onStabilizationStateChanged(GimbalStabilizationState gimbalStabilizationButton$GimbalStabilizationState0) {
    }

    private void qR(int v) {
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener checkableImageButton$OnCheckedChangeListener0) {
        this.feK = checkableImageButton$OnCheckedChangeListener0;
    }

    public void setOnTrackingModeSelectedListener(OnTrackingModeSelectedListener leftActionBar$OnTrackingModeSelectedListener0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
        this.eWD = liveVideoContract$Presenter0;
        this.feS = this.eWD.getCameraIndex();
        this.mTrackingBtn.setPresenter(this.eWD);
        this.mHotSpotBtn.setPresenter(this.eWD);
    }

    private void setStabilizationBtnState(boolean z) {
    }

    public void setTrackingMode(TrackingMode leftActionBar$TrackingMode0) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.3 {
        static final int[] ctD;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.3.ctD = new int[ButtonAction.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.3.ctD[ButtonAction.NetworkMode.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

