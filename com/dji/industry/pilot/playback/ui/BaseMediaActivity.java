package com.dji.industry.pilot.playback.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AppStatus;
import com.dji.industry.pilot.SplashActivity;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.events.BackToActivityEvent;
import com.dji.industry.pilot.playback.events.ExitPlaybackEvent;
import com.hwangjr.rxbus.RxBus;
import dji.log.DJILog;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.io.File;
import java.util.List;

public abstract class BaseMediaActivity extends AppCompatActivity implements BaseView {
    private Object eRI;
    private SimpleDialog ggx;
    protected boolean isNeedStop;
    private boolean mPaused;

    private void Kkk(DialogInterface dialogInterface0) {
    }

    private static void O0000000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public Single Wwww(String s, String s1, String s2) {
        return this.Wwwwwwwwwwwwwwww(s, s1, s2, null);
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public Single Wwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public Single Wwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public void Wwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, SingleEmitter singleEmitter0) throws Exception {
        if(this.mPaused) {
            singleEmitter0.onError(new RuntimeException("Activity is Paused."));
            return;
        }
        Builder simpleDialog$Builder0 = new Builder(this).Kkkkkkkkkk(s).Kkkkkkkkk(s1).Kkkkkkkk(s2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseMediaActivity.2_UfgPVqLiNRGUfROkpTaMiU-Yk(singleEmitter0));
        if(s3 != null) {
            simpleDialog$Builder0.Kkkkkk(s3).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseMediaActivity.ceR6MqfZ74W3o3kem0ztqrzAqE0(singleEmitter0));
        }
        simpleDialog$Builder0.ad(false).QY().show();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, SingleEmitter singleEmitter0) throws Exception {
        new Builder(this).Kkkkkkkkkk(s).Kkkkkkkkk(s1).Kkkkkkkk(s2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s3, false, null).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseMediaActivity.4BBPwoVkRkdx_C_0It-DtRLxmjE(singleEmitter0)).ad(false).QY().show();
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public void bAR() {
        this.kK("");
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BaseView
    public void bAS() {
    }

    public void bxY() {
    }

    public abstract int getLayoutId();

    protected void hideLoadingDialog() {
    }

    protected void kK(String s) {
    }

    public static void lambda$2_UfgPVqLiNRGUfROkpTaMiU-Yk(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$DCKzTVHV83D01_CUKcFkRIWUSXU(BaseMediaActivity baseMediaActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$bJCG5BPioR_VhhhpZOOHKOJPMSg(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ceR6MqfZ74W3o3kem0ztqrzAqE0(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        BaseMediaActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(singleEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$i2EeYcYNH8l7Egl2CbYorFh0tbE(BaseMediaActivity baseMediaActivity0, String s, String s1, String s2, String s3, SingleEmitter singleEmitter0) {
    }

    public static void lambda$zNfhhRUf7ymqJdEc2YJgeohcoBk(BaseMediaActivity baseMediaActivity0, String s, String s1, String s2, String s3, SingleEmitter singleEmitter0) {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(AppStatus.isRecyvle()) {
            this.isNeedStop = true;
            try {
                DJILog.e("BaseMediaActivity", " Class.forName( com.dji.industry.pilot.SplashActivity  )", new Object[0]);
                AppStatus.goLauncherApp(SplashActivity.class);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            this.finish();
            DJILog.e("BaseMediaActivity", "onCreate isNeedStop,finish", new Object[0]);
            return;
        }
        this.bxY();
        this.setContentView(this.getLayoutId());
        RxBus.aWN().register(this.eRI);
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onPause() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        this.mPaused = false;
    }

    @Override  // android.app.Activity
    public void onWindowFocusChanged(boolean z) {
    }

    class com.dji.industry.pilot.playback.ui.BaseMediaActivity.1 {
        final BaseMediaActivity ggy;

        com.dji.industry.pilot.playback.ui.BaseMediaActivity.1(BaseMediaActivity baseMediaActivity0) {
        }

        public void onBackToActivity(BackToActivityEvent backToActivityEvent0) {
        }

        public void onExitPlayback(ExitPlaybackEvent exitPlaybackEvent0) {
        }
    }

}

