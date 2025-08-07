package com.dji.industry.pilot.homepage.setting.language;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pandora.utils.ConfigurationEvent;
import com.dji.industry.pilot.R.id;
import com.dji.industry.pilot.playback.ThemedActivity;
import dji.midware.util.DJIEventBusUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MultilingualSettingActivity extends ThemedActivity {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final Intent QQOOOO(Context context0) {
        }
    }

    private int coF;
    private HashMap dwb;
    private final ArrayList eLU;
    public Drawable eLV;
    public static final Companion eLW;

    static {
    }

    public final void Kkkkkk(Drawable drawable0) {
    }

    private final void Uk() {
        Toolbar toolbar0 = (Toolbar)this.nc(id.home_setting_toolbar);
        if(toolbar0 != null) {
            this.getWindow().setFlags(0x400, 0x400);
            this.setSupportActionBar(toolbar0);
            if(this.getSupportActionBar() != null) {
                ActionBar actionBar0 = this.getSupportActionBar();
                if(actionBar0 == null) {
                    Intrinsics.erq();
                }
                actionBar0.setDisplayShowHomeEnabled(true);
                ActionBar actionBar1 = this.getSupportActionBar();
                if(actionBar1 == null) {
                    Intrinsics.erq();
                }
                actionBar1.setDisplayShowTitleEnabled(false);
            }
            toolbar0.setTitle("");
            toolbar0.setPopupTheme(this.bzv());
            toolbar0.setBackgroundColor(this.getResources().getColor(0x7F06034E));  // color:toolbar_bg_black
            toolbar0.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
            toolbar0.setNavigationOnClickListener(new MultilingualSettingActivity.setupToolbar..inlined.let.lambda.1(this));
        }
    }

    public final ArrayList aUw() {
    }

    public final Drawable aUx() {
    }

    public final int aUy() {
    }

    public final void aUz() {
        this.recreate();
        DJIEventBusUtil.getDefault().post(new ConfigurationEvent());
    }

    public void asT() {
        HashMap hashMap0 = this.dwb;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // android.app.Activity
    protected void attachBaseContext(Context context0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public View nc(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    public final void qo(int v) {
    }
}

