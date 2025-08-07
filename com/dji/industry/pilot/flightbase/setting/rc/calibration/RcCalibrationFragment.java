package com.dji.industry.pilot.flightbase.setting.rc.calibration;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic.MavicRcCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.RM500CalibrationView;
import dji.keysdk.DJIKey;

public class RcCalibrationFragment extends MenuFragment implements KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey egy;
    private String ejt;
    private static boolean eku;
    private RcOriginCalibrationView ekv;
    private MavicRcCalibrationView ekw;
    private RM500CalibrationView ekx;
    LinearLayout mRcContainer;

    static {
    }

    private void aKi() {
    }

    private void aKj() {
    }

    private void aKk() {
        this.mRcContainer.removeAllViews();
        if(this.ekx == null) {
            this.ekx = (RM500CalibrationView)LayoutInflater.from(this.getContext()).inflate(0x7F0D02C7, null, false);  // layout:setting_ui_rc_rm500_calibration
            this.ekx.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        this.mRcContainer.addView(this.ekx);
        if(!RcCalibrationFragment.eku) {
            new Builder(this.mRcContainer.getContext()).fG(0x7F111B76).fJ(0x7F1100F4).QA().show();  // string:setting_ui_rc_cele_tip "Center both control sticks before pressing Start. 
                                                                                                    // Follow the prompts on screen to calibrate."
            RcCalibrationFragment.eku = true;
        }
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "";
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void hX(String s) {
        LogUtil.d("RcCalibrationFragment", "updateRcCalibrationView rc Name:" + s);
        if(s != null && !s.equalsIgnoreCase(this.ejt)) {
            this.ejt = s;
            this.hY(this.ejt);
        }
    }

    private void hY(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

