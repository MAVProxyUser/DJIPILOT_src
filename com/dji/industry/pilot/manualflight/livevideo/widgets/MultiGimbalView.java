package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class MultiGimbalView extends RelativeLayout {
    public static final int ffp;
    public static final int ffq;
    public static final int ffr;
    public static final int ffs;
    public static final int fft;
    ImageView mIvCheckMark;
    private volatile int mState;
    TextView mTvCameraName;
    TextView mTvGimbalIndex;

    public MultiGimbalView(Context context0) {
    }

    public MultiGimbalView(Context context0, AttributeSet attributeSet0) {
    }

    public MultiGimbalView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void bhe() {
    }

    public int getState() {
        return this.mState;
    }

    private void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void setCameraName(String s) {
    }

    public void setGimbalIndex(int v) {
    }

    public void setState(int v) {
    }
}

