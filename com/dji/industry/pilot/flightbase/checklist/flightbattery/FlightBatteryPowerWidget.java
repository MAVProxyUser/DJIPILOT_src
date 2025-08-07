package com.dji.industry.pilot.flightbase.checklist.flightbattery;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.keysdk.DJIKey;

public class FlightBatteryPowerWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private int duA;
    private int duB;
    private DJIKey duu;
    private DJIKey duv;
    private DJIKey duw;
    private DJIKey dux;
    private DJIKey duy;
    private int duz;

    public FlightBatteryPowerWidget(Context context0) {
        this(context0, null);
    }

    public FlightBatteryPowerWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FlightBatteryPowerWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void asH() {
    }

    private void asI() {
    }

    private void init() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.asH();
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

