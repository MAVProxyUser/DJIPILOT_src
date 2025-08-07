package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class AeLockWidget extends DividerRelativeLayout implements KeyView {
    private static final String TAG;
    private DisplayMode cKM;
    private KeyPresenter drg;
    private CameraIndex duJ;
    private DJIKey dvq;
    private CameraType dwG;
    private Presenter eWD;
    private DJIKey eXU;
    private boolean faA;
    private DJIKey faG;
    private DJIKey faI;
    private boolean faV;
    private ExposureMode faY;
    private DJIKey fcz;
    CheckableImageButton mAeLockImgBtn;
    private CompositeDisposable mCompositeDisposable;
    private Unbinder mUnbinder;
    private View mView;

    public AeLockWidget(Context context0) {
        this(context0, null);
    }

    public AeLockWidget(Context context0, AttributeSet attributeSet0) {
    }

    public AeLockWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AeLockWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Uuuu(Throwable throwable0) throws Exception {
    }

    private void aEz() {
    }

    private void bE(Boolean boolean0) throws Exception {
    }

    private void init() {
    }

    public static void lambda$59PtTjOty-s8bg8E6aKiefIcx1w(AeLockWidget aeLockWidget0, Boolean boolean0) {
    }

    public static void lambda$CavcHiSu8adbk-K5ocZB_X_vgrc(AeLockWidget aeLockWidget0, Throwable throwable0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mCompositeDisposable = new CompositeDisposable();
        RxBus.aWN().register(this);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventNavigationLedRCButton(Event professionalRC$Event0) {
    }

    public void onItemClick(View view0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.faG)) {
            this.faV = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dvq)) {
            this.dwG = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.faI)) {
            this.faY = (ExposureMode)object0;
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
            return;
        }
        if(dJIKey0.equals(this.eXU)) {
            this.faA = ((SuperResolutionState)object0).getStatus() == SuperResolutionStatus.IN_PROGRESS;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.AeLockWidget.1 {
        static final int[] ctD;

        static {
        }
    }

}

