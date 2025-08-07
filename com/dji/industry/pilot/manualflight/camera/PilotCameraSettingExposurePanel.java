package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.ui.panel.CameraSettingExposurePanel;

public class PilotCameraSettingExposurePanel extends CameraSettingExposurePanel {
    protected CameraIndex duJ;

    public PilotCameraSettingExposurePanel(Context context0) {
    }

    public PilotCameraSettingExposurePanel(Context context0, AttributeSet attributeSet0) {
    }

    public PilotCameraSettingExposurePanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected int getKeyIndex() {
    }

    @Override  // dji.ui.panel.CameraSettingExposurePanel
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
        this.duJ = cameraIndex0;
        this.setKeyIndex(this.getKeyIndex());
    }
}

