package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class SdrVideoRateTextCell extends TextCell implements KeyView {
    private KeyPresenter drg;
    private String edc;
    private DJIKey edh;

    public SdrVideoRateTextCell(Context context0) {
    }

    public SdrVideoRateTextCell(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SdrVideoRateTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

