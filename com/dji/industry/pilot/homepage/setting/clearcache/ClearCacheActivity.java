package com.dji.industry.pilot.homepage.setting.clearcache;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.dji.industry.pilot.playback.ThemedActivity;

public class ClearCacheActivity extends ThemedActivity {
    private ClearCacheFragment eKp;
    ImageButton mIbBack;
    TextView mTvTitle;

    public static Intent QQOOOO(Context context0) {
    }

    private void aUg() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0045;  // layout:activity_clear_cache
    }

    private void initView() {
        this.mTvTitle.setText(0x7F111866);  // string:setting_menu_clear_cache "Clear Cache"
        this.aUg();
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }
}

