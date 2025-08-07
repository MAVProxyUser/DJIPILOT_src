package com.dji.industry.pilot.flightbase.setting.perception;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;

public class OmniPerceptionDetailFragment extends MenuFragment {
    Unbinder dxm;
    private boolean ehu;
    TextView mHorizontalIV;
    TextView mVerticalIV;

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    public void fp(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0297;  // layout:setting_menu_omni_perception_detail_layout
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.dxm = ButterKnife.bind(this, this.ceR);
        int v = 0;
        this.mHorizontalIV.setVisibility((this.ehu ? 0 : 8));
        TextView textView0 = this.mVerticalIV;
        if(this.ehu) {
            v = 8;
        }
        textView0.setVisibility(v);
        return this.ceR;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.dxm.unbind();
    }
}

