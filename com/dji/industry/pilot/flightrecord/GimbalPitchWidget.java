package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.gimbal.Attitude;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.midware.data.config.P3.ProductType;
import dji.publics.DJIUI.DJIRelativeLayout;
import dji.publics.widget.DJIVSeekBar.OnVSBChangeListener;
import dji.publics.widget.DJIVSeekBar;
import java.lang.ref.WeakReference;

public class GimbalPitchWidget extends DJIRelativeLayout implements KeyView {
    static final class ViewHandler extends Handler {
        private final WeakReference mOutCls;

        private ViewHandler(GimbalPitchWidget gimbalPitchWidget0) {
        }

        ViewHandler(GimbalPitchWidget gimbalPitchWidget0, com.dji.industry.pilot.flightrecord.GimbalPitchWidget.1 gimbalPitchWidget$10) {
            this(gimbalPitchWidget0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private int LC;
    private Model dFC;
    private DJIKey dLx;
    private KeyPresenter dtQ;
    private int dwT;
    private DJIKey eBO;
    private static final float eBT;
    private static final int eBU;
    private static final int eBV;
    private static final int eBW;
    private static final int eBX;
    private static final long eBY;
    private static final int eBZ;
    private static final int eBx;
    private static final int eBy;
    private static final int eCa;
    private static final int eCb;
    private static final int eCc;
    private static final int eCd;
    private static final int eCe;
    private float eCf;
    private boolean eCg;
    private float eCh;
    private int eCi;
    private ProductType eCj;
    private Attitude eCk;
    ViewHandler eCl;
    DJIVSeekBar mPitchBgSb;
    DJIVSeekBar mPitchSb;
    LinearLayout mPitchValLy;
    TextView mPitchValTv;

    public GimbalPitchWidget(Context context0) {
    }

    public GimbalPitchWidget(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalPitchWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.eCh = 1.401298E-45f;
        this.LC = -1;
        this.eCi = 0;
        this.dwT = -1;
        GimbalPitchWidget.inflate(context0, 0x7F0D010E, this);  // layout:fpv_gimbal_pitch_view
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.GimbalPitchWidget);
        int v1 = typedArray0.getInt(1, 0);
        this.eCg = typedArray0.getBoolean(0, false);
        typedArray0.recycle();
        ButterKnife.bind(this);
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.setKeyIndex(v1);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalPitchWidget gimbalPitchWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalPitchWidget gimbalPitchWidget0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalPitchWidget gimbalPitchWidget0, int v) {
    }

    private void aDN() {
    }

    private void aQw() {
    }

    private void aQx() {
    }

    public int getKeyIndex() {
    }

    public boolean isSimulated() {
    }

    private void n(int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.dtQ.onStop();
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        this.eCf = this.getResources().getDimension(0x7F0703B2);  // dimen:dp_140_in_sw320dp
        this.eCl = new ViewHandler(this, null);
        this.mPitchSb.setEnabled(false);
        this.mPitchSb.setMax(120);
        this.mPitchSb.setProgress(30);
        this.mPitchSb.setOnChangeListener(new OnVSBChangeListener() {
            final GimbalPitchWidget eCm;

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
                GimbalPitchWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eCm, dJIVSeekBar0.getProgress());
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, int v, boolean z) {
            }
        });
        this.mPitchBgSb.setEnabled(false);
        this.mPitchBgSb.setMax(120);
        this.mPitchBgSb.setProgress(30);
    }

    private void pR(int v) {
    }

    private void pS(int v) {
        if(this.LC != v) {
            this.LC = v;
            this.pR(v);
            this.mPitchSb.setProgress(this.LC);
        }
    }

    public void setKeyIndex(int v) {
    }

    private void setMyAlpha(float f) {
        super.setAlpha(f);
    }

    public void setSimulated(boolean z) {
    }

    @Override  // dji.publics.DJIUI.DJIRelativeLayout
    public void show() {
    }

    public void startSendGimbalSpeed(int v) {
    }

    public void stopSendGimbalSpeed(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    public void updateDataForFlightRecord(float f) {
    }

    public void updateEventForFlightRecord(ProductType productType0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(this.isSimulated()) {
            return;
        }
        if(dJIKey0.equals(this.eBO)) {
            if(this.eCk != null && this.eCh != this.eCk.getPitch()) {
                this.eCh = this.eCk.getPitch();
                this.eCl.sendEmptyMessage(0x1001);
                return;
            }
        }
        else if(dJIKey0.equals(this.dLx)) {
            this.mPitchSb.setThumb(this.getResources().getDrawable(0x7F0807DF));  // drawable:seekbar_thumb_white_small
            this.mPitchValLy.setVisibility(8);
            this.mPitchSb.getThumb().mutate().setAlpha(0xFF);
        }
    }
}

