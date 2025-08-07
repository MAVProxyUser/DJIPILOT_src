package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import dji.common.camera.CameraUtils;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.ExposureSettings;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.keysdk.DJIKey;

public class CameraParametersDisplay extends ConstraintLayout implements KeyView {
    private static final String TAG;
    private DisplayMode cKM;
    private final KeyPresenter drg;
    private DJIKey dvq;
    private CameraType dwG;
    private final TrackingLiveStreamModel dyf;
    private DJIKey faI;
    private DJIKey faN;
    private ExposureMode faY;
    private static final String fcI;
    private static final String fcJ;
    private DJIKey fcK;
    private DJIKey fcL;
    private DJIKey fcM;
    private DJIKey fcN;
    private DJIKey fcO;
    private boolean fcP;
    private FlatCameraMode fcQ;
    private CameraVideoStreamSource fcR;
    private ISO fcS;
    private ShutterSpeed fcT;
    private ExposureCompensation fcU;
    private ExposureCompensation fcV;
    private boolean fcW;
    private boolean fcX;
    private int fcY;
    private int fcZ;
    private DJIKey fcz;
    TextView mEvValue;
    TextView mIsoValue;
    TextView mShutterValue;

    public CameraParametersDisplay(Context context0) {
    }

    public CameraParametersDisplay(Context context0, AttributeSet attributeSet0) {
    }

    public CameraParametersDisplay(Context context0, AttributeSet attributeSet0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraParametersDisplay cameraParametersDisplay0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraParametersDisplay cameraParametersDisplay0) {
        cameraParametersDisplay0.bgB();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraParametersDisplay cameraParametersDisplay0, int v) {
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraParametersDisplay cameraParametersDisplay0) {
        return cameraParametersDisplay0.drg;
    }

    private void atd() {
    }

    private void bgB() {
    }

    private boolean bgC() {
    }

    private boolean bgD() {
    }

    private boolean bgE() {
        return this.cKM == DisplayMode.VISUAL_ONLY || this.fcR == CameraVideoStreamSource.WIDE || this.fcR == CameraVideoStreamSource.ZOOM;
    }

    private String getEvText() {
    }

    private String getIsoText() {
        if(this.fcS == null) {
            this.fcS = ISO.UNKNOWN;
        }
        return this.fcW ? "500" : String.valueOf(CameraUtils.convertISOToInt(this.fcS));
    }

    private String getShutterText() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.CameraParametersDisplay.1 implements CameraListener {
            final CameraParametersDisplay fda;

            com.dji.industry.pilot.manualflight.livevideo.widgets.CameraParametersDisplay.1(CameraParametersDisplay cameraParametersDisplay0) {
            }

            @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
            }

            @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
            public void tooSimple(CameraIndex cameraIndex0) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setForceInvisible(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        boolean z = false;
        if(dJIKey0.equals(this.faI)) {
            this.faY = (ExposureMode)object0;
            if(this.faY == ExposureMode.MANUAL || this.fcU == ExposureCompensation.FIXED) {
                z = true;
            }
            this.fcX = z;
            return;
        }
        if(dJIKey0.equals(this.fcK)) {
            if(((ISO)object0) == ISO.FIXED) {
                z = true;
            }
            this.fcW = z;
            return;
        }
        if(dJIKey0.equals(this.fcN)) {
            this.fcS = CameraUtils.convertIntToISO(((ExposureSettings)object0).getISO());
            this.fcT = ((ExposureSettings)object0).getShutterSpeed();
            this.fcV = ((ExposureSettings)object0).getExposureCompensation();
            return;
        }
        if(dJIKey0.equals(this.fcL)) {
            this.fcT = (ShutterSpeed)object0;
            return;
        }
        if(dJIKey0.equals(this.fcM)) {
            this.fcU = (ExposureCompensation)object0;
            if(this.faY == ExposureMode.MANUAL || this.fcU == ExposureCompensation.FIXED) {
                z = true;
            }
            this.fcX = z;
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
            return;
        }
        if(dJIKey0.equals(this.faN)) {
            this.fcQ = (FlatCameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.fcO)) {
            this.fcR = (CameraVideoStreamSource)object0;
            return;
        }
        if(dJIKey0.equals(this.dvq)) {
            this.dwG = (CameraType)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

