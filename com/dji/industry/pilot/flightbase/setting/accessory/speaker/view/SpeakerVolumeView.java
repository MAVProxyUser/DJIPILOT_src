package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SpeakerVolumeView extends FrameLayout implements SeekBar.OnSeekBarChangeListener, KeyView {
    private DJIKey dNl;
    private int dNm;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;
    private float mRatio;
    SeekBar mValueSeekBar;
    TextView mValueTv;

    public SpeakerVolumeView(Context context0) {
    }

    public SpeakerVolumeView(Context context0, AttributeSet attributeSet0) {
    }

    public SpeakerVolumeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SpeakerVolumeView(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.mRatio = 0.7f;
        this.init(context0);
    }

    private void Kkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Kkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void O000000000(Boolean boolean0) throws Exception {
        this.updateWidget(this.dNl, Integer.valueOf(this.dNm));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void asD() {
    }

    private void init(Context context0) {
    }

    public static void lambda$Ecl-IMWziAA5c4T5lokk3Ix27B4(SpeakerVolumeView speakerVolumeView0, Throwable throwable0) {
    }

    public static void lambda$Uicjlul-FQxucEdwYxyMM6r_Cio(SpeakerVolumeView speakerVolumeView0, Throwable throwable0) {
    }

    public static void lambda$sz5vzbx_uM46al7tHJvzUJKIee8(SpeakerVolumeView speakerVolumeView0, int v, Boolean boolean0) {
    }

    public static void lambda$wOmO7UYbYAWQQaRGpsYA4p7Yu7o(SpeakerVolumeView speakerVolumeView0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar0) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

