package dji.ui.internal.exposure;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.R.id;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ExposureModeSettingAppearances;

public class DULCameraExposureModeSettingWidget extends DULFrameLayoutWidget implements View.OnClickListener {
    static final String TAG;
    private ExposureMode[] exposureModeRange;
    private ExposureMode jFp;
    private FrameLayout mJV;
    private FrameLayout mJW;
    private FrameLayout mJX;
    private FrameLayout mJY;
    private DJIKey mJZ;
    private DJIKey mJx;
    private ExposureModeSettingAppearances mKa;
    private DJIKey myH;
    private ShootPhotoMode shootPhotoMode;

    public DULCameraExposureModeSettingWidget(Context context0) {
    }

    public DULCameraExposureModeSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraExposureModeSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode[] arr_settingsDefinitions$ExposureMode) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraExposureModeSettingWidget dULCameraExposureModeSettingWidget0) {
        dULCameraExposureModeSettingWidget0.ebd();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode[] arr_settingsDefinitions$ExposureMode) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode[] arr_settingsDefinitions$ExposureMode, ExposureMode settingsDefinitions$ExposureMode0) {
        for(int v = 0; v < arr_settingsDefinitions$ExposureMode.length; ++v) {
            if(arr_settingsDefinitions$ExposureMode[v].equals(settingsDefinitions$ExposureMode0)) {
                return true;
            }
        }
        return false;
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mJx = CameraKey.createLensKey("ExposureMode", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mJx);
        this.mJZ = CameraKey.createLensKey("ExposureModeRange", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mJZ);
        this.myH = CameraKey.create("ShootPhotoMode");
        this.Wwwwwwwwwwwwwwwwwww(this.myH);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
        return false;
    }

    private void ebd() {
        if(KeyManager.getInstance() == null) {
            return;
        }
        Object object0 = KeyManager.getInstance().getValue(this.mJx);
        if(object0 != null) {
            this.jFp = (ExposureMode)object0;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jFp);
            DJILog.logWriteD("DULCameraExposureModeSettingWidget", "restoreToCurrentExposureMode mode: " + this.jFp);
        }
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(this.shootPhotoMode != null && (this.shootPhotoMode == ShootPhotoMode.EHDR || this.shootPhotoMode == ShootPhotoMode.HYPER_LIGHT) && view0.getId() == id.layout_camera_mode_m) {
            return;
        }
        ExposureMode settingsDefinitions$ExposureMode0 = this.jFp;
        int v = view0.getId();
        if(v == id.layout_camera_mode_p) {
            this.jFp = ExposureMode.PROGRAM;
        }
        else if(v == id.layout_camera_mode_a) {
            this.jFp = ExposureMode.APERTURE_PRIORITY;
        }
        else if(v == id.layout_camera_mode_s) {
            this.jFp = ExposureMode.SHUTTER_PRIORITY;
        }
        else if(v == id.layout_camera_mode_m) {
            this.jFp = ExposureMode.MANUAL;
        }
        if(this.jFp.equals(settingsDefinitions$ExposureMode0)) {
            return;
        }
        DJILog.logWriteD("DULCameraExposureModeSettingWidget", "onClick mode: " + this.jFp);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jFp);
        if(KeyManager.getInstance() == null) {
            return;
        }
        KeyManager.getInstance().setValue(this.mJx, this.jFp, new SetCallback() {
            final DULCameraExposureModeSettingWidget mKb;

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        });
    }
}

