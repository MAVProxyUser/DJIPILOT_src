package com.dji.industry.pilot.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.data.service.ServiceFactory;
import com.dji.industry.pilot.data.service.config.AccountConfig;
import com.dji.industry.pilot.data.service.config.FlightHubConfig;
import com.dji.industry.pilot.playback.ThemedActivity;

public class ChooseServiceActivity extends ThemedActivity implements CompoundButton.OnCheckedChangeListener {
    private String eOg;
    private String eOh;
    private String eOi;
    private String eOj;
    private String eOk;
    private String eOl;
    private String eOm;
    RadioButton mBetaFhRb;
    TextView mBetaFhServiceTv;
    TextView mCurrentAccountServiceTv;
    TextView mCurrentFhServiceTv;
    RadioButton mDevelopFhRb;
    TextView mDevelopFhServiceTv;
    RadioButton mOfficialAccountRb;
    TextView mOfficialAccountServiceTv;
    RadioButton mReleaseFhRb;
    TextView mReleaseFhServiceTv;
    RadioButton mTestAccountRb;
    TextView mTestAccountServiceTv;
    Toolbar toolbar;

    public ChooseServiceActivity() {
        this.eOj = ServiceFactory.Wwww(FlightHubConfig.class);
        this.eOm = ServiceFactory.Wwww(AccountConfig.class);
    }

    private void IN() {
    }

    private void Q(View view0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void initView() {
    }

    public static void lambda$_J0PeGZhDqiikagChEhB15R7vWY(ChooseServiceActivity chooseServiceActivity0, View view0) {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }
}

