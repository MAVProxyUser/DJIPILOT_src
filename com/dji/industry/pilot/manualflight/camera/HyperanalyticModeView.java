package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SuperResolutionState;
import dji.keysdk.DJIKey;
import dji.ui.utils.DisplayUtil;
import io.reactivex.disposables.CompositeDisposable;

public class HyperanalyticModeView extends FrameLayout implements StaticHoler, KeyView {
    private static final int STATE_NONE;
    private CompositeDisposable cCd;
    private KeyPresenter drg;
    private int dwT;
    private Presenter eWD;
    private float eWF;
    private float eWG;
    private int eWi;
    private int eWj;
    private static final int eWo;
    private static final int eWp;
    private static final int eWr;
    private DJIKey eXJ;
    private FlatCameraMode eXP;
    private DJIKey eXU;
    private RectF eXV;
    private SuperResolutionState eXW;
    private static final int eXX;
    private static final int eXY;
    private RectF eXZ;
    private RectF eYa;
    private boolean eYb;
    private boolean eYc;
    private boolean eYd;
    private boolean eYe;
    private float eYf;
    private float eYg;
    private float eYh;
    private float eYi;
    private Runnable eYj;
    AreaHyperanalyticView mAreaView;
    private boolean mIsConnected;
    private int mState;
    private float td;
    private float te;

    public HyperanalyticModeView(Context context0) {
    }

    public HyperanalyticModeView(Context context0, AttributeSet attributeSet0) {
    }

    public HyperanalyticModeView(Context context0, AttributeSet attributeSet0, int v) {

        class com.dji.industry.pilot.manualflight.camera.HyperanalyticModeView.1 implements Runnable {
            final HyperanalyticModeView eYk;

            com.dji.industry.pilot.manualflight.camera.HyperanalyticModeView.1(HyperanalyticModeView hyperanalyticModeView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private float Ccccccc(float f) {
    }

    protected float Cccccccc(float f) {
        float f1 = ((float)this.getHeight()) - this.mAreaView.getMarginBottom();
        if((f > f1)) {
            return f1;
        }
        float f2 = (((float)this.getHeight()) - this.eWG) / 2.0f;
        if((f < f2)) {
            return f2;
        }
        return f > ((float)this.getHeight()) - f2 ? ((float)this.getHeight()) - f2 : f;
    }

    protected float Ccccccccc(float f) {
    }

    private void Kkkkkk(View view0, int v) {
    }

    public static boolean Kkkkkkkkkkkkkkk(float f, float f1) {
    }

    private void Wwwwwww(MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwww(MotionEvent motionEvent0) {
        if((AndUtil.QQOOOO(this.eYa.left)) && (AndUtil.QQOOOO(this.eYa.top)) && (AndUtil.QQOOOO(this.eYa.right)) && (AndUtil.QQOOOO(this.eYa.bottom))) {
            float f = this.eYa.left - this.getX();
            float f1 = this.eYa.top - this.getY();
            if(motionEvent0.getX() - f >= 0.0f && motionEvent0.getX() <= this.eYa.right - this.eYa.left + f && motionEvent0.getY() - f1 >= 0.0f && motionEvent0.getY() <= this.eYa.bottom - this.eYa.top + f1) {
                return false;
            }
            this.mState = 16;
        }
        return true;
    }

    private RectF Wwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperanalyticModeView hyperanalyticModeView0) {
        hyperanalyticModeView0.bcP();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperanalyticModeView hyperanalyticModeView0) {
    }

    private void aEz() {
    }

    private void asD() {
    }

    private void bcN() {
    }

    public void bcO() {
    }

    private void bcP() {
    }

    private void bcQ() {
        float f = (float)DisplayUtil.OO00000000(this.getContext());
        float f1 = (float)DisplayUtil.Illlllllllllllllll(this.getContext());
        this.mAreaView.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new RectF(f / 5.0f, f1 / 4.0f, 4.0f * (f / 5.0f), 3.0f * (f1 / 4.0f)));
    }

    public void bcR() {
    }

    private void bcS() {
    }

    private void bcT() {
        if(this.eXW != null) {
            RectF rectF0 = this.eXV;
            if(rectF0 != null) {
                this.mAreaView.Wwwwwwwwwwwwwwwwwwwwwwwww(rectF0);
                this.mAreaView.setRowNum(this.eXW.getCaptureRowNum());
                this.mAreaView.setColNum(this.eXW.getCaptureColNum());
                float f = this.getX() > 0.0f ? this.getX() : ((float)((this.getWidth() - this.eWi) / 2));
                this.eYa.left = this.mAreaView.getMarginLeft() + f;
                RectF rectF1 = this.eYa;
                rectF1.top = this.getY() + this.mAreaView.getMarginTop();
                this.eYa.right = f + ((float)this.mAreaView.getTextureWidth()) - this.mAreaView.getMarginRight();
                RectF rectF2 = this.eYa;
                rectF2.bottom = this.getY() + ((float)this.mAreaView.getTextureHeight()) - this.mAreaView.getMarginBottom();
                new SimpleEvent("tag_set_hyperanalytic_limit", this.eYa, this.eWD.getCameraIndex().value()).send();
            }
        }
    }

    public void bcu() {
    }

    private boolean bcw() {
    }

    private void bcx() {
    }

    private void bo(Boolean boolean0) throws Exception {
    }

    public RectF getAxisRect() {
        RectF rectF0 = this.mAreaView.getLocalRect();
        int v = this.getWidth();
        int v1 = this.getHeight();
        this.eXZ.setEmpty();
        this.eXZ.left = this.Ccccccc(rectF0.left / ((float)v));
        this.eXZ.top = this.Ccccccc(rectF0.top / ((float)v1));
        this.eXZ.right = this.Ccccccc(rectF0.right / ((float)v));
        this.eXZ.bottom = this.Ccccccc(rectF0.bottom / ((float)v1));
        return this.eXZ;
    }

    public void hide() {
        CompositeDisposable compositeDisposable0 = this.cCd;
        if(compositeDisposable0 != null) {
            compositeDisposable0.clear();
        }
        this.bcQ();
        this.setVisibility(4);
    }

    public void initView() {
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$J1lFZZqKlR434wXPbtTTxh3qntI(HyperanalyticModeView hyperanalyticModeView0, Boolean boolean0) {
    }

    public static void lambda$JD5UT6Ed4ZDsu1Jgv2LZbx6Cl7Q(HyperanalyticModeView hyperanalyticModeView0) {
        hyperanalyticModeView0.bcT();
    }

    public static void lambda$O43943L7rGdGHldHDSRt0vHvNZI(HyperanalyticModeView hyperanalyticModeView0, View view0, int v) {
    }

    public static void lambda$tfSfMFaKl3qR0i4NLwnnRgC5aVU(HyperanalyticModeView hyperanalyticModeView0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onDroneEvent(DroneEvent droneEvent0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void resetAll() {
    }

    public void s(int v, int v1) {
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    public void show() {
    }

    private void trackMotion(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

