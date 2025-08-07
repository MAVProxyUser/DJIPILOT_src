package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.ViewGroup.LayoutParams;

public class VideoTextureView extends TextureView {
    public VideoTextureView(Context context0) {
        super(context0);
    }

    public VideoTextureView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public VideoTextureView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    public VideoTextureView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
        if(viewGroup$LayoutParams0.width > 0 && viewGroup$LayoutParams0.height > 0) {
            this.setMeasuredDimension(viewGroup$LayoutParams0.width, viewGroup$LayoutParams0.height);
            return;
        }
        super.onMeasure(v, v1);
    }
}

