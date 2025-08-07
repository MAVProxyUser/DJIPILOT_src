package com.dji.industry.pilot.flightbase.setting.flyc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.flyc.items.CompassStatusWidget;
import com.dji.industry.pilot.flightbase.setting.flyc.items.ImuStatusWidget;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class SensorsMenuFragment extends MenuFragment implements KeyView {
    private Model dFC;
    private static final String dTW;
    private static final int dTX;
    private DJIKey dTY;
    private KeyPresenter dtQ;
    CompassStatusWidget mSettingMenuSensorsCompass;
    ImuStatusWidget mSettingMenuSensorsImu;
    TabModeWidget mSettingMenuSensorsTab;

    private void Cccc(int v, int v1) {
        if(v1 == 0) {
            this.mSettingMenuSensorsImu.setVisibility(0);
            this.mSettingMenuSensorsCompass.setVisibility(8);
            return;
        }
        this.mSettingMenuSensorsImu.setVisibility(8);
        this.mSettingMenuSensorsCompass.setVisibility(0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return AndUtil.iY(0x7F111A0D);  // string:setting_menu_title_sensors_state "Sensor Status"
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$HwXmzECBYIGsn9ASn0BmHBvpa7Q(SensorsMenuFragment sensorsMenuFragment0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
        TabModeWidget tabModeWidget0 = this.mSettingMenuSensorsTab;
        if(tabModeWidget0 != null) {
            bundle0.putInt("current_sensor_index", tabModeWidget0.getCurrentTab());
        }
        super.onSaveInstanceState(bundle0);
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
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

