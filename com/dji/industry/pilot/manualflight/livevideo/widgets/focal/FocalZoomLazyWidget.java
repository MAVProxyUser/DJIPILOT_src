package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyViewWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.remotecontroller.HardwareState.RightDial;

public class FocalZoomLazyWidget extends BaseLazyViewWidget implements IFocalZoomWidget, ICameraLayer {
    private static final String TAG;
    private int dCi;
    private IFocalZoomWidget fiW;
    private String fiX;

    public FocalZoomLazyWidget(Context context0) {
        super(context0);
        this.dCi = -1;
        this.fiX = "";
    }

    public FocalZoomLazyWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FocalZoomLazyWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z, int v3) {
        if(this.biB()) {
            this.fiW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, v2, z, v3);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public void aDd() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public BaseLazyWidgetKeyLogic aDg() {
        return this.bii();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bgU() {
        if(this.biB()) {
            this.fiW.bgU();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhQ() {
        if(this.biB()) {
            this.fiW.bhQ();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhR() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhS() {
    }

    protected FocalSelectorKeyLogic bii() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyViewWidget
    public void bij() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void dispose() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public View getView() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void hide() {
        if(this.biB()) {
            this.fiW.hide();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void io(boolean z) {
        if(this.biB()) {
            this.fiW.io(z);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void qT(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer
    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraMode(CameraMode settingsDefinitions$CameraMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setRightWheel(RightDial hardwareState$RightDial0) {
        if(this.biB()) {
            this.fiW.setRightWheel(hardwareState$RightDial0);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setVideoSize(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }
}

