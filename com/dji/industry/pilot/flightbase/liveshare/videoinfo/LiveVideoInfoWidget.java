package com.dji.industry.pilot.flightbase.liveshare.videoinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class LiveVideoInfoWidget extends RelativeLayout implements View {
    Presenter dCE;
    TextView mAudioRateValueTv;
    LinearLayout mBaseLiveLayoutLl;
    TextView mCacheListValueTv;
    TextView mFrameValueTv;
    TextView mNetworkValueTv;
    TextView mVideoRateValueTv;

    public LiveVideoInfoWidget(Context context0) {
    }

    public LiveVideoInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LiveVideoInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void ds(boolean z) {
        if(z) {
            this.dCE.onStart();
            return;
        }
        this.dCE.onStop();
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void gQ(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void gR(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void gS(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void gT(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoContract$View
    public void gU(String s) {
        this.mNetworkValueTv.setText(s);
    }

    private int getLayout() {
    }

    private void initializeInjector() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.dCE.onStart();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

