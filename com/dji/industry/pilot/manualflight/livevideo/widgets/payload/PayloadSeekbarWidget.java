package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.hwangjr.rxbus.RxBus;
import dji.common.payload.PayloadWidget.PayloadWidgetType;
import dji.common.payload.PayloadWidget;
import dji.keysdk.DJIKey;
import dji.publics.widget.DJIVSeekBar.OnVSBChangeListener;
import dji.publics.widget.DJIVSeekBar;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadSeekbarWidget extends FrameLayout implements View.OnClickListener, KeyView, OnVSBChangeListener {
    private int currentValue;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private final int ehl;
    private int ehm;
    private int ehn;
    private int eho;
    private DJIKey fmo;
    private PayloadWidget fmp;
    ImageView mVerticalMinusBtn;
    ImageView mVerticalPlusBtn;
    PayloadVSeekBar mVerticalSeekBar;

    public PayloadSeekbarWidget(Context context0) {
    }

    public PayloadSeekbarWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.ehl = 100;
        this.ehm = 0;
        this.ehn = 100;
        this.eho = 100;
        this.currentValue = 0;
        this.init(context0);
    }

    public PayloadSeekbarWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.ehl = 100;
        this.ehm = 0;
        this.ehn = 100;
        this.eho = 100;
        this.currentValue = 0;
        this.init(context0);
    }

    public PayloadSeekbarWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidget payloadWidget0) {
        if(payloadWidget0 != null && payloadWidget0.getWidgetType() == PayloadWidgetType.RANGE) {
            this.setVisibility(0);
            this.fmp = payloadWidget0;
            this.mVerticalSeekBar.setMax(100);
            this.ehm = 0;
            this.ehn = 100;
            this.eho = this.ehn - this.ehm;
            this.currentValue = payloadWidget0.getWidgetValue();
            this.jr(this.currentValue);
            return;
        }
        this.setVisibility(8);
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, int v, boolean z) {
    }

    private void ajs() {
    }

    private void init(Context context0) {
    }

    private void jr(int v) {
    }

    public static void lambda$ECyUypp4Z4J6udygzjX6fACNCRQ(PayloadSeekbarWidget payloadSeekbarWidget0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$coxhYSNusTVcMNdR4HSLuODmkgc(PayloadSeekbarWidget payloadSeekbarWidget0, int v, Throwable throwable0) {
        payloadSeekbarWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, throwable0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0 == this.mVerticalMinusBtn) {
            this.setProgress(this.mVerticalSeekBar.getProgress() - 1);
            return;
        }
        if(view0 == this.mVerticalPlusBtn) {
            this.setProgress(this.mVerticalSeekBar.getProgress() + 1);
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onPayloadSeekbarEvent(PayloadWidget payloadWidget0) {
    }

    public void onShowPayloadSeekbarEvent(Boolean boolean0) {
    }

    private void setProgress(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

