package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.ViewGroup.LayoutParams;

public class VideoSurfaceView extends SurfaceView {
    public VideoSurfaceView(Context context0) {
    }

    public VideoSurfaceView(Context context0, AttributeSet attributeSet0) {
    }

    private void init() {
    }

    @Override  // android.view.SurfaceView
    protected void onMeasure(int v, int v1) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
        if(viewGroup$LayoutParams0.width > 0 && viewGroup$LayoutParams0.height > 0) {
            this.setMeasuredDimension(viewGroup$LayoutParams0.width, viewGroup$LayoutParams0.height);
            return;
        }
        super.onMeasure(v, v1);
    }
}

