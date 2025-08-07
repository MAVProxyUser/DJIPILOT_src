package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.flightrecord.GimbalPitchBar;
import dji.thirdparty.rx.Observable;
import dji.ui.widget.controls.CameraCaptureWidget.PanoramaCaptureListener;
import dji.ui.widget.controls.CameraControlsWidget;

public class PilotCameraControlsWidget extends FrameLayout {
    protected CameraIndex duJ;
    protected CameraControlsWidget eYG;
    protected GimbalPitchBar mGimbalPitchWidget;

    public PilotCameraControlsWidget(Context context0) {
    }

    public PilotCameraControlsWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PilotCameraControlsWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    public void bcY() {
    }

    public void bcZ() {
        this.eYG.bcZ();
    }

    public void bda() {
    }

    public int getCameraIndex() {
    }

    public int getKeyIndex() {
        return this.getCameraIndex();
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public void setCameraCaptureInjectObservable(Observable observable0) {
    }

    @Override  // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void setPanoramaCaptureListener(PanoramaCaptureListener cameraCaptureWidget$PanoramaCaptureListener0) {
    }
}

