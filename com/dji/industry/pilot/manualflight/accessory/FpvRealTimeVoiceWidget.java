package com.dji.industry.pilot.manualflight.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.object.Speaker.UploadModel;
import com.dji.industry.pilot.data.repository.object.Speaker;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton.OnRecordListener;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton;
import dji.common.accessory.SpeakerState;
import dji.log.GlobalConfig;
import dji.sdk.accessory.speaker.AudioFileInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class FpvRealTimeVoiceWidget extends FrameLayout implements OnRecordListener {
    public interface RecordStateListener {
        void aAL();

        void bct();
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private Speaker cQy;
    private UploadModel dMC;
    AccessoryRepository dMP;
    private RecordStateListener eVR;
    private CompositeDisposable mCompositeDisposable;
    TextView mPlayingTv;
    RecordButton mRecordButton;
    TextView mRecordTimesTv;
    TextView mRecordTipsTv;
    ViewAnimator mRecordViewAnimator;
    ImageView mUploadFinishIv;

    static {
        FpvRealTimeVoiceWidget.DEBUG = GlobalConfig.LOG_DEBUGGABLE;
    }

    public FpvRealTimeVoiceWidget(Context context0) {
    }

    public FpvRealTimeVoiceWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FpvRealTimeVoiceWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public FpvRealTimeVoiceWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
    public void Kkkkkk(File file0) {
    }

    private void Llll(Throwable throwable0) throws Exception {
    }

    private void Lllll(Throwable throwable0) throws Exception {
    }

    private static void OO00(Throwable throwable0) throws Exception {
    }

    private void OO000000000(String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
    public void Uuuuuu(float f) {
        this.mRecordTimesTv.setText(String.format(Locale.US, "%ds", ((int)f)));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
    public void Wwwww(byte[] arr_b) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerState speakerState0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, Boolean boolean0) throws Exception {
        return this.cQy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(audioFileInfo0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadModel speaker$UploadModel0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        observableEmitter0.onNext(Boolean.valueOf(true));
        observableEmitter0.onComplete();
    }

    public void aAA() {
    }

    private void aAF() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
    public void aAL() {
    }

    private void atQ() {
    }

    private void ba(Boolean boolean0) throws Exception {
        this.aAF();
    }

    private void bb(Boolean boolean0) throws Exception {
    }

    private static void bc(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            LogUtil.d("eleven", "endUpload");
        }
    }

    private void bcr() {
        this.mUploadFinishIv.setImageResource(0x7F0802BE);  // drawable:fpv_speaker_failed
        this.mRecordTipsTv.setText(0x7F111CA6);  // string:speaker_upload_failed "Failed to transfer audio."
        while(this.mRecordViewAnimator.getCurrentView().getId() != 0x7F0A114B) {  // id:widget_speaker_upload_finished_iv
            this.mRecordViewAnimator.showNext();
        }
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        Scheduler scheduler0 = AndroidSchedulers.eiu();
        -..Lambda.FpvRealTimeVoiceWidget.29GSXCKV2xwOz7G4bcMkApeTTJk -$$Lambda$FpvRealTimeVoiceWidget$29GSXCKV2xwOz7G4bcMkApeTTJk0 = new -..Lambda.FpvRealTimeVoiceWidget.29GSXCKV2xwOz7G4bcMkApeTTJk(this);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.just(Boolean.valueOf(true)).delay(1200L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$FpvRealTimeVoiceWidget$29GSXCKV2xwOz7G4bcMkApeTTJk0));
    }

    public void bcs() {
    }

    private void bd(Boolean boolean0) throws Exception {
    }

    private ObservableSource be(Boolean boolean0) throws Exception {
    }

    private ObservableSource bf(Boolean boolean0) throws Exception {
    }

    private void bg(Boolean boolean0) throws Exception {
    }

    private void bh(Boolean boolean0) throws Exception {
    }

    public RecordStateListener getRecordStateListener() {
    }

    protected void init() {
    }

    public static void lambda$29GSXCKV2xwOz7G4bcMkApeTTJk(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
        fpvRealTimeVoiceWidget0.ba(boolean0);
    }

    public static void lambda$6xXE0yqifFt35RzAt2Aak9HutfY(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static void lambda$9Lqg23Fi1zkF5MBIy8Anuv0Pn5I(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static void lambda$9ndGtlTA5XL7v_rYiFReEaHrQro(Throwable throwable0) {
    }

    public static void lambda$A8rjx8vXjEk9BYa0nTx0RsGw5ac(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static ObservableSource lambda$B79vb4DxKxGv-8Fm94UM7TQ7KoI(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, AudioFileInfo audioFileInfo0, Boolean boolean0) {
    }

    public static ObservableSource lambda$M9vIvbS__VDS_I3UAAU7cN_eYUw(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static void lambda$MS2cp9f4rkeBdFeX4h8zhY3qSP4(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, UploadModel speaker$UploadModel0) {
    }

    public static void lambda$PJv-bQr_leO3cMU1ojv50no242I(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Throwable throwable0) {
        fpvRealTimeVoiceWidget0.Lllll(throwable0);
    }

    public static void lambda$UDVbvbJwyzRD7-Ro-iX8t-qzkaA(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static void lambda$VsJWOAeCTirKfAzF8QCL5jbUGBs(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Throwable throwable0) {
    }

    public static void lambda$XSmCfo3O5EHqXjaZcYuMfj-9A7g(Boolean boolean0) {
    }

    public static void lambda$XfkVY8FEiT0INAbiwM3yykSmKhs(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$_otUIiLGyj980fht36SAMon6ZmY(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static ObservableSource lambda$a2lc7F5XgUy1aJSiBrUJivfkPDw(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, Boolean boolean0) {
    }

    public static void lambda$c2kE-fSCoU2oYdquDBtCzScceAA(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, SpeakerState speakerState0) {
        fpvRealTimeVoiceWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(speakerState0);
    }

    public static void lambda$lmLvYJ9JcPd6v6EI_Xbibz3Qdso(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, int v, ObservableEmitter observableEmitter0) {
    }

    public Observable nw(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton$OnRecordListener
    public void onCancel() {
    }

    public void onClickRecorderButton(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventClickRecorderButton(SimpleEvent simpleEvent0) {
    }

    private void qF(int v) {
    }

    public void setRecordStateListener(RecordStateListener fpvRealTimeVoiceWidget$RecordStateListener0) {
    }
}

