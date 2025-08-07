package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar.OnSeekBarChangeListener;
import com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.disposables.CompositeDisposable;

public class RtkBatteryWidget extends DividerRelativeLayout implements KeyView, OnSeekBarChangeListener {
    private CompositeDisposable cCd;
    private KeyPresenter drg;
    private DJIKey dwf;
    private int euA;
    private static final int euy;
    private static final int euz;
    BatteryWarningSeekBar mRtkLowBatterySeekBar;

    public RtkBatteryWidget(Context context0) {
    }

    public RtkBatteryWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkBatteryWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.euA = 10;
        this.dwf = FlightControllerKey.createRTKKey("RtkReferenceStationSource");
        this.initialize(context0);
    }

    public RtkBatteryWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.euA = 10;
        this.dwf = FlightControllerKey.createRTKKey("RtkReferenceStationSource");
        this.initialize(context0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v, boolean z) {
    }

    private void aAW() {
        int v = (int)this.getResources().getDimension(0x7F0700C7);  // dimen:battery_seekbar_width
        int v1 = (int)this.getResources().getDimension(0x7F0700C6);  // dimen:battery_seekbar_margin_start
        Drawable drawable0 = this.getContext().getResources().getDrawable(0x7F0807D4);  // drawable:seekbar_low_battery_bg
        Drawable drawable1 = this.getContext().getResources().getDrawable(0x7F0807DB);  // drawable:seekbar_thumb_white_big
        Drawable drawable2 = this.getContext().getResources().getDrawable(0x7F0807DE);  // drawable:seekbar_thumb_white_pressed
        this.mRtkLowBatterySeekBar.Xxx(v, v1);
        this.mRtkLowBatterySeekBar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, drawable1, drawable2);
        this.mRtkLowBatterySeekBar.Ccccccc(40, 10);
        this.mRtkLowBatterySeekBar.setOnSeekBarChangeListener(this);
    }

    private void aNb() {
    }

    private void aNc() {
    }

    private void atd() {
    }

    private void initialize(Context context0) {
        LayoutInflater.from(context0).inflate(0x7F0D02DC, this, true);  // layout:setting_ui_rtk_battery_info_layout
        ButterKnife.bind(this);
        this.cCd = new CompositeDisposable();
        this.aAW();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwf);
    }

    public static void lambda$PbWu56qhmFR1corq_FHG__6BM1Q(RtkBatteryWidget rtkBatteryWidget0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        RxBusUtil.unregister(this);
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
        }
        super.onDetachedFromWindow();
    }

    public void onEventMultiRcRtkBaseStationLowBatteryValueChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

