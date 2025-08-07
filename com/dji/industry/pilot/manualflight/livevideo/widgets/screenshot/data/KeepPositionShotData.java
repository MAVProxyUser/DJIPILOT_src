package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import dji.log.DJILog;

public class KeepPositionShotData extends BaseScreenShotData {
    private static final String TAG;
    private Bitmap mBitmap;
    private View mView;

    public KeepPositionShotData(View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public RectF E(int v, int v1) {
        RectF rectF0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        View view0 = this.mView;
        if(view0 != null) {
            int[] arr_v = new int[2];
            view0.getLocationOnScreen(arr_v);
            DJILog.d("KeepPositionShotData", "View getLocationOnScreen:" + arr_v[1] + " " + arr_v[0], new Object[0]);
            float f = (float)this.mView.getResources().getDisplayMetrics().heightPixels;
            float f1 = (float)this.mView.getResources().getDisplayMetrics().widthPixels;
            float f2 = ((float)v1) / f;
            float f3 = ((float)arr_v[0]) * f2 - (f1 * f2 - ((float)v)) / 2.0f;
            float f4 = ((float)arr_v[1]) * f2 - (f * f2 - ((float)v1)) / 2.0f;
            rectF0.set(f3, f4, ((float)this.mView.getWidth()) * f2 + f3, ((float)this.mView.getHeight()) * f2 + f4);
        }
        DJILog.d("KeepPositionShotData", "getRectF:" + rectF0.toString(), new Object[0]);
        return rectF0;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public Bitmap getBitmap() {
        if(this.mView != null && this.mView.getVisibility() == 0) {
            if(this.mBitmap == null) {
                try {
                    this.mBitmap = Bitmap.createBitmap(this.mView.getWidth(), this.mView.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas0 = new Canvas(this.mBitmap);
                    this.mView.draw(canvas0);
                }
                catch(Exception exception0) {
                    DJILog.d("KeepPositionShotData", exception0.getMessage(), new Object[0]);
                    DJILog.d("KeepPositionShotData", "getBitmap:" + (this.mBitmap != null), new Object[0]);
                    return this.mBitmap;
                }
                DJILog.d("KeepPositionShotData", "getBitmap:" + (this.mBitmap != null), new Object[0]);
            }
            return this.mBitmap;
        }
        return null;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getHeight() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.BaseScreenShotData
    public int getWidth() {
    }
}

