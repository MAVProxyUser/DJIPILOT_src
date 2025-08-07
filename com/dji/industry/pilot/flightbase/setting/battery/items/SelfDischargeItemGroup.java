package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridLayout;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class SelfDischargeItemGroup extends DividerLinearLayout implements KeyView {
    private DJIKey dND;
    private DJIKey dNo;
    private int dNr;
    private Model dqS;
    private KeyPresenter dtQ;
    GridLayout mGridLayout;

    public SelfDischargeItemGroup(Context context0) {
    }

    public SelfDischargeItemGroup(Context context0, AttributeSet attributeSet0) {
    }

    public SelfDischargeItemGroup(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, 0);
    }

    public SelfDischargeItemGroup(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void nE(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dND);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNo);
            this.dtQ.onStart();
        }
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

