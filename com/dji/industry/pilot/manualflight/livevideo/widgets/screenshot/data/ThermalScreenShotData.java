package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data;

import android.graphics.RectF;
import android.view.View;
import dji.log.DJILog;

public class ThermalScreenShotData extends KeepPositionShotData {
    private static final String TAG;
    private RectF cpl;

    public ThermalScreenShotData(View view0, RectF rectF0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.KeepPositionShotData
    public RectF E(int v, int v1) {
        RectF rectF0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        rectF0.set(this.cpl.left * ((float)v), this.cpl.top * ((float)v1), this.cpl.right * ((float)v), this.cpl.bottom * ((float)v1));
        DJILog.d("ThermalScreenShotData", "getRectF:" + rectF0.toString(), new Object[0]);
        return rectF0;
    }
}

