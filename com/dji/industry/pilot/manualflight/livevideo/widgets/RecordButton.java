package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pandora.audio.AACRecorder;
import com.dji.industry.pandora.audio.AndroidMediaRecorder;
import com.dji.industry.pandora.audio.AudioRecorder;
import com.dji.industry.pandora.audio.AudioRecorderOptions.Builder;
import com.dji.industry.pandora.audio.AudioRecorderOptions;
import com.dji.industry.pandora.audio.BaseAudioDataGenerator.OnDataListener;
import com.dji.industry.pandora.audio.BaseAudioDataGenerator;
import com.dji.industry.pandora.audio.PCMRecorder;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.TimeUnit;

public class RecordButton extends AppCompatImageButton {
    public interface OnRecordListener {
        void Kkkkkk(File arg1);

        void Uuuuuu(float arg1);

        void Wwwww(byte[] arg1);

        void aAL();

        void onCancel();
    }

    public static enum RecorderType {
        AndroidMediaRecorder,
        AACRecorder,
        PCMRecorder;

    }

    private int cgI;
    private float ffA;
    private Drawable ffB;
    private Drawable ffC;
    private Disposable ffD;
    private OnRecordListener ffE;
    private String ffF;
    private RecorderType ffG;
    private AudioRecorder ffH;
    private Paint ffv;
    private int ffw;
    private int ffx;
    private RectF ffy;
    private float ffz;

    public RecordButton(Context context0) {
        this(context0, null);
    }

    public RecordButton(Context context0, AttributeSet attributeSet0) {
    }

    public RecordButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllllllllllllll(Long long0) throws Exception {
    }

    static OnRecordListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecordButton recordButton0) {
    }

    public void aPX() {
        AudioRecorder audioRecorder0 = this.ffH;
        if(audioRecorder0 == null) {
            return;
        }
        if(audioRecorder0.isRecording()) {
            return;
        }
        this.ffF = this.getSavePath();
        AudioRecorder audioRecorder1 = this.ffH;
        if((audioRecorder1 instanceof BaseAudioDataGenerator)) {
            ((BaseAudioDataGenerator)audioRecorder1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnDataListener() {
                final RecordButton ffI;

                @Override  // com.dji.industry.pandora.audio.BaseAudioDataGenerator$OnDataListener
                public void GU() {
                }

                @Override  // com.dji.industry.pandora.audio.BaseAudioDataGenerator$OnDataListener
                public void Wwwww(byte[] arr_b) {
                }
            });
        }
        this.ffH.setOutputFile(this.ffF);
        this.ffH.prepare();
        if(!this.ffH.start()) {
            return;
        }
        this.setImageDrawable(this.ffC);
        this.ffA = 0.0f;
        this.ffD = Observable.interval(100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.ekK()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.RecordButton._ZoTWhXJ5UfOa-V7W1Tf0hGbUg0(this));
        OnRecordListener recordButton$OnRecordListener0 = this.ffE;
        if(recordButton$OnRecordListener0 != null) {
            recordButton$OnRecordListener0.aAL();
        }
    }

    public void bcs() {
    }

    public void bhf() {
    }

    public float getMaxRecordSecond() {
        return this.ffz;
    }

    public OnRecordListener getOnRecordListener() {
    }

    public float getRecordSecond() {
    }

    public RecorderType getRecorderType() {
    }

    private String getSavePath() {
    }

    public boolean isRecording() {
    }

    public static void lambda$_ZoTWhXJ5UfOa-V7W1Tf0hGbUg0(RecordButton recordButton0, Long long0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RxBus.aWN().register(this);
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDraw(Canvas canvas0) {
    }

    public void onEventCancelRecord(RecordButton recordButton0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setMaxRecordSecond(float f) {
    }

    public void setOnRecordListener(OnRecordListener recordButton$OnRecordListener0) {
        this.ffE = recordButton$OnRecordListener0;
    }

    public void setRecorderType(RecorderType recordButton$RecorderType0) {
        if(this.ffG != recordButton$RecorderType0) {
            this.ffG = recordButton$RecorderType0;
            AudioRecorderOptions audioRecorderOptions0 = new Builder().fn(44100).fo(16000).fp(1).PQ();
            switch(this.ffG) {
                case AndroidMediaRecorder: {
                    this.ffH = new AndroidMediaRecorder(audioRecorderOptions0);
                    return;
                }
                case AACRecorder: {
                    this.ffH = new AACRecorder(audioRecorderOptions0);
                    return;
                }
                case PCMRecorder: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.ffH = new PCMRecorder(audioRecorderOptions0);
            return;
        }
    }
}

