package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data;

import android.graphics.Bitmap;
import android.graphics.RectF;

public class LiveVideoScreenShotData extends BaseScreenShotData {
    private Bitmap mBitmap;

    public LiveVideoScreenShotData(Bitmap bitmap0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public RectF E(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public Bitmap getBitmap() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getHeight() {
        return this.mBitmap == null ? 0 : this.mBitmap.getHeight();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getWidth() {
    }
}

