package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoRelativeLayout;
import dji.common.battery.ConnectionState;
import dji.common.product.Model;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import java.text.DecimalFormat;

public class BatteryInfoWidget extends AutoRelativeLayout implements KeyView {
    private Model dFC;
    private DJIKey dNO;
    private DJIKey dOF;
    private DJIKey dOG;
    private DJIKey dOH;
    private DJIKey dOI;
    private DJIKey dOJ;
    private DJIKey dOK;
    private DJIKey dOL;
    private DJIKey dOM;
    private boolean dON;
    private int dOO;
    private float dOP;
    private float dOQ;
    private ConnectionState dOR;
    private int dOS;
    private float dOT;
    private float dOU;
    private ConnectionState dOV;
    private KeyPresenter dtQ;
    private DJIKey duy;
    private DecimalFormat mDecimalFormat;
    AutoRelativeLayout mSettingMenuBattery0;
    AutoRelativeLayout mSettingMenuBattery1;
    TextView mSettingMenuBatteryPct;
    TextView mSettingMenuBatteryPct1;
    TextView mSettingMenuBatteryStatus;
    TextView mSettingMenuBatteryStatus1;
    TextView mSettingMenuBatteryTemp;
    TextView mSettingMenuBatteryTemp1;
    TextView mSettingMenuBatteryTitle;
    TextView mSettingMenuBatteryTitle1;
    TextView mSettingMenuBatteryVoltage;
    TextView mSettingMenuBatteryVoltage1;

    public BatteryInfoWidget(Context context0) {
    }

    public BatteryInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BatteryInfoWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private final String Lllll(float f) {
    }

    private void aBb() {
        this.mSettingMenuBattery1.setVisibility((this.dON ? 8 : 0));
        this.mSettingMenuBatteryTitle1.setText("Battery 2");
    }

    private void aBc() {
    }

    private void asD() {
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.duy = ProductKey.create("ModelName");
        this.dNO = BatteryKey.create("isInSingleBatteryMode");
        this.dOF = BatteryKey.create("ChargeRemainingInPercent", 0);
        this.dOG = BatteryKey.create("Voltage", 0);
        this.dOH = BatteryKey.create("Temperature", 0);
        this.dOI = BatteryKey.create("ConnectionState", 0);
        this.dOJ = BatteryKey.create("ChargeRemainingInPercent", 1);
        this.dOK = BatteryKey.create("Voltage", 1);
        this.dOL = BatteryKey.create("Temperature", 1);
        this.dOM = BatteryKey.create("ConnectionState", 1);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duy);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNO);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOF);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOG);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOH);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOI);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOJ);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOK);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOL);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dOM);
    }

    private void initialize(Context context0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setPctText(DJIKey dJIKey0) {
    }

    private void setStatusText(DJIKey dJIKey0) {
        if(this.dOR == null) {
            return;
        }
        if(dJIKey0.equals(this.dOI)) {
            this.mSettingMenuBatteryStatus.setText(this.dOR.toString());
            return;
        }
        if(dJIKey0.equals(this.dOM)) {
            this.mSettingMenuBatteryStatus1.setText(this.dOV.toString());
        }
    }

    private void setTemText(DJIKey dJIKey0) {
    }

    private void setVoltageText(DJIKey dJIKey0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

