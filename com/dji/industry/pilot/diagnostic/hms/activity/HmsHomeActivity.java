package com.dji.industry.pilot.diagnostic.hms.activity;

import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.View;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleStatusViewObject;
import com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView.OnItemClickListener;
import com.dji.industry.pilot.playback.ThemedActivity;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.CompatibilityState;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import io.reactivex.disposables.CompositeDisposable;

public class HmsHomeActivity extends ThemedActivity implements View.OnClickListener, View, OnItemClickListener {
    private static final int dcT;
    private static final int dcU;
    private static final int dcV;
    Presenter dcW;
    android.view.View mAircraftInfo;
    android.view.View mBatteryFirmwareUpgrade;
    TextView mBatteryFirmwareUpgradeStatus;
    private CompositeDisposable mCompositeDisposable;
    ConstraintLayout mConstraintLayout;
    android.view.View mExceptionRecord;
    android.view.View mFirmwareUpgrade;
    TextView mFirmwareUpgradeStatus;
    ImageView mIvAircraftPhoto;
    Guideline mLeftGuideLine;
    android.view.View mLogManager;
    Toolbar mToolbar;
    TextView mTvAircraftStatus;

    private void Illllllllllllllllllllllll(Integer integer0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void T(android.view.View view0) {
    }

    private void Uk() {
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setPopupTheme(this.bzv());
        this.mToolbar.setBackgroundColor(this.getResources().getColor(0x7F06034E));  // color:toolbar_bg_black
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new -..Lambda.HmsHomeActivity.1IG2uQYfyMH6CBaoSGLl7407d54(this));
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0, CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView$OnItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModuleStatusViewObject hmsModuleStatusViewObject0) {
    }

    private void akW() {
        this.mFirmwareUpgrade.setVisibility(0);
        this.mFirmwareUpgrade.setOnClickListener(this);
        this.mFirmwareUpgradeStatus.setVisibility(0);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0056;  // layout:activity_hms_home
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$1IG2uQYfyMH6CBaoSGLl7407d54(HmsHomeActivity hmsHomeActivity0, android.view.View view0) {
    }

    public static void lambda$CzD-uu8zFNgzEM9NV7B9rmM-5XY(HmsHomeActivity hmsHomeActivity0, Boolean boolean0) {
    }

    public static void lambda$YeffaFcF6IBARUHMTRswfN89O_w(HmsHomeActivity hmsHomeActivity0, Integer integer0) {
    }

    public static Integer lambda$csospkxSxxeI4lenmnq09BzZgeI(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0, CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
        Presenter hmsHomeContract$Presenter0 = this.dcW;
        if(hmsHomeContract$Presenter0 != null) {
            hmsHomeContract$Presenter0.onStop();
        }
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = null;
        }
        super.onDestroy();
    }
}

