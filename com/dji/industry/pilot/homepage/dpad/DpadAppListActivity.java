package com.dji.industry.pilot.homepage.dpad;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.playback.ThemedActivity;

public class DpadAppListActivity extends ThemedActivity {
    Toolbar mToolbar;

    public static Intent QQOOOO(Context context0) {
    }

    private void Uk() {
        this.getWindow().setFlags(0x400, 0x400);
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setPopupTheme(this.bzv());
        this.mToolbar.setBackgroundColor(this.getResources().getColor(0x7F06034E));  // color:toolbar_bg_black
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new -..Lambda.DpadAppListActivity.SGB0aVBFyoWik2vY1YtbNFBJPTo(this));
    }

    private void az(View view0) {
        this.onBackPressed();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$SGB0aVBFyoWik2vY1YtbNFBJPTo(DpadAppListActivity dpadAppListActivity0, View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }
}

