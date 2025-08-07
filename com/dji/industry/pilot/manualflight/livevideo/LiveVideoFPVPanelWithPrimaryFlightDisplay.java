package com.dji.industry.pilot.manualflight.livevideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AircraftAttitudeView;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.keysdk.DJIKey;

public class LiveVideoFPVPanelWithPrimaryFlightDisplay extends LiveVideoFPVPanel {
    private DJIKey dEs;
    private DJIKey dEt;
    private DJIKey dEu;
    private DJIKey dEv;
    private DJIKey dEw;
    private DJIKey dyR;
    private float eZW;
    private float eZX;
    private float eZY;
    AircraftAttitudeView mAircraftAttitudeView;
    View mAttitudeDisplay;
    LinearLayout mLiveVideoLeftActionBar;
    View mSpeedDisplay;

    public LiveVideoFPVPanelWithPrimaryFlightDisplay(Context context0) {
    }

    public LiveVideoFPVPanelWithPrimaryFlightDisplay(Context context0, AttributeSet attributeSet0) {
    }

    public LiveVideoFPVPanelWithPrimaryFlightDisplay(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    protected void asD() {
    }

    private boolean awF() {
    }

    private void beZ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    public int getLayout() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    public void hR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    public void onFinishInflate() {
    }

    private void setAttiVisible(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        super.updateWidget(dJIKey0, object0);
        this.mAircraftAttitudeView.D(this.mVideoView.getWidth(), this.mVideoView.getHeight());
        if(this.dyR.equals(dJIKey0)) {
            this.mAircraftAttitudeView.setYaw(((float)(((double)(((Double)object0))))));
            return;
        }
        if(this.dEs.equals(dJIKey0)) {
            this.mAircraftAttitudeView.setRoll(((float)(((double)(((Double)object0))))));
            return;
        }
        if(this.dEt.equals(dJIKey0)) {
            this.mAircraftAttitudeView.setPitch(((float)(((double)(((Double)object0))))));
            return;
        }
        if(this.dEu.equals(dJIKey0)) {
            this.eZW = (float)(((Float)object0));
            this.mAircraftAttitudeView.setSpeedX(this.eZW);
            return;
        }
        if(this.dEw.equals(dJIKey0)) {
            this.eZX = (float)(((Float)object0));
            this.mAircraftAttitudeView.setSpeedY(this.eZX);
            return;
        }
        if(this.dEv.equals(dJIKey0)) {
            this.eZY = (float)(((Float)object0));
            this.mAircraftAttitudeView.setSpeedZ(this.eZY);
        }
    }
}

