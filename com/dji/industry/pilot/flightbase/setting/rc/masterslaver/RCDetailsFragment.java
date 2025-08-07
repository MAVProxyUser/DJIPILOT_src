package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;

public class RCDetailsFragment extends MenuFragment implements View {
    RCDetailsPresenter enI;
    private RcMasterSlaverState enJ;
    TextView mAuthCodeTv;
    TextView mConnectTv;
    TextView mFrePointTv;
    TextView mMasterTv;
    TextView mRecvSpTv;
    TextView mRssiNumTv;
    TextView mSendSpTv;
    TextView mSlaverTv;

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCDetailsContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        DaggerRCDetailsComponent.aKD().Kkkkkkkkkkkkkkkkkkkkkk(this.UI().getAppComponent()).Wwwwwwwwwww(this.UI().getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new RCDetailsModule(this)).aKF().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        this.enI.onStop();
        this.enJ = null;
        super.onDestroyView();
    }
}

