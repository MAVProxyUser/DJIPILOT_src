package com.dji.industry.pilot.manualflight.livevideo.widgets.accessory;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class SearchlightLEDTemperatureTextView extends AppCompatTextView implements KeyView {
    private KeyPresenter drg;
    private DJIKey fhK;
    private DJIKey fhy;

    public SearchlightLEDTemperatureTextView(Context context0) {
    }

    public SearchlightLEDTemperatureTextView(Context context0, AttributeSet attributeSet0) {
    }

    public SearchlightLEDTemperatureTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void asD() {
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

