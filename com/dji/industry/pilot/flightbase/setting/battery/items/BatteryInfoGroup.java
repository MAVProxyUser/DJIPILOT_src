package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.battery.BatteryOverview;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class BatteryInfoGroup extends ConstraintLayout implements KeyView {
    private static final String TAG;
    private Model dFC;
    private DJIKey dNo;
    private int dNr;
    private BatteryOverview[] dOa;
    private DJIKey dOu;
    private int dOv;
    private int dOw;
    private DJIKey dsT;
    private KeyPresenter dtQ;
    private int duB;
    private DJIKey duw;
    private DJIKey dux;
    private DJIKey duy;
    TextView mBatteryChargeRemaining;
    ViewGroup mContainer;
    TextView mFlightTime;

    public BatteryInfoGroup(Context context0) {
        this(context0, null);
    }

    public BatteryInfoGroup(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public BatteryInfoGroup(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwww(int v, boolean z) {
    }

    public int getConnectedBatteryCount() {
    }

    public void initialize(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsT);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duy);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duw);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOu);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNo);
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dux);
            this.dtQ.onStart();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

