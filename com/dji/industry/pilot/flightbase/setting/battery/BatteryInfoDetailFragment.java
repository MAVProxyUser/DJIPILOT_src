package com.dji.industry.pilot.flightbase.setting.battery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.battery.items.BatteryInfoDetailView;
import dji.keysdk.DJIKey;

public class BatteryInfoDetailFragment extends MenuFragment implements KeyView {
    private DJIKey dNo;
    private int dNp;
    private KeyPresenter dtQ;
    BatteryInfoDetailView mBatteryInfoView;

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void ny(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.dNp = 1;
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
        super.onStart();
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

