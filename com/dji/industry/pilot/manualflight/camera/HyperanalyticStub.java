package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;

public class HyperanalyticStub extends FrameLayout {
    private Presenter eWD;
    HyperanalyticLimitView mHyperanalyticLimitView;
    HyperanalyticModeView mHyperanalyticModeView;

    public HyperanalyticStub(Context context0) {
    }

    public HyperanalyticStub(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticStub(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.init();
    }

    public HyperanalyticStub(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void bcU() {
    }

    private void init() {
    }

    public void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            RxBus.aWN().register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onDroneEvent(DroneEvent droneEvent0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void s(int v, int v1) {
        this.mHyperanalyticModeView.s(v, v1);
    }

    public void setCurrentMaxIndex(int v) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
        this.eWD = liveVideoContract$Presenter0;
        this.mHyperanalyticModeView.setPresenter(this.eWD);
    }
}

