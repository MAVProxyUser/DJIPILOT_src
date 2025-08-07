package com.dji.industry.pilot.manualflight.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.object.Speaker;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerVolumeView;
import io.reactivex.disposables.CompositeDisposable;

public class FpvSpeakerPanel extends ConstraintLayout implements OnTabChangeListener {
    private Speaker cQy;
    AccessoryRepository dMP;
    private boolean eVI;
    private ChangeBounds eVJ;
    TabGroupWidget mBroadcastModeTab;
    private CompositeDisposable mCompositeDisposable;
    TextView mExitBtn;
    FpvRealTimeVoiceWidget mFpvRealTimeVoiceWidget;
    FpvSpeakerVoiceListWidget mFpvSpeakerVoiceListWidget;
    RecyclerView mMemoRecyclerView;
    TextView mNoMemosTv;
    ViewGroup mSpeakerContainer;
    SpeakerVolumeView mSpeakerVolumeView;

    public FpvSpeakerPanel(Context context0) {
    }

    public FpvSpeakerPanel(Context context0, AttributeSet attributeSet0) {
    }

    public FpvSpeakerPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerPanel fpvSpeakerPanel0) {
        return fpvSpeakerPanel0.eVI;
    }

    private static void aa(View view0) {
        new SimpleEvent("fpv_speaker_widget_show", Boolean.valueOf(false)).send();
    }

    private void atQ() {
    }

    private ConstraintSet hw(boolean z) {
        ConstraintSet constraintSet0 = new ConstraintSet();
        constraintSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        constraintSet0.clear(0x7F0A0E53, 6);  // id:speaker_container
        constraintSet0.clear(0x7F0A0E53, 7);  // id:speaker_container
        if(z) {
            constraintSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A0E53, 6, 0, 6);  // id:speaker_container
            return constraintSet0;
        }
        constraintSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A0E53, 7, 0, 6);  // id:speaker_container
        return constraintSet0;
    }

    private void init(Context context0) {
        FpvSpeakerPanel.inflate(context0, 0x7F0D0236, this);  // layout:panel_fpv_speaker
        ButterKnife.bind(this);
        this.atQ();
        this.mCompositeDisposable = new CompositeDisposable();
        this.mBroadcastModeTab.setOnTabChangeListener(this);
        this.setClickable(true);
        this.setOnClickListener(-..Lambda.FpvSpeakerPanel.yX0EjGP98WHZEheIcRDJ0CDGbfc.INSTANCE);
        this.eVJ = new ChangeBounds();
        this.eVJ.setDuration(0xFAL).setInterpolator(new FastOutSlowInInterpolator()).addListener(new TransitionListenerAdapter() {
            final FpvSpeakerPanel eVW;

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        });
    }

    public static void lambda$yX0EjGP98WHZEheIcRDJ0CDGbfc(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A113E})  // id:widget_speaker_exit_btn
    public void onClickButton(View view0) {
        if(view0 == this.mExitBtn) {
            new SimpleEvent("fpv_speaker_widget_show", Boolean.valueOf(false)).send();
            this.mFpvRealTimeVoiceWidget.bcs();
            this.cQy.Zu().subscribe();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventShowSpeakerPanel(SimpleEvent simpleEvent0) {
    }

    public void onEventSpeakerRcButton(RCButtonEvent rCButtonEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.TabGroupWidget$OnTabChangeListener
    public void onTabChanged(int v, int v1) {
    }
}

