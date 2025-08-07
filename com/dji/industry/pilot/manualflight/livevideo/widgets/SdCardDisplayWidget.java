package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.view.SDCardStateWidget;

public class SdCardDisplayWidget extends SDCardStateWidget {
    private boolean fcP;
    private boolean ffW;

    public SdCardDisplayWidget(Context context0) {
    }

    public SdCardDisplayWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SdCardDisplayWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.view.SDCardStateWidget
    public void atd() {
        if(!this.fcP && (this.isInserted()) && (this.ffW)) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    @Override  // com.dji.industry.pilot.view.SDCardStateWidget
    public void onAttachedToWindow() {
    }

    public void setForceInvisible(boolean z) {
    }
}

