package dji.ui.internal.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.ui.R.raw;
import dji.ui.internal.advance.CameraResource;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;

public class DULThermalCameraVideoSettingListView extends DULCameraSettingListView {
    protected DJIKey mBa;
    private Product mGC;
    protected DJIKey mIC;

    public DULThermalCameraVideoSettingListView(Context context0) {
    }

    public DULThermalCameraVideoSettingListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public DULThermalCameraVideoSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0) {
        int v = 0;
        DJILog.d(("updateThermalVideoFormat " + settingsDefinitions$VideoFileFormat0), new Object[0]);
        int v1 = settingsDefinitions$VideoFileFormat0.value();
        if(v1 < CameraResource.mzA.length) {
            v = CameraResource.mzA[v1];
        }
        this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC), v1, v);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(object0 != null && dJIKey0 != null) {
            if(dJIKey0.equals(this.mBa)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VideoStandard)object0));
                return;
            }
            if(dJIKey0.equals(this.mIC)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VideoFileFormat)object0));
            }
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mBa = CameraKey.createLensKey("VideoStandard", this.keyIndex, this.lensIndex);
        this.mIC = CameraKey.createLensKey("VideoFileFormat", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mBa);
        this.Wwwwwwwwwwwwwwwwwww(this.mIC);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
        this.mGC = this.UN(raw.thermal_video_config);
        this.mBO = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGC);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }
}

