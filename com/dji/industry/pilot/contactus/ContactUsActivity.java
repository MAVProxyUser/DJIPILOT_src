package com.dji.industry.pilot.contactus;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.playback.ThemedActivity;

public class ContactUsActivity extends ThemedActivity {
    public static final String EXTRA_TITLE;
    String bLi;
    public static final String bOK;
    FrameLayout mContainer;
    String mTitle;
    Toolbar mToolbar;

    protected void Jr() {
    }

    private boolean Js() {
    }

    private void Q(View view0) {
    }

    private void Vm() {
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            this.getSupportActionBar().setTitle(this.mTitle);
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setPopupTheme(this.bzv());
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new -..Lambda.ContactUsActivity.PQypKEvTF032VaK1L_1-BM1CZbE(this));
        this.bxW();
        this.bxV();
    }

    private void Vn() {
        new Builder(this).gj(0x7F111C76).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ContactUsActivity.u2jkZ-1ZCnvDQePhHUtAk_F0MjA(this)).ad(false).QY().show();  // string:silent_mode_state_tips "Network Unavailable. The Local Data Mode is activated"
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void ek(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$6VWCZzDFHfexOgRtW5RKL958C2Q(ContactUsActivity contactUsActivity0, String s) {
    }

    public static void lambda$PQypKEvTF032VaK1L_1-BM1CZbE(ContactUsActivity contactUsActivity0, View view0) {
    }

    public static void lambda$u2jkZ-1ZCnvDQePhHUtAk_F0MjA(ContactUsActivity contactUsActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void onClickFeedback() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }
}

