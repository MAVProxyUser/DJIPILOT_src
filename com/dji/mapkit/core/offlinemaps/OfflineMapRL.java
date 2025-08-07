package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

public class OfflineMapRL extends RelativeLayout {
    private boolean gVy;

    public OfflineMapRL(Context context0) {
    }

    public OfflineMapRL(Context context0, AttributeSet attributeSet0) {
    }

    public OfflineMapRL(Context context0, AttributeSet attributeSet0, int v) {
    }

    public boolean bSL() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(!this.gVy) {
            return super.onTouchEvent(motionEvent0);
        }
        super.onTouchEvent(motionEvent0);
        return false;
    }

    public void setDispatchOnTouchEvent(boolean z) {
    }
}

