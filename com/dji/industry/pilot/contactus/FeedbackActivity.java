package com.dji.industry.pilot.contactus;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.playback.ThemedActivity;

public class FeedbackActivity extends ThemedActivity {
    Toolbar mToolbar;

    private void Q(View view0) {
    }

    public static Intent QQOOOO(Context context0) {
        return new Intent(context0, FeedbackActivity.class);
    }

    private void Vm() {
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setPopupTheme(this.bzv());
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new -..Lambda.FeedbackActivity.AIQ3P34IYKK7uyBLfjrVch89VeM(this));
        this.bxW();
        this.bxV();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$AIQ3P34IYKK7uyBLfjrVch89VeM(FeedbackActivity feedbackActivity0, View view0) {
    }

    public void onClickSubmit() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }
}

