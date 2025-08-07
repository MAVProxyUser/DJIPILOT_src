package dji.ui.widget.config;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.base.CameraInfoBaseWidget;

public class CameraConfigEVWidget extends CameraInfoBaseWidget {
    private ExposureMode jFp;
    private CameraKey mGs;
    private CameraKey mYv;
    private ExposureCompensation mYw;
    private CameraKey mYx;
    private ExposureCompensation mYy;

    public CameraConfigEVWidget(Context context0) {
    }

    public CameraConfigEVWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraConfigEVWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mYv = CameraKey.create("ExposureSettings");
        this.mGs = CameraKey.create("ExposureMode");
        this.mYx = CameraKey.createLensKey("ExposureCompensation", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mYv);
        this.Wwwwwwwwwwwwwwwwwww(this.mGs);
        this.Wwwwwwwwwwwwwwwwwww(this.mYx);
    }

    @Override  // dji.ui.base.CameraInfoBaseWidget
    public String getTitle() {
    }
}

