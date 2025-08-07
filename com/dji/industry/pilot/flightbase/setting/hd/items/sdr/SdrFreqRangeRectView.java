package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.airlink.SDRHdOffsetParams;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SdrFreqRangeRectView extends RelativeLayout implements View.OnTouchListener, KeyView {
    public interface OnRangeChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, float arg3, float arg4, boolean arg5);

        void hD(String arg1);
    }

    private KeyPresenter drg;
    private Model dvD;
    private DJIKey eaF;
    private DJIKey eaG;
    private DJIKey ebA;
    private DJIKey ebB;
    private DJIKey ebC;
    private DJIKey ebD;
    private float ebE;
    private float ebF;
    private float ebG;
    private float ebH;
    private Handler ebI;
    private CompositeDisposable ebJ;
    private OcuSyncBandwidth ebK;
    private Integer[] ebL;
    private SDRHdOffsetParams ebM;
    private ImageView ebe;
    private ImageView ebf;
    private ProgressBar ebg;
    private float ebh;
    private int ebi;
    private float ebj;
    private int ebk;
    private float ebl;
    private Integer ebm;
    private float ebn;
    private float ebo;
    private float ebp;
    private float ebq;
    private int ebr;
    private OcuSyncFrequencyBand ebs;
    private ChannelSelectionMode ebt;
    private FrequencyInterference[] ebu;
    private OnRangeChangedListener ebv;
    private Drawable ebw;
    private Drawable ebx;
    private DJIKey eby;
    private DJIKey ebz;
    private float mAlpha;
    private boolean mIsDragging;

    public SdrFreqRangeRectView(Context context0, AttributeSet attributeSet0) {
    }

    private static void Illl(Throwable throwable0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkk(float f, float f1) {
        if(this.ebG == f && this.ebH == f1) {
            return;
        }
        this.ebG = f;
        this.ebH = f1;
        this.setX(f);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
        viewGroup$LayoutParams0.width = (int)(f1 - f);
        this.setLayoutParams(viewGroup$LayoutParams0);
        this.aGI();
    }

    private static void Ll(Boolean boolean0) throws Exception {
    }

    public SdrFreqRangeRectView Uu(float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, boolean z) {
    }

    static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrFreqRangeRectView sdrFreqRangeRectView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, boolean z) {
        this.ebI.removeCallbacksAndMessages(null);
        if(this.ebE != -1.0f && Math.abs(f - this.ebE) > 5.0f && (((this.ebF == -1.0f)) || Math.abs(f - this.ebF) > 5.0f)) {
            this.ebF = f;
            this.ebI.postDelayed(new -..Lambda.SdrFreqRangeRectView.FFEvG4Tb5nNm05PwKAqKLl8l-q0(this, f, f1, f2, f3, z), 1000L);
            return;
        }
        this.ebE = f;
        OnRangeChangedListener sdrFreqRangeRectView$OnRangeChangedListener0 = this.ebv;
        if(sdrFreqRangeRectView$OnRangeChangedListener0 != null) {
            sdrFreqRangeRectView$OnRangeChangedListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, f3, z);
        }
        if(!this.mIsDragging) {
            this.Kkkkkkkkkkkkkkkkk(f2, f3);
        }
    }

    private float Xxxxxxxxx(float f) {
    }

    private void Xxxxxxxxxx(float f) {
        Integer[] arr_integer = this.ebL;
        if(arr_integer == null) {
            return;
        }
        if((f < ((float)(((int)arr_integer[0]))))) {
            this.ebJ.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eby, this.ebL[0]).subscribe());
            return;
        }
        if((f > ((float)(((int)this.ebL[1]))))) {
            this.ebJ.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eby, this.ebL[1]).subscribe());
        }
    }

    private void Xxxxxxxxxxx(float f) {
    }

    private void aGF() {
    }

    public void aGG() {
    }

    private void aGH() {
        if(this.ebs == OcuSyncFrequencyBand.FREQUENCY_BAND_5_DOT_8_GHZ) {
            this.ebo = (float)(((int)this.ebm));
        }
        else if(this.ebs == OcuSyncFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ) {
            this.ebp = (float)(((int)this.ebm));
            this.ebJ.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eby, Float.valueOf(this.ebo)).subscribe());
        }
        this.aGJ();
    }

    private void aGI() {
    }

    private void aGJ() {
        this.aGL();
        this.aGK();
        this.aGN();
    }

    private void aGK() {
        if(this.ebm != null && ((int)this.ebm) != 0x7FFFFFFF) {
            if(this.ebl == 3.402823E+38f) {
                return;
            }
            if(this.mIsDragging) {
                return;
            }
            Log.i(this.getClass().getSimpleName(), "convertIndex: " + this.ebm);
            this.ebq = (((float)(((int)this.ebm))) - this.ebj) * this.ebl;
            float f = this.getAlpha();
            float f1 = this.mAlpha;
            if(f != f1) {
                super.setAlpha(f1);
            }
            this.aGM();
        }
    }

    private void aGL() {
    }

    private void aGM() {
    }

    private void aGN() {

        class com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqRangeRectView.1 implements Runnable {
            final SdrFreqRangeRectView ebN;

            com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqRangeRectView.1() {
                SdrFreqRangeRectView.this = sdrFreqRangeRectView0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void asD() {
    }

    private void eP(boolean z) {
    }

    public static void lambda$FFEvG4Tb5nNm05PwKAqKLl8l-q0(SdrFreqRangeRectView sdrFreqRangeRectView0, float f, float f1, float f2, float f3, boolean z) {
    }

    public static void lambda$GuUDIQNjj75d4vgAy8YU4BbIgpI(Throwable throwable0) {
    }

    public static void lambda$TyfamAFItNudEkM6uyztWbQVJdo(Boolean boolean0) {
    }

    public SdrFreqRangeRectView oL(int v) {
    }

    public SdrFreqRangeRectView oM(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        this.ebJ.dispose();
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        this.ebe = (ImageView)this.findViewById(0x7F0A0C2C);  // id:sdr_snr_freq_range_center_down
        this.ebf = (ImageView)this.findViewById(0x7F0A0C2D);  // id:sdr_snr_freq_range_center_up
        this.ebg = (ProgressBar)this.findViewById(0x7F0A0C2F);  // id:sdr_snr_freq_rect_pgb
        this.ebw = this.getResources().getDrawable(0x7F0802D2);  // drawable:freq_range_rect
        this.ebx = this.getResources().getDrawable(0x7F0802D3);  // drawable:freq_range_rect_hover
        this.setOnTouchListener(this);
        this.mAlpha = this.getAlpha();
        super.setAlpha(0.0f);
        this.aGJ();
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    @Override  // android.view.View
    public void setAlpha(float f) {
    }

    public void setOnRangeChangedListener(OnRangeChangedListener sdrFreqRangeRectView$OnRangeChangedListener0) {
        this.ebv = sdrFreqRangeRectView$OnRangeChangedListener0;
    }

    public void setParentInterceptTouchEvent(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

