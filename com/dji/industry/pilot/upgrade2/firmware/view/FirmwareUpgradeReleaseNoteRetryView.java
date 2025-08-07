package com.dji.industry.pilot.upgrade2.firmware.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

public class FirmwareUpgradeReleaseNoteRetryView extends ConstraintLayout {
    ImageView mLoadingIcon;
    TextView mMessageTv;
    Button mRetryBtn;

    public FirmwareUpgradeReleaseNoteRetryView(Context context0) {
    }

    public FirmwareUpgradeReleaseNoteRetryView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public FirmwareUpgradeReleaseNoteRetryView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void bMp() {
    }

    public void bMq() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        AnimationDrawable animationDrawable0 = (AnimationDrawable)this.mLoadingIcon.getDrawable();
        if(animationDrawable0 != null) {
            animationDrawable0.stop();
        }
        super.onDetachedFromWindow();
    }

    public void setOnRetryClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void startLoading() {
    }

    public void stopLoading() {
    }
}

