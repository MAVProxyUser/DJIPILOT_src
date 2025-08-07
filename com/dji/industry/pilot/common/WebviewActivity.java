package com.dji.industry.pilot.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.playback.ThemedActivity;

public class WebviewActivity extends ThemedActivity {
    public static final String EXTRA_TITLE;
    String bLi;
    public static final String bOK;
    FrameLayout mContainer;
    String mTitle;
    TextView mTitleTv;
    Toolbar mToolbar;

    public void Jr() {
    }

    private boolean Js() {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
        Intent intent0 = new Intent(context0, WebviewActivity.class);
        intent0.putExtra("extra_url", s1);
        intent0.putExtra("extra_title", s);
        return intent0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void ei(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$6dUcSm9vs9CgDDY5MbEmsvzxw7s(WebviewActivity webviewActivity0, String s) {
    }

    public static void lambda$AFdlKojlPTkOOQZdhZtY3UiXzRg(WebviewActivity webviewActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.app.Activity
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() == 0x102002C) {
            this.finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem0);
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onResume() {
    }
}

