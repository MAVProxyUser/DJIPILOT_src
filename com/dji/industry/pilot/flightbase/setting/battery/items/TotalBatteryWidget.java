package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoRelativeLayout;
import dji.common.battery.BatteryOverview;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class TotalBatteryWidget extends AutoRelativeLayout implements KeyView {
    private static final String TAG;
    private Model dFC;
    private DJIKey dNo;
    private BatteryOverview[] dOa;
    private final int dOc;
    private final int dOd;
    private DJIKey dOu;
    private int dOv;
    private KeyPresenter dtQ;
    private int duB;
    private DJIKey duw;
    private DJIKey dux;
    private DJIKey duy;
    TextView mSettingMenuBatteryFlightTime;
    TextView mSettingMenuBatteryFlyTimeTv;
    TextView mSettingMenuBatteryTotal;
    TextView mSettingMenuBatteryTotalTv;

    public TotalBatteryWidget(Context context0) {
    }

    public TotalBatteryWidget(Context context0, AttributeSet attributeSet0) {
    }

    public TotalBatteryWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public TotalBatteryWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void aBd() {
    }

    private void aBe() {
    }

    private void aBf() {
    }

    private void asD() {
    }

    public int getBatteryCnt() {
    }

    private void initialize(Context context0) {
        LayoutInflater.from(context0).inflate(0x7F0D0280, this, true);  // layout:setting_menu_battery_total_layout
        ButterKnife.bind(this);
        this.asD();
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

