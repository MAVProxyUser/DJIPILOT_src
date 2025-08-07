package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.common.battery.BatteryOverview;
import dji.common.battery.ConnectionState;
import dji.common.battery.WarningRecord;
import dji.keysdk.DJIKey;
import java.util.Locale;

public class BatteryInfoView extends ConstraintLayout implements KeyView {
    private static final String SEPARATOR;
    private DJIKey dNQ;
    private DJIKey dNR;
    private DJIKey dNT;
    private WarningRecord dNW;
    private DJIKey dNo;
    private int dOA;
    private int dOB;
    private int dOC;
    private ConnectionState dOD;
    private BatteryOverview[] dOa;
    private DJIKey dOy;
    private int dOz;
    protected KeyPresenter dtQ;
    private DJIKey dts;
    private DJIKey duw;
    TextView mBattery;
    TextView mBatteryChargeRemaining;
    TextView mBatteryCycleTime;
    TextView mBatteryStatus;
    TextView mBatteryTemperature;
    TextView mBatteryVoltage;
    private float mTemperature;

    public BatteryInfoView(Context context0) {
    }

    public BatteryInfoView(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryInfoView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aAZ() {
    }

    private void aBa() {
    }

    private String getUnit() {
    }

    protected void nD(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.duw)) {
            this.mBatteryChargeRemaining.setText(this.getContext().getString(0x7F110120, new Object[]{((int)this.dOB)}));  // string:battery_percent "%d%%"
            return;
        }
        if(dJIKey0.equals(this.dNT)) {
            this.mBatteryCycleTime.setText(String.valueOf(this.dOC));
            return;
        }
        if(dJIKey0.equals(this.dNo)) {
            this.aBa();
            if(this.dOa != null && this.dOa.length > 1) {
                this.mBattery.setText("Battery " + (this.dOz + 1));
                return;
            }
        }
        else {
            if(dJIKey0.equals(this.dts)) {
                float f = UnitUtils.al(this.mTemperature);
                this.mBatteryTemperature.setText(String.format(Locale.getDefault(), "%.1f%s", f, this.getUnit()));
                return;
            }
            if(dJIKey0.equals(this.dOy)) {
                float f1 = ((float)this.dOA) / 1000.0f;
                this.mBatteryVoltage.setText(String.format(Locale.getDefault(), "%.2fV", f1));
                return;
            }
            if((dJIKey0.equals(this.dNR)) || (dJIKey0.equals(this.dNQ))) {
                this.aAZ();
            }
        }
    }
}

