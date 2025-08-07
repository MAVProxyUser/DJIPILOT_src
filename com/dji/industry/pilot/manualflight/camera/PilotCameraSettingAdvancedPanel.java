package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.keysdk.DJIKey;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.panel.CameraSettingAdvancedPanel;

public class PilotCameraSettingAdvancedPanel extends CameraSettingAdvancedPanel {
    protected CameraIndex duJ;
    private int eYH;
    private int eYI;
    private BaseWidgetAppearances eYJ;

    public PilotCameraSettingAdvancedPanel(Context context0) {
    }

    public PilotCameraSettingAdvancedPanel(Context context0, AttributeSet attributeSet0) {
    }

    public PilotCameraSettingAdvancedPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.panel.CameraSettingAdvancedPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseWidgetAppearances baseWidgetAppearances0, BaseWidgetAppearances baseWidgetAppearances1) {
    }

    private boolean bdb() {
    }

    public int getCameraIndex() {
        return (this.duJ == null ? CameraIndex.CAMERA_1 : this.duJ).value();
    }

    protected int getKeyIndex() {
    }

    @Override  // dji.ui.panel.CameraSettingAdvancedPanel
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        this.setKeyIndex(this.getKeyIndex());
        super.initView(context0, attributeSet0, v);
        this.eYJ = this.getWidgetAppearances();
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }
}

