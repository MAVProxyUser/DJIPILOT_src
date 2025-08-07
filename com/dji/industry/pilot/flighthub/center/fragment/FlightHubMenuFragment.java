package com.dji.industry.pilot.flighthub.center.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.ListItemView;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.data.repository.FlightHubDataRepository;

public class FlightHubMenuFragment extends AppFragment {
    public interface onMenuClickListener {
        void onItemClick(View arg1);
    }

    private FlightHubDataRepository exO;
    private onMenuClickListener exP;
    ListItemView mFhSettingItem;
    ListItemView mHelperItem;
    ListItemView mTeamManagerItem;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onMenuClickListener flightHubMenuFragment$onMenuClickListener0) {
    }

    private void aOO() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0132;  // layout:fragment_flighthub_center_menu
    }

    private void initView() {
    }

    public void onCloudSyncEvent(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public void onMenuClick(View view0) {
    }
}

