package com.dji.industry.pilot.upgrade.database;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.hwangjr.rxbus.RxBus;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import java.text.SimpleDateFormat;

public class DataUpgradeActivity extends ThemedActivity implements View.OnClickListener, View {
    private final String TAG;
    private static final SimpleDateFormat gtN;
    Presenter gug;
    public static final String guh;
    public static final String gui;
    public static final String guj;
    public static final String guk;
    private int gul;
    private boolean gum;
    private boolean gun;
    private boolean guo;
    private boolean gup;
    private boolean guq;
    private SimpleDialog gur;
    private SimpleDialog gus;
    private SimpleDialog gut;
    private SimpleDialog guu;
    private SimpleDialog guv;
    public static boolean guw;
    private long gux;
    private long guy;
    private String guz;
    public static boolean isRunning;
    TextView mAutoUpgradeTips;
    NestedScrollView mAutoUpgradeWrapper;
    TextView mDataTipTv;
    private String mDbName;
    TextView mDescView;
    RelativeLayout mDetailLy;
    TextView mFinishBtn;
    TextView mForceTv;
    TextView mPgsDescView;
    ProgressBar mPgsView;
    TextView mStartBtn;
    TextView mTitleTv;
    Toolbar mToolbar;

    static {
    }

    private String Kkkkkkkk(String s, int v) {
    }

    private void Llllllllll(Boolean boolean0) throws Exception {
    }

    private void QQO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void QQOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
        this.bHs();
    }

    private static void QQOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    public static Intent QQOOOO(Context context0) {
        Intent intent0 = new Intent(context0, DataUpgradeActivity.class);
        intent0.addFlags(0x4000000);
        return intent0;
    }

    private static void QQOOOO(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Sssssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ssssssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Sssssssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
    }

    private void bHA() {
    }

    private void bHB() {
    }

    private void bHC() {
    }

    private void bHD() {
        if((this.guo) && (GlobalParamsManager.getInstance().aZM()) && (GlobalParamsManager.getInstance().bNC())) {
            this.bHy();
            RxBus.aWN().post(new DataUpgradeSuccessEvent());
            return;
        }
        this.bHz();
        this.mPgsView.setProgress(0);
        this.mPgsDescView.setText(this.getString(0x7F112009, new Object[]{((int)0)}));  // string:upgrade_wait_dialog_desc "%d%%"
        this.mDescView.setText(0x7F111FB1);  // string:upgrade_data_upgrading "Sending data. Do not interrupt device connection."
    }

    private void bHq() {
    }

    private void bHr() {
    }

    private void bHs() {
    }

    private void bHt() {
        this.mStartBtn.setVisibility(4);
        this.mDetailLy.setVisibility(0);
        this.mDataTipTv.setText(0x7F111F98);  // string:upgrade_data_downloading "Downloading data, do not disconnect from the network."
        this.mPgsView.setProgress(0);
        this.mPgsDescView.setText(this.getString(0x7F112009, new Object[]{((int)0)}));  // string:upgrade_wait_dialog_desc "%d%%"
        this.mDescView.setText(this.getString(0x7F111FBD, new Object[]{""}));  // string:upgrade_downloading "Downloading %s"
        this.guy = System.currentTimeMillis();
    }

    private void bHu() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void bHv() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void bHw() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void bHx() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void bHy() {
    }

    private void bHz() {
    }

    private void bI(android.view.View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void goBack() {
    }

    private void initView() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
        DaggerDataUpgradeComponent.bHo().Illllllllllll(this.getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DataUpgradeModule(this)).bHp().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$H94O5OztdHedphQNaYKk9ObZ7iA(DataUpgradeActivity dataUpgradeActivity0, DataFailReason dJIDataUpgradeListener$DataFailReason0) {
    }

    public static void lambda$IpEsSMcNlZBggiBtq3b2Yf9Eq7Q(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$MGoVFnXv7FBR6Q7fsS2Ea59Ol1s(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$NBb5m4mb3PHR_oClYo6F2QDpRyQ(DataUpgradeActivity dataUpgradeActivity0, android.view.View view0) {
    }

    public static void lambda$Sh3av7HtJ6EcUjQFU-ek1L8lGS0(DataUpgradeActivity dataUpgradeActivity0, Boolean boolean0) {
    }

    public static void lambda$ToSNLeNKe5aqkYKMZTYRwmOAdw0(DataUpgradeActivity dataUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$dwT6BrdWYpT-keKneMGm6ntaj8s(DataUpgradeActivity dataUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$eJKKZ88DCfCLQCSWOcG954AP3Gk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$pNHkLJXs7qgiL75l2ulNilyi4j0(DataUpgradeActivity dataUpgradeActivity0, int v) {
    }

    public static void lambda$vb3RpFxvLlS0Jq9NSO9sbzK7caI(DataUpgradeActivity dataUpgradeActivity0, int v) {
    }

    public static void lambda$xPWXPePbcY3ipwQzG9ExYggytB0(DataUpgradeActivity dataUpgradeActivity0) {
    }

    public static void lambda$xSQukGU7Ch2_e5r-v4LxsNO3ojk(DataUpgradeActivity dataUpgradeActivity0) {
    }

    public static void lambda$zOaQJ6hDL5zcBnLKkdQTrPTQRF0(DataUpgradeActivity dataUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$zbGV4JujrUeDwzDMis23wsDEz2E(DataUpgradeActivity dataUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void lc(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void ld(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void le(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        this.goBack();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void vZ(int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$View
    public void wa(int v) {
        this.runOnUiThread(new -..Lambda.DataUpgradeActivity.vb3RpFxvLlS0Jq9NSO9sbzK7caI(this, v));
    }

    private void wk(int v) {
    }

    private void wl(int v) {
    }
}

