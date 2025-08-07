package com.dji.industry.pilot.flightbase.checklist.rcbattery;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.common.remotecontroller.ChargeRemaining;
import dji.keysdk.DJIKey;

public class RcBatteryWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey dvJ;
    private DJIKey dvK;
    private ChargeRemaining dvL;
    private boolean dvM;

    public RcBatteryWidget(Context context0) {
    }

    public RcBatteryWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RcBatteryWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void asD() {
    }

    private void init() {
    }

    private void initView() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateRcBattery() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dvJ)) {
            this.updateRcBattery();
        }
    }
}

