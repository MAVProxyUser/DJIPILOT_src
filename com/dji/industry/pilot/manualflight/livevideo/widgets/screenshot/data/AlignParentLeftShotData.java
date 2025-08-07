package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;

public class AlignParentLeftShotData extends BaseScreenShotData {
    private static final String TAG;
    private int frP;
    private boolean frQ;
    private Bitmap mBitmap;
    private View mView;

    public AlignParentLeftShotData(View view0, int v, boolean z) {
        this.frP = 0;
        this.frQ = false;
        this.mView = view0;
        this.frP = v;
        this.frQ = z;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public RectF E(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public Bitmap getBitmap() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getHeight() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getWidth() {
    }
}

