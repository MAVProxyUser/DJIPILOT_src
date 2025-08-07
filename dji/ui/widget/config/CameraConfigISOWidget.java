package dji.ui.widget.config;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.base.CameraInfoBaseWidget;

public class CameraConfigISOWidget extends CameraInfoBaseWidget {
    private static final String fcI;
    private static final String mYA;
    private int mYB;
    private CameraKey mYC;
    private ISO mYD;
    private CameraKey mYv;
    private static final String mYz;

    public CameraConfigISOWidget(Context context0) {
    }

    public CameraConfigISOWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraConfigISOWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(this.mYD == ISO.AUTO) {
            this.msx.setText("AUTO");
            return;
        }
        if(this.mYD == ISO.FIXED) {
            this.gI("LOCKED ISO");
        }
        else {
            this.gI("ISO");
        }
        if(this.mYD == ISO.FIXED && this.mYB == 0) {
            this.msx.setText("500");
            return;
        }
        this.msx.setText(String.valueOf(this.mYB));
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mYv = CameraKey.createLensKey("ExposureSettings", this.keyIndex, this.lensIndex);
        this.mYC = CameraKey.createLensKey("ISO", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mYv);
        this.Wwwwwwwwwwwwwwwwwww(this.mYC);
    }

    private void gI(String s) {
    }

    @Override  // dji.ui.base.CameraInfoBaseWidget
    public String getTitle() {
    }
}

