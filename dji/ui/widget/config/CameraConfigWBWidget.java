package dji.ui.widget.config;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.camera.WhiteBalance;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.base.CameraInfoBaseWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.CameraWBInfoAppearances;

public class CameraConfigWBWidget extends CameraInfoBaseWidget {
    private WhiteBalance mBn;
    private CameraKey mYE;
    private String[] mYF;
    private CameraWBInfoAppearances mYG;

    public CameraConfigWBWidget(Context context0) {
    }

    public CameraConfigWBWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraConfigWBWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.CameraInfoBaseWidget
    public String getTitle() {
    }

    @Override  // dji.ui.base.CameraInfoBaseWidget
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mYG == null) {
            this.mYG = new CameraWBInfoAppearances();
        }
        return this.mYG;
    }

    @Override  // dji.ui.base.CameraInfoBaseWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

