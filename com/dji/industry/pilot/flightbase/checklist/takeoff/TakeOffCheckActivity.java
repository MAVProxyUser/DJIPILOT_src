package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import butterknife.Unbinder;
import com.dji.industry.pilot.playback.ThemedActivity;

public class TakeOffCheckActivity extends ThemedActivity implements ISkipClickListener {
    private Unbinder dxm;
    TakeOffCheckView mTakeOffCheckView;

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.takeoff.TakeOffCheckView$ISkipClickListener
    public void atg() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.takeoff.TakeOffCheckView$ISkipClickListener
    public void ath() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void initView() {
        this.mTakeOffCheckView.setSkipListener(this);
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }
}

