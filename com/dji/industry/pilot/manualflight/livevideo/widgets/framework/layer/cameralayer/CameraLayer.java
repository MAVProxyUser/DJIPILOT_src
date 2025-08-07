package com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.BaseLayer;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.log.DJILog;

public class CameraLayer extends BaseLayer {
    private static final String TAG;
    private ViewState dDf;
    private boolean fkX;
    private boolean fkY;

    public CameraLayer(Context context0) {
    }

    public CameraLayer(Context context0, AttributeSet attributeSet0) {
    }

    public CameraLayer(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private void bix() {
    }

    public void is(boolean z) {
    }

    public void it(boolean z) {
        DJILog.d("CameraLayer", "onControlGimbalChanged: " + z, new Object[0]);
        this.fkY = z;
        this.bix();
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }
}

