package com.dji.industry.pilot.flighthub.center;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment;
import com.dji.industry.pilot.flighthub.center.fragment.FlightHubHelperFragment;
import com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment.onMenuClickListener;
import com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment;
import com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingFragment;
import com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrFragment;
import com.dji.industry.pilot.playback.ThemedActivity;

public class FlightHubCenterActivity extends ThemedActivity implements View, onMenuClickListener {
    private boolean exA;
    Presenter exB;
    private FlightHubMenuFragment exw;
    private FlightHubSettingFragment exx;
    private FlightHubTeamMgrFragment exy;
    private FlightHubHelperFragment exz;
    FrameLayout mDetailsLayout;
    FrameLayout mMenuLayout;
    TextView mTitleTv;
    Toolbar toolbar;

    private void Q(android.view.View view0) {
    }

    public static Intent QQOOOO(Context context0) {
        return new Intent(context0, FlightHubCenterActivity.class);
    }

    private void Vm() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFlightHubFragment baseFlightHubFragment0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
        DaggerFlightHubCenterComponent.aOC().Kkkkkkkkkkkkkkkk(this.getAppComponent()).Wwwwwwww(this.getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlightHubCenterModule(this)).aOD().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void iq(String s) throws Exception {
    }

    private void ir(String s) throws Exception {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    public static void lambda$-9SbPnMq4VgJWoz0NjpRLDAo_LY(FlightHubCenterActivity flightHubCenterActivity0, String s) {
    }

    public static void lambda$o8Ktlj6yYLcz8CmkgV4YSKGX-v0(FlightHubCenterActivity flightHubCenterActivity0, String s) {
        flightHubCenterActivity0.ir(s);
    }

    public static void lambda$wZq3zQFaTeih25wHw3EMQUAAka8(FlightHubCenterActivity flightHubCenterActivity0, android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment$onMenuClickListener
    public void onItemClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void removeFragment() {
    }
}

