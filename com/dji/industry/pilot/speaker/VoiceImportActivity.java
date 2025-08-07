package com.dji.industry.pilot.speaker;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.filepicker.FilePickerActivity;
import com.dji.industry.pilot.filepicker.FilePickerModule;
import com.dji.industry.pilot.speaker.view.TopTipsView;
import com.dji.industry.pilot.view.CommonProgressDialog;
import java.util.List;
import java.util.Map;

public class VoiceImportActivity extends FilePickerActivity implements View {
    private boolean arV;
    private ChangeBounds fGb;
    Presenter gnK;
    private CommonProgressDialog gnL;
    private SimpleDialog gnM;
    private SimpleDialog gnN;
    private ConstraintSet gnO;
    private ConstraintSet gnP;
    private boolean gnQ;
    private Handler mHandler;
    ConstraintLayout mRootView;
    TopTipsView mTopTipsView;

    private void Illlllllllllllllllllllllllll(DialogInterface dialogInterface0) {
        this.gnM = null;
    }

    private void Illllllllllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, int v2, int v3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter voiceImportContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, Map map0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerActivity
    public com.dji.industry.pilot.filepicker.FilePickerContract.Presenter arI() {
    }

    public Presenter bCV() {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void bCW() {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void bCX() {
    }

    private void bCY() {
    }

    private void bCZ() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerActivity
    public void initializeInjector() {
        super.initializeInjector();
        DaggerVoiceImportComponent.bCT().Illllllllllllll(this.getAppComponent()).Illlllllllllllllllllllll(this.getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FilePickerModule(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VoiceImportModule(this)).bCU().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$X5UK4uatQ09uBaJTp5cm-XJKp_c(VoiceImportActivity voiceImportActivity0) {
    }

    public static void lambda$kPwzqzAaP8NSSp65BcJH9sHtECM(VoiceImportActivity voiceImportActivity0) {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void onCanceled() {
    }

    public void onClickUpload(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.gnO = new ConstraintSet();
        this.gnO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView);
        this.gnP = new ConstraintSet();
        this.gnP.Wwwwwwwwwwwwwwwwwww(this, 0x7F0D007A);  // layout:activity_voice_import_alt
        this.fGb = new ChangeBounds();
        this.fGb.setDuration(200L);
        this.fGb.setInterpolator(new FastOutSlowInInterpolator());
        this.mHandler = new Handler();
        this.arV = SharedPreferencesUtil.getBoolean("first_time_speaker_import_voice", true, false);
        this.gnK.onStart();
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerActivity
    public void onDestroy() {
        this.gnK.onStop();
        this.mHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$View
    public void onError(int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onWindowFocusChanged(boolean z) {
    }
}

