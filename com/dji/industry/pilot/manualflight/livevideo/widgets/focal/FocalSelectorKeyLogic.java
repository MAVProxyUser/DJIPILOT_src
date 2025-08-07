package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState;
import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.product.Model;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;

public class FocalSelectorKeyLogic extends BaseLazyWidgetKeyLogic {
    private static final String TAG;
    private DJIKey dSx;
    private Model dqS;
    private DJIKey dtR;
    private DJIKey dvq;
    private boolean dwK;
    private int dwT;
    private DJIKey dwy;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private SuperResolutionState eXW;
    private int euL;
    private DJIKey faQ;
    private DJIKey faS;
    private DJIKey faT;
    private DJIKey faU;
    private boolean fae;
    private ShootPhotoMode fba;
    private RightDial fbc;
    public boolean fbg;
    private FlatCameraMode fcQ;
    private DJIKey fdF;
    private DJIKey fdG;
    private int fdJ;
    private DJIKey ffQ;
    private int fiA;
    private boolean fiB;
    private static final int fiM;
    private DJIKey fiN;
    private DJIKey fiO;
    private int fiP;
    private long fiQ;
    private int fiR;
    private Emitter fiS;
    private boolean fiz;
    private CompositeDisposable mCompositeDisposable;
    private int mMaxSize;

    public FocalSelectorKeyLogic(FocalZoomLazyWidget focalZoomLazyWidget0) {
    }

    private void C(int v, int v1) {
    }

    private void OO00000(ObservableEmitter observableEmitter0) throws Exception {
        this.fiS = observableEmitter0;
    }

    private boolean QQOOOO(Integer integer0) throws Exception {
    }

    private void QQOOOOO(Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        if(CommonUtil.isGD610Camera(events$CameraSettingExposurePanelControlEvent0.getIndex())) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
            if(this.eXW != null && this.eXW.getStatus() != SuperResolutionStatus.IN_PROGRESS) {
                ((FocalZoomLazyWidget)this.flb).io(((boolean)(this.eBR ^ 1)));
                return;
            }
        }
        else if(events$CameraSettingExposurePanelControlEvent0.getIndex() == this.dwT) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
            ((FocalZoomLazyWidget)this.flb).io(((boolean)(this.eBR ^ 1)));
        }
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    public Observable bY(Object object0) {
    }

    public Observable bZ(Object object0) {
        return this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faT, object0);
    }

    public void bgU() {
    }

    public boolean bie() {
    }

    private void bif() {
    }

    private void big() {
    }

    private void bih() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.FocalSelectorKeyLogic.1 implements Predicate {
            int fiT;
            int fiU;
            final FocalSelectorKeyLogic fiV;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.FocalSelectorKeyLogic.1(FocalSelectorKeyLogic focalSelectorKeyLogic0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SmartTrackInfo)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
    }

    public int getKeyIndex() {
    }

    public void hide() {
    }

    private void ip(boolean z) {
        if(this.fae != z) {
            this.fae = z;
            if(!this.fae && this.flb != null) {
                ((FocalZoomLazyWidget)this.flb).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, 0, 0);
            }
        }
    }

    public boolean isTracking() {
    }

    public static Boolean lambda$3iZAknrxFqeVCXyesCY4XgWpEWo(SmartTrackState smartTrackState0) {
    }

    public static void lambda$A9timKJ2zBPfwHkm15uY02nLZaU(FocalSelectorKeyLogic focalSelectorKeyLogic0, SmartTrackInfo smartTrackInfo0) {
    }

    public static void lambda$AWyiy7zs4ifvHovg2u6MeOkfxNw(FocalSelectorKeyLogic focalSelectorKeyLogic0, boolean z) {
        focalSelectorKeyLogic0.ip(z);
    }

    public static void lambda$DRC6VhZLEpONW56uchhsF7pVNvM(FocalSelectorKeyLogic focalSelectorKeyLogic0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    public static void lambda$HQ2KhYR0RBXc_B36rlbErcO9rUI(FocalSelectorKeyLogic focalSelectorKeyLogic0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$MwpKIKg_Jg-YTbmRVt4ix9lX37g(FocalSelectorKeyLogic focalSelectorKeyLogic0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$X_BJC8WNROuljix4mWwKSFViu7k(FocalSelectorKeyLogic focalSelectorKeyLogic0, Integer integer0) {
        focalSelectorKeyLogic0.QQOOOOO(integer0);
    }

    public static boolean lambda$chizNfVIKU6JafRc6amo8qYELNw(FocalSelectorKeyLogic focalSelectorKeyLogic0, Integer integer0) {
    }

    private void qX(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
    }

    public void setFocusDistanceKey(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

