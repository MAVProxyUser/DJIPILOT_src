package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.uikit.widget.PopupTextButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.model.CustomRcProFunction;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class DisplayModeWidget extends PopupTextButton implements KeyView {
    @interface DisplayMode {
    }

    private static final String TAG;
    private dji.common.camera.SettingsDefinitions.DisplayMode cKM;
    private final KeyPresenter drg;
    private DJIKey dvq;
    private Presenter eWD;
    private DJIKey fcz;
    private DJIKey fdj;
    private boolean feC;
    private int ffO;
    private static final int fsH;
    private static final int fsI;
    private static final int fsJ;
    private static final int fsK;
    private static final int fsL;
    private static final int fsM;
    private DJIKey fsN;
    private DJIKey fsO;
    private DJIKey fsP;
    private DJIKey fsQ;
    private boolean fsR;
    private boolean fsS;
    private boolean fsT;
    private View fsU;
    private View fsV;
    private View fsW;
    private View fsX;
    private View fsY;
    private PIPPosition fsZ;
    private final CompositeDisposable mCompositeDisposable;

    public DisplayModeWidget(Context context0) {
    }

    public DisplayModeWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public DisplayModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.BasePopupButton
    public void SP() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.BasePopupButton
    public void SQ() {
    }

    private void Wwwwwww(int v, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            DJILog.d("DisplayModeWidget", "changeDisplayMode to " + v + " failed.", new Object[0]);
            return;
        }
        this.ffO = v;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.DisplayMode settingsDefinitions$DisplayMode0, PIPPosition settingsDefinitions$PIPPosition0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.DisplayMode settingsDefinitions$DisplayMode0, int v, Boolean boolean0) throws Exception {
    }

    private boolean atf() {
    }

    private void bgB() {
        Presenter liveVideoContract$Presenter0 = this.eWD;
        if(liveVideoContract$Presenter0 == null) {
            DJILog.d("DisplayModeWidget", "listen to key error, mPresenter is null.", new Object[0]);
        }
        else {
            int v = liveVideoContract$Presenter0.getCameraIndex().value();
            this.dvq = CameraKey.create("CameraType", v);
            this.fsN = CameraKey.create("IsShootingPhoto", v);
            this.fsO = CameraKey.create("IsShootingIntervalPhoto", v);
            this.fsP = CameraKey.create("IsRecording", v);
            this.fsQ = CameraKey.create("IsShootingPanoramaPhoto", v);
            this.fdj = CameraKey.createLensKey("PipModeForXT2", v, CommonUtil.getIrLensIndex(v));
            this.fcz = CameraKey.createLensKey("DisplayModeForXT2", v, CommonUtil.getIrLensIndex(v));
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvq);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fsN);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fsO);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fsP);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fsQ);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdj);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        }
        this.bjC();
        this.drg.onStart();
    }

    public void bjA() {
    }

    public void bjB() {
        this.drg.onStop();
        this.setVisibility(8);
    }

    private void bjC() {
    }

    private boolean bjD() {
    }

    private int getNextDisplayMode() {
    }

    public static ObservableSource lambda$4Q8aWzIgny4AFueI6PREQJg5OvM(DisplayModeWidget displayModeWidget0, dji.common.camera.SettingsDefinitions.DisplayMode settingsDefinitions$DisplayMode0, int v, Boolean boolean0) {
    }

    public static void lambda$_58CX6N7NEO3zZ0S9CNCBQyagU8(DisplayModeWidget displayModeWidget0, int v, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bgB();
        RxBus.aWN().register(this);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.BasePopupButton
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    private void rh(int v) {
        if(this.eWD == null) {
            DJILog.d("DisplayModeWidget", "ChangeDisplayMode failed, did you forget to set presenter first?", new Object[0]);
            return;
        }
        dji.common.camera.SettingsDefinitions.DisplayMode settingsDefinitions$DisplayMode0 = this.rj(v);
        Disposable disposable0 = this.eWD.qL(settingsDefinitions$DisplayMode0.value()).flatMap(new -..Lambda.DisplayModeWidget.4Q8aWzIgny4AFueI6PREQJg5OvM(this, settingsDefinitions$DisplayMode0, v)).subscribe(new -..Lambda.DisplayModeWidget._58CX6N7NEO3zZ0S9CNCBQyagU8(this, v));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private int ri(int v) {
    }

    private dji.common.camera.SettingsDefinitions.DisplayMode rj(int v) {
    }

    private PIPPosition rk(int v) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1 {
        static final int[] fdp;
        static final int[] fta;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fta = new int[dji.common.camera.SettingsDefinitions.DisplayMode.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fta[dji.common.camera.SettingsDefinitions.DisplayMode.MSX.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fta[dji.common.camera.SettingsDefinitions.DisplayMode.PIP.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fta[dji.common.camera.SettingsDefinitions.DisplayMode.THERMAL_ONLY.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fdp = new int[CustomRcProFunction.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget.1.fdp[CustomRcProFunction.XT2_DISPLAY_MODE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

