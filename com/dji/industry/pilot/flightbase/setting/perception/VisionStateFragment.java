package com.dji.industry.pilot.flightbase.setting.perception;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;

public class VisionStateFragment extends MenuFragment {
    Unbinder dxm;
    private boolean ehJ;
    LinearLayout m245Layout;
    LinearLayout mOmniPerceptionLayout;

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    public void fw(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.dxm.unbind();
    }
}

