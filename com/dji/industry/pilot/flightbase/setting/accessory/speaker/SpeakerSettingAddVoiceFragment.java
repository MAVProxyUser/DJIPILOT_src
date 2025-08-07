package com.dji.industry.pilot.flightbase.setting.accessory.speaker;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.dji.industry.pandora.audio.AudioPlayer;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.InputCallback;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.repository.object.Speaker.UploadModel;
import com.dji.industry.pilot.data.repository.object.Speaker.UploadState;
import com.dji.industry.pilot.datareporter.reporter.AccessoryReporter;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton.OnRecordListener;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.hwangjr.rxbus.RxBus;
import com.tbruyelle.rxpermissions2.RxPermissions;
import dji.common.accessory.SettingsDefinitions.AudioStorageLocation;
import dji.sdk.accessory.speaker.AudioFileInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class SpeakerSettingAddVoiceFragment extends MenuFragment implements View {
    private AudioPlayer dMA;
    private Disposable dMB;
    private UploadModel dMC;
    Presenter dMx;
    private RxPermissions dMy;
    private File dMz;
    LinearLayout mButtonsLinearLayout;
    RecordButton mRecordButton;
    TextView mRecordTimesTv;
    TextView mRecordTipsTv;
    TextView mRecordTipsTv2;
    ViewAnimator mRecordViewAnimator;
    private SimpleDateFormat mSimpleDateFormat;
    ImageView mUploadFinishIv;
    ImageView mVoicePlayBtn;
    ImageView mVoicePlayingBtn;

    public SpeakerSettingAddVoiceFragment() {
        this.mSimpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
    }

    private void IIlllll(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_speaker_cancel_record", this.mRecordButton);
            this.aAB();
        }
    }

    private void IIllllll(Boolean boolean0) throws Exception {
    }

    private void IIlllllll(Boolean boolean0) throws Exception {
    }

    private void IIllllllll(Boolean boolean0) throws Exception {
    }

    private void IIlllllllll(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.dMx.Pg();
            SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager());
        }
    }

    private void Il(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public boolean Kkkkkkkkkkk() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
    }

    private File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
        this.aAD();
        AudioFileInfo audioFileInfo0 = new AudioFileInfo(s, AudioStorageLocation.PERSISTENT);
        this.aAI();
        Disposable disposable0 = this.dMx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(audioFileInfo0, file0).subscribe(new -..Lambda.SpeakerSettingAddVoiceFragment.tqRxg1yDOWZ2be6yFprQqBFhz6w(this, file0), new -..Lambda.SpeakerSettingAddVoiceFragment.pbf_iA1es2ddkuYf2zjaOyr7ERs(this, file0, s));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, com.dji.industry.pandora.uikit.materialdialogs.DialogAction dialogAction0) {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0) {
        speakerSettingAddVoiceFragment0.dMz = file0;
        return file0;
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioPlayer audioPlayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, com.dji.industry.pandora.uikit.materialdialogs.DialogAction dialogAction0) {
        materialDialog0.dismiss();
        Boolean boolean0 = Boolean.valueOf(false);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_go_back_confirm", boolean0);
        observableEmitter0.onNext(boolean0);
        observableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, UploadModel speaker$UploadModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Throwable throwable0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, String s) {
    }

    private void aAA() {
    }

    private void aAB() {

        class com.dji.industry.pilot.flightbase.setting.accessory.speaker.SpeakerSettingAddVoiceFragment.2 implements InputCallback {
            final SpeakerSettingAddVoiceFragment dMD;

            com.dji.industry.pilot.flightbase.setting.accessory.speaker.SpeakerSettingAddVoiceFragment.2(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
            }

            @Override  // com.dji.industry.pandora.uikit.dialog.AlertDialog$InputCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, CharSequence charSequence0) {
                alertDialog0.clearError();
                String s = charSequence0.toString().trim();
                if(TextUtils.isEmpty(s)) {
                    alertDialog0.cS("The filename cannot be empty");
                    return;
                }
                if(s.length() > 20) {
                    alertDialog0.cS("Filename cannot be longer than 20 characters.");
                    return;
                }
                if(this.dMD.dMx.hf(s) != null) {
                    alertDialog0.cS(this.dMD.getResources().getString(0x7F111C8B, new Object[]{this.dMD.dMx.hf(charSequence0.toString())}));  // string:speaker_error_filename_invalid "The filename has invalid char \' %s \'"
                    return;
                }
                if(!SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD, s)) {
                    alertDialog0.cS("The filename already exists");
                    return;
                }
                SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD, SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD, SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD), s));
                SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD, SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dMD), s);
                alertDialog0.dismiss();
            }
        }

    }

    private void aAC() {
    }

    private void aAD() {
    }

    private String aAE() {
    }

    private void aAF() {
    }

    private void aAG() {
    }

    private void aAH() {
    }

    private void aAI() {
    }

    private void aAJ() {
    }

    private void aAK() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private boolean fr(String s) {
        return this.dMx.fr(s);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$2LWjgeBk_3NVmJ2TENVorgwPQRw(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$9HrY6fSjSMAFE4vYxhVkMA_SzW8(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, com.dji.industry.pandora.uikit.materialdialogs.DialogAction dialogAction0) {
        SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$DFdR9gz1-C_fDdMmzo2uPaDGilY(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$F0z-1DQGrdRSilbwzD_xuKeXkz4(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$PCGfobu6seSSRPu8dtrqDZxLGO8(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    public static void lambda$UhJHwR1yqJsiCy8G9rIIi0Rkswk(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$VREJsIFXqoY96pBmF4bzqvTyOkU(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(alertDialog0, alertDialog$DialogAction0);
    }

    public static void lambda$ePNlojF-_IWtUkZroJdYzAKLKnE(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$gXK0J4evWW-fldJ7iZbOkX19PC4(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, int v, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$jLXU9n6tuaNKKmS52ArW9tix_SU(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    public static void lambda$lLYnPxY8bLEpK8QqOwlRvJjVtIo(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, com.dji.industry.pandora.uikit.materialdialogs.DialogAction dialogAction0) {
    }

    public static void lambda$mnHTOa6EAT3VormdRhuvqMJaBvI(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0, String s, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    public static void lambda$pbf_iA1es2ddkuYf2zjaOyr7ERs(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0, String s, Throwable throwable0) {
    }

    public static void lambda$tqRxg1yDOWZ2be6yFprQqBFhz6w(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, File file0, UploadModel speaker$UploadModel0) {
    }

    public static void lambda$yNIBU-qp_NHHaMyUpTlYvbNTrsg(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        SpeakerSettingAddVoiceFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(alertDialog0, alertDialog$DialogAction0);
    }

    public static void lambda$zppPBmT0MHFIHDPCsbWr7D5uIQ0(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0, Boolean boolean0) {
    }

    Observable nw(int v) {
        return Observable.create(new -..Lambda.SpeakerSettingAddVoiceFragment.gXK0J4evWW-fldJ7iZbOkX19PC4(this, v));
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class com.dji.industry.pilot.flightbase.setting.accessory.speaker.SpeakerSettingAddVoiceFragment.1 implements OnRecordListener {
            final SpeakerSettingAddVoiceFragment dMD;

            com.dji.industry.pilot.flightbase.setting.accessory.speaker.SpeakerSettingAddVoiceFragment.1(SpeakerSettingAddVoiceFragment speakerSettingAddVoiceFragment0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
            public void Kkkkkk(File file0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
            public void Uuuuuu(float f) {
                this.dMD.mRecordTimesTv.setText(String.format(Locale.US, "%ds", ((int)f)));
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
            public void Wwwww(byte[] arr_b) {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
            public void aAL() {
            }

            @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
            public void onCancel() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        this.mRecordButton.setOnRecordListener(null);
        if(this.mRecordButton.isRecording()) {
            AccessoryReporter.QQOOOOOOO("action", "2");
            this.mRecordButton.bcs();
        }
        GlobalParamsManager.getInstance().ln(false);
        if(this.dMC != null && this.dMC.cSY == UploadState.UPLOADING) {
            this.dMx.Pg();
        }
        File file0 = this.dMz;
        if(file0 != null) {
            file0.delete();
        }
        if(this.mCompositeDisposable != null && (this.mCompositeDisposable.isDisposed())) {
            this.mCompositeDisposable.dispose();
        }
        this.aAD();
        super.onDestroyView();
    }
}

