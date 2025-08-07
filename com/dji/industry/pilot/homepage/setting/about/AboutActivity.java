package com.dji.industry.pilot.homepage.setting.about;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentTransaction;
import com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment;
import com.dji.industry.pilot.playback.ThemedActivity;

public class AboutActivity extends ThemedActivity {
    TextView mTitleTv;
    Toolbar mToolbar;

    public static Intent QQOOOO(Context context0) {
    }

    private void Uk() {
    }

    private void az(View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$nnvpgv-9P9CtPOyKRf9ySnz6ZQ8(AboutActivity aboutActivity0, View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.Uk();
        AboutFragment aboutFragment0 = AboutFragment.qn(0);
        FragmentTransaction fragmentTransaction0 = this.getSupportFragmentManager().jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A053C, aboutFragment0);  // id:home_about_container
        fragmentTransaction0.commitAllowingStateLoss();
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    public void setTitle(String s) {
    }
}

