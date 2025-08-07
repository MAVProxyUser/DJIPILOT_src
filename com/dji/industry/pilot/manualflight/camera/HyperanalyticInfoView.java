package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SuperResolutionState;
import dji.keysdk.DJIKey;

public class HyperanalyticInfoView extends LinearLayout implements KeyView {
    private DJIKey cBR;
    private KeyPresenter dtQ;
    private int dwT;
    private DJIKey eXJ;
    private DJIKey eXL;
    private SuperResolutionState eXM;
    HyperanalyticInfoItem mDuration;
    HyperanalyticInfoItem mPhotos;
    HyperanalyticInfoItem mTimeLeft;

    public HyperanalyticInfoView(Context context0) {
    }

    public HyperanalyticInfoView(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticInfoView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void asD() {
    }

    private void bcM() {
        this.mPhotos.setValue(this.eXM.getZoomCapturedCount() + "/" + this.eXM.getCaptureColNum() * this.eXM.getCaptureRowNum());
        this.mTimeLeft.setValue(this.eXM.getCaptureRemainingTime() + "s");
        this.mDuration.setValue(this.eXM.getCaptureRemainingTime() + "s");
    }

    private void hC(boolean z) {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

