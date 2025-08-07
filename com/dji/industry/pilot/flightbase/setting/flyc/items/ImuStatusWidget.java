package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.imu.ImuCalibrateDialog;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.reporter.Reporter;
import dji.common.flightcontroller.RedundancySensorUsedState;
import dji.common.flightcontroller.imu.IMUState;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import java.util.List;

public class ImuStatusWidget extends ConstraintLayout implements KeyView {
    private Model dFC;
    private DJIKey dUf;
    private RedundancySensorUsedState dUk;
    private int[] dUt;
    private static final int dUu;
    private static final int dUv;
    private static final int dUw;
    private DJIKey dUx;
    private DJIKey dUy;
    private int dUz;
    private KeyPresenter dtQ;
    private DJIKey duy;
    private IMUState dvs;
    private DJIKey dzJ;
    private boolean dzK;
    List mSettingUiFlycAccTitles;
    List mSettingUiFlycImuAccs;
    List mSettingUiFlycImuGyros;
    Group mSettingUiFlycImuLy2;
    Group mSettingUiFlycImuLy3;

    public ImuStatusWidget(Context context0) {
    }

    public ImuStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ImuStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void aDQ() {
    }

    private void asD() {
    }

    private void initialize(Context context0) {
    }

    private void oe(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dtQ.onStop();
    }

    @OnClick({0x7F0A0D1D})  // id:setting_menu_imu_calibrate
    protected void startCompassCalibrating() {
        if(!MultiRcManager.getInstance().Gz()) {
            ToastBox.dh(AndUtil.iY(0x7F111A1D));  // string:setting_multi_rc_can_not_calibrate_imu "Current RC does not have aircraft 
                                                  // flight control. Unable to calibrate IMU"
            return;
        }
        if(this.dzK) {
            ToastBox.iT(0x7F111B3C);  // string:setting_ui_imu_tip "Motors Spinning. Cannot Calibrate IMU."
            return;
        }
        if(this.dFC != null && this.dFC != Model.UNKNOWN_AIRCRAFT) {
            new ImuCalibrateDialog(this.getContext()).show();
            Reporter.getInstance().fN("DPilot_IMU_calibration");
            return;
        }
        ToastBox.iT(0x7F1100E1);  // string:app_check_aircraft_connection "Please check if the aircraft is connected."
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

