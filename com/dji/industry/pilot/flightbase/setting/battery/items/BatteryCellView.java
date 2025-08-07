package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Locale;

public class BatteryCellView extends RelativeLayout {
    private static final float[] dNt;
    private float dNu;
    ProgressBar mBatteryPartPgb;
    TextView mBatteryVoltageTv;

    static {
    }

    public BatteryCellView(Context context0) {
        this(context0, null);
    }

    public BatteryCellView(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryCellView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int Uuuuu(float f) {
    }

    public void setVoltage(float f) {
        if(this.dNu == f) {
            return;
        }
        int v = this.Uuuuu(f);
        if(this.mBatteryPartPgb.getProgress() != v) {
            this.mBatteryPartPgb.setProgress(v);
        }
        this.mBatteryVoltageTv.setText(String.format(Locale.getDefault(), "%.2fV", f));
        this.dNu = f;
    }
}

