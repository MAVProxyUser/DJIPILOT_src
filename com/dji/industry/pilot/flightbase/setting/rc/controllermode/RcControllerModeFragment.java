package com.dji.industry.pilot.flightbase.setting.rc.controllermode;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcSlaveStickModePM430View;
import com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcSlaveStickModeView;
import com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView;

public class RcControllerModeFragment extends MenuFragment {
    private static final String enh;
    private RcSlaveStickModeView eni;
    private RcSlaveStickModePM430View enj;
    private RcStickModeView enk;
    TextView mRcMasterContentTv;
    TextView mRcSlaveContentTv;

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    public static RcControllerModeFragment fD(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.updateView(this.getArguments().getBoolean("key_is_rc_slave", false));
        return view0;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.eni = null;
        this.enk = null;
    }

    private void updateView(boolean z) {
    }
}

