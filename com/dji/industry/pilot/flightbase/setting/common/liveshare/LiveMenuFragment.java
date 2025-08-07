package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherTextCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherTextCell;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;

public class LiveMenuFragment extends MenuFragment implements View.OnClickListener, OnCheckedChangedListener, View {
    private static final String TAG;
    Presenter dRR;
    private boolean dRS;
    SwitcherTextCell mCustomizeLiveShare;
    SwitcherTextCell mFlightHubLiveShare;
    SwitcherTextCell mGB28181LiveShare;

    public LiveMenuFragment() {
        this.dRS = false;
    }

    private void OO00(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherTextCell$OnCheckedChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherTextCell switcherTextCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LiveShareType liveMenuPresenter$LiveShareType0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LiveShareType liveMenuPresenter$LiveShareType0) {
    }

    private GBLiveConfig aCA() {
        GBLiveConfig gBLiveConfig0 = new GBLiveConfig();
        gBLiveConfig0.setIpAddress(SharedPreferencesUtil.getString("pref_key_gb28181_config_ip", "", true));
        gBLiveConfig0.setPort(SharedPreferencesUtil.getString("pref_key_gb28181_config_port", "", true));
        gBLiveConfig0.setServerId(SharedPreferencesUtil.getString("pref_key_gb28181_config_server_id", "", true));
        gBLiveConfig0.setProtocolType(SharedPreferencesUtil.getInt("pref_key_gb28181_config_protocol_type", 0, true));
        gBLiveConfig0.setPassword(SharedPreferencesUtil.getString("pref_key_gb28181_config_psw", "", true));
        gBLiveConfig0.setAgentId(SharedPreferencesUtil.getString("pref_key_gb28181_config_agent_id", "", true));
        gBLiveConfig0.setChannelGb1(SharedPreferencesUtil.getString("pref_key_gb28181_config_channel_1", "", true));
        gBLiveConfig0.setChannelGb2(SharedPreferencesUtil.getString("pref_key_gb28181_config_channel_2", "", true));
        return gBLiveConfig0;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void aCx() {
    }

    private void aCy() {
    }

    private void aCz() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void eg(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void eh(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void ei(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
    }

    public static void lambda$JDTqtBgFcMvxLox47QjRwnug4IA(LiveMenuFragment liveMenuFragment0, Boolean boolean0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
        switch(view0.getId()) {
            case 0x7F0A0700: {  // id:live_share_menu_customize
                CustomizeConfigFragment customizeConfigFragment0 = new CustomizeConfigFragment();
                LiveMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), customizeConfigFragment0, true);
                return;
            }
            case 0x7F0A0702: {  // id:live_share_menu_gb28181
                GB28181ConfigFragment gB28181ConfigFragment0 = new GB28181ConfigFragment();
                LiveMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), gB28181ConfigFragment0, true);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.initView();
        this.dRR.onStart();
        return this.ceR;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
    }
}

