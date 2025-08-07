package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoRelativeLayout;
import dji.common.basestation.BaseStationBatteryState;
import dji.keysdk.DJIKey;

public class RtkBatteryInfoSubWidget extends AutoRelativeLayout implements KeyView {
    private float dOP;
    private float dOQ;
    private KeyPresenter drg;
    private float euu;
    private int euv;
    private DJIKey euw;
    RtkBatteryInfoItemWidget mCurrentWg;
    RtkBatteryInfoItemWidget mTemperatureWg;
    RtkBatteryInfoItemWidget mVoltageWg;
    RtkBatteryInfoItemWidget mVolumeWg;

    public RtkBatteryInfoSubWidget(Context context0) {
    }

    public RtkBatteryInfoSubWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkBatteryInfoSubWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkBatteryInfoSubWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void asD() {
    }

    private void initialize(Context context0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        if(this.isInEditMode()) {
            return;
        }
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.euw);
        this.drg.onStart();
        super.onAttachedToWindow();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.euw)) {
            LogUtil.d("RtkBatteryInfoSubWidget", "Voltage: " + ((BaseStationBatteryState)object0).getVoltage() + " current: " + ((BaseStationBatteryState)object0).getCurrent() + " RemainCapacity: " + ((BaseStationBatteryState)object0).getCapacityPercent());
            this.dOP = ((float)((BaseStationBatteryState)object0).getVoltage()) / 1000.0f;
            this.euu = ((float)((BaseStationBatteryState)object0).getCurrent()) / 1000.0f;
            this.euu = this.euu < 0.0f ? 0.0f - this.euu : this.euu;
            this.euv = ((BaseStationBatteryState)object0).getCapacityPercent();
            this.dOQ = ((BaseStationBatteryState)object0).getTemperature();
            this.updateView();
        }
    }
}

