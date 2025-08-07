package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.RectF;
import com.dji.industry.pilot.domain.model.TemperatureAggregation;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.KeepPositionShotData;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.ThermalScreenShotData;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.TempAlertEvent;
import dji.ui.utils.DisplayUtil;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;

public class AreaMeteringView extends FrameLayout implements StaticHoler, KeyView, IScreenShotView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Mode extends Enum {
        public static final enum Mode HeatTracking;
        public static final enum Mode Normal;
        public static final enum Mode Spotlight;
        private static final Mode[] eWU;

        static {
        }

        private Mode(String s, int v) {
        }

        public static Mode valueOf(String s) {
        }

        public static Mode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SpotlightState extends Enum {
        public static final enum SpotlightState Lost;
        public static final enum SpotlightState Tracking;
        private static final SpotlightState[] eWV;

        static {
        }

        private SpotlightState(String s, int v) {
            super(s, v);
        }

        public static SpotlightState valueOf(String s) {
            return (SpotlightState)Enum.valueOf(SpotlightState.class, s);
        }

        public static SpotlightState[] values() {
        }
    }

    private static final int STATE_NONE;
    private static final String TAG;
    private CompositeDisposable cCd;
    private KeyPresenter drg;
    private int dwT;
    private DJIKey dzu;
    private int eWA;
    private int eWB;
    private int eWC;
    private Presenter eWD;
    private DJIKey eWE;
    private float eWF;
    private float eWG;
    private float eWH;
    private float eWI;
    private SpotlightState eWJ;
    private Mode eWK;
    private boolean eWL;
    private int eWM;
    private boolean eWN;
    private Subscription eWO;
    private float eWP;
    private boolean eWQ;
    private Rect eWR;
    public static final int eWn;
    private static final int eWo;
    private static final int eWp;
    private static final int eWq;
    private static final int eWr;
    private static final int eWs;
    private static final int eWt;
    private static final int eWu;
    private int eWv;
    private int eWw;
    private int eWx;
    private RectF eWy;
    private int eWz;
    HeatTrackingView mHeatTrackingView;
    View mHotPointCandidateView;
    ImageView mImgMaxTemp;
    ImageView mImgMinTemp;
    private boolean mIsConnected;
    AreaRoiView mRoiView;
    private int mState;
    private float td;
    private float te;

    public AreaMeteringView(Context context0) {
    }

    public AreaMeteringView(Context context0, AttributeSet attributeSet0) {
    }

    public AreaMeteringView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected float Cccccccc(float f) {
        float f1 = (((float)this.getHeight()) - this.eWG) / 2.0f;
        if((f < f1)) {
            return f1;
        }
        return f > ((float)this.getHeight()) - f1 ? ((float)this.getHeight()) - f1 : f;
    }

    protected float Ccccccccc(float f) {
    }

    public static boolean Kkkkkkkkkkkkkkk(float f, float f1) {
    }

    public void Kkkkkkkkkkkkkkkk(float f, float f1) {
        LogUtil.d(("limitWidth " + f), new Object[0]);
        LogUtil.d(("limitHeight " + f1), new Object[0]);
        if(this.eWF != f) {
            this.eWF = f;
            float f2 = this.eWF;
            this.mRoiView.setMaxLocalX((((float)DisplayUtil.OO00000000(Pandora.getContext())) - f2) / 2.0f + f2);
        }
        if(this.eWG != f1) {
            this.eWG = f1;
            float f3 = this.eWG;
            this.mRoiView.setMaxLocalY((((float)DisplayUtil.Illlllllllllllllll(Pandora.getContext())) - f3) / 2.0f + f3);
        }
    }

    private boolean Wwwwwwww(MotionEvent motionEvent0) {
        float f = (((float)this.getWidth()) - this.eWF) / 2.0f;
        float f1 = (((float)this.getHeight()) - this.eWG) / 2.0f;
        if(motionEvent0.getX() - f >= 0.0f && motionEvent0.getX() <= this.eWF + f && motionEvent0.getY() - f1 >= 0.0f && motionEvent0.getY() <= this.eWG + f1) {
            return false;
        }
        this.mState = 8;
        new SimpleEvent("tag_show_limit_edge_view", this, this.eWD.getCameraIndex().value()).send();
        return true;
    }

    private Rect Wwwwwwwwwwwwwwwwwwwwwwww(android.graphics.RectF rectF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) throws Exception {
        this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0).subscribe();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, f);
        if(this.mState != 0) {
            this.eWN = false;
        }
        this.eWz = 0;
        this.eWA = 0;
        this.eWB = 0;
        this.eWC = 0;
        this.mState = 0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureAggregation temperatureAggregation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureAggregation temperatureAggregation0) {
        int v = this.eWM;
        if(v > 0) {
            this.eWM = v - 1;
        }
        android.graphics.RectF rectF0 = this.mRoiView.getLocalRect();
        rectF0.inset(((float)(-this.eWx)), ((float)(-this.eWx)));
        int v1 = this.getWidth();
        int v2 = this.getHeight();
        int v3 = temperatureAggregation0.aqZ();
        int v4 = temperatureAggregation0.ara();
        if(this.eWz != v3 || this.eWA != v4) {
            this.eWz = v3;
            this.eWA = v4;
            float f = ((float)(v3 * v1)) * 1.0f / 10000.0f;
            float f1 = ((float)(v4 * v2)) * 1.0f / 10000.0f;
            if(this.eWK != Mode.Normal) {
                if(this.eWK != Mode.Spotlight) {
                    this.mImgMinTemp.setVisibility(4);
                }
                else if((rectF0.contains(f, f1)) && this.eWJ == SpotlightState.Tracking) {
                    this.mImgMinTemp.setVisibility(0);
                    this.mImgMinTemp.setX(f - ((float)(this.eWv / 2)));
                    this.mImgMinTemp.setY(f1 - ((float)(this.eWw / 2)));
                }
                else {
                    this.mImgMinTemp.setVisibility(4);
                }
            }
            else if(rectF0.contains(f, f1)) {
                this.mImgMinTemp.setVisibility(0);
                this.mImgMinTemp.setX(f - ((float)(this.eWv / 2)));
                this.mImgMinTemp.setY(f1 - ((float)(this.eWw / 2)));
            }
        }
        int v5 = temperatureAggregation0.arb();
        int v6 = temperatureAggregation0.arc();
        if(this.eWB != v5 || this.eWC != v6) {
            this.eWB = v5;
            this.eWC = v6;
            float f2 = ((float)(v5 * v1)) * 1.0f / 10000.0f;
            float f3 = ((float)(v6 * v2)) * 1.0f / 10000.0f;
            if(this.eWK != Mode.Normal) {
                if(this.eWK == Mode.HeatTracking) {
                    if(rectF0.contains(f2, f3)) {
                        this.mImgMaxTemp.setVisibility(0);
                        this.mImgMaxTemp.setX(f2 - ((float)(this.eWv / 2)));
                        this.mImgMaxTemp.setY(f3 - ((float)(this.eWw / 2)));
                        this.bcB();
                    }
                    this.mRoiView.setVisibility(4);
                    this.hx(true);
                    if(!this.eWL && this.eWM == 0) {
                        this.eWL = true;
                        this.bcz();
                    }
                }
                else if(this.eWK != Mode.Spotlight) {
                    this.mImgMaxTemp.setVisibility(4);
                }
                else if((rectF0.contains(f2, f3)) && this.eWJ == SpotlightState.Tracking) {
                    this.mImgMaxTemp.setVisibility(0);
                    this.mImgMaxTemp.setX(f2 - ((float)(this.eWv / 2)));
                    this.mImgMaxTemp.setY(f3 - ((float)(this.eWw / 2)));
                }
                else {
                    this.mImgMaxTemp.setVisibility(4);
                }
            }
            else if(rectF0.contains(f2, f3)) {
                this.mImgMaxTemp.setVisibility(0);
                this.mImgMaxTemp.setX(f2 - ((float)(this.eWv / 2)));
                this.mImgMaxTemp.setY(f3 - ((float)(this.eWw / 2)));
            }
        }
        if(this.eWK == Mode.Spotlight) {
            if(this.getVisibility() == 0 && (this.mImgMaxTemp.getVisibility() == 0 || this.mImgMinTemp.getVisibility() == 0)) {
                this.hx(true);
            }
            else {
                this.hx(false);
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(temperatureAggregation0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaMeteringView areaMeteringView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
        if(screenShotType0 == ScreenShotType.AREA_METERING) {
            ArrayList arrayList0 = new ArrayList();
            this.getAxisRect();
            arrayList0.add(new ThermalScreenShotData(this.mRoiView, new android.graphics.RectF(this.eWy.left, this.eWy.top, this.eWy.right, this.eWy.bottom)));
            arrayList0.add(new KeepPositionShotData(this.mImgMaxTemp));
            arrayList0.add(new KeepPositionShotData(this.mImgMinTemp));
            singleEmitter0.onSuccess(arrayList0);
            return;
        }
        singleEmitter0.onSuccess(new ArrayList());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempAlertEvent events$TempAlertEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
    }

    private void aP(View view0) {
    }

    private void aQ(View view0) {
    }

    private void asD() {
    }

    public void bcA() {
    }

    private void bcB() {
        float f = ((float)(this.eWB * this.getWidth())) * 1.0f / 10000.0f;
        float f1 = ((float)(this.eWC * this.getHeight())) * 1.0f / 10000.0f;
        this.mHotPointCandidateView.setX(f - ((float)(this.mHotPointCandidateView.getWidth() / 2)));
        this.mHotPointCandidateView.setY(f1 - ((float)(this.mHotPointCandidateView.getHeight() / 2)));
        if(!this.eWR.contains(((int)f), ((int)f1))) {
            this.mHotPointCandidateView.setVisibility(0);
            this.mHotPointCandidateView.setSelected(true);
            return;
        }
        this.mHotPointCandidateView.setVisibility(4);
        this.mHotPointCandidateView.setSelected(false);
    }

    public void bcu() {
        float f = (((float)this.getWidth()) - this.eWF) / 2.0f;
        float f1 = (((float)this.getHeight()) - this.eWG) / 2.0f;
        this.mRoiView.Wwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.eWF + f, this.eWG + f1);
        this.mImgMaxTemp.setVisibility(8);
        this.mImgMinTemp.setVisibility(8);
    }

    public void bcv() {
    }

    private boolean bcw() {
    }

    private void bcx() {
    }

    private void bcy() {
        float f = (float)(this.getWidth() / 2);
        float f1 = (float)(this.getHeight() / 2);
        int v = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 52.0f);
        this.mRoiView.Wwwwwwwwwwwwwwwwwwwwwwwww(f - ((float)v), f1 - ((float)v), f + ((float)v), f1 + ((float)v));
        this.mRoiView.hy(true);
        this.bcx();
    }

    public void bcz() {
        float f = ((float)(this.eWB * this.getWidth())) * 1.0f / 10000.0f;
        float f1 = ((float)(this.eWC * this.getHeight())) * 1.0f / 10000.0f;
        if((f - 120.0f < 0.0f)) {
            f = 120.0f;
        }
        else if((f + 120.0f > ((float)this.getWidth()))) {
            f = (float)(this.getWidth() - 120);
        }
        float f2 = f + ((float)this.getLeft());
        float f3 = f1 + ((float)this.getTop());
        RectF rectF0 = new RectF(f2 - 120.0f, f3 - 120.0f, f2 + 120.0f, f3 + 120.0f);
        RectF rectF1 = this.eWD.Wwwwwwwwwwwwwwwwwwww(rectF0);
        Size size0 = this.eWD.getTextureSize();
        RectF rectF2 = new RectF();
        rectF2.left = rectF1.left * 1.0f / ((float)size0.getWidth());
        rectF2.top = rectF1.top * 1.0f / ((float)size0.getHeight());
        rectF2.right = rectF1.right * 1.0f / ((float)size0.getWidth());
        rectF2.bottom = rectF1.bottom * 1.0f / ((float)size0.getHeight());
        LogUtil.d("eleven", "spotlight center " + rectF2.centerX() + " " + rectF2.centerY());
        this.eWD.Zn().doOnComplete(new -..Lambda.AreaMeteringView.xFbSqSEYGtIi4Sz6Gog0wkglZgw(this, rectF2)).subscribe();
    }

    public RectF getAxisRect() {
        android.graphics.RectF rectF0 = this.mRoiView.getLocalRect();
        int v = this.getWidth();
        int v1 = this.getHeight();
        this.eWy.setEmpty();
        this.eWy.left = rectF0.left / ((float)v);
        this.eWy.top = rectF0.top / ((float)v1);
        this.eWy.right = rectF0.right / ((float)v);
        this.eWy.bottom = rectF0.bottom / ((float)v1);
        LogUtil.d(("Axis " + this.eWy), new Object[0]);
        LogUtil.d(("Axis roiView " + rectF0), new Object[0]);
        return this.eWy;
    }

    public Mode getMode() {
        return this.eWK;
    }

    public void hide() {
    }

    private void hx(boolean z) {
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$CMXnxTEFqgV3BaEVcPyc5aBK9UI(AreaMeteringView areaMeteringView0, View view0) {
    }

    public static void lambda$PpnX-miWmHg-2pfZIRSFeCCboPc(AreaMeteringView areaMeteringView0, TempAlertEvent events$TempAlertEvent0) {
        areaMeteringView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$TempAlertEvent0);
    }

    public static void lambda$PzqLN_C8AoAqBi2M9NwcuOdsf1M(AreaMeteringView areaMeteringView0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$hfesJPk0YC1XOaLYpd8XZDYWL2Y(AreaMeteringView areaMeteringView0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
    }

    public static void lambda$oKumbeKV0K-eSEH3ISZxtOUlEdI(AreaMeteringView areaMeteringView0, View view0) {
        areaMeteringView0.aQ(view0);
    }

    public static void lambda$xFbSqSEYGtIi4Sz6Gog0wkglZgw(AreaMeteringView areaMeteringView0, RectF rectF0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.manualflight.camera.AreaMeteringView.1 implements View.OnClickListener {
            final AreaMeteringView eWS;

            com.dji.industry.pilot.manualflight.camera.AreaMeteringView.1(AreaMeteringView areaMeteringView0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    public void onClickHotPoint(View view0) {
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
        if((this.mIsConnected) && this.eWK == Mode.Normal) {
            switch(motionEvent0.getAction()) {
                case 0: {
                    if(!this.Wwwwwwww(motionEvent0)) {
                        this.td = motionEvent0.getX();
                        this.te = motionEvent0.getY();
                        int v = this.mState;
                        if(v != 0) {
                            if(v == 4) {
                                this.eWH = this.mRoiView.getX();
                                this.eWI = this.mRoiView.getY();
                            }
                        }
                        else if((this.mRoiView.Kkkkkkkkkkkkkkkkkkkkkkkk(this.td, this.te)) && (this.bcw())) {
                            this.mState = 1;
                        }
                        this.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    return true;
                }
                case 2: {
                    break;
                }
                case 1: 
                case 3: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, 0.0f);
                    if(this.mState != 0) {
                        this.eWN = false;
                    }
                    this.eWz = 0;
                    this.eWA = 0;
                    this.eWB = 0;
                    this.eWC = 0;
                    this.mState = 0;
                    return true;
                }
                default: {
                    return true;
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, 0.0f);
            return true;
        }
        return false;
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
        super.onVisibilityChanged(view0, v);
        if(v != 0) {
            this.hx(false);
        }
        else if(view0 != this && this.getVisibility() == 0) {
            this.hx(true);
            return;
        }
    }

    private void resetAll() {
    }

    public void setMode(Mode areaMeteringView$Mode0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.camera.AreaMeteringView.2 {
        static final int[] eWT;

        static {
        }
    }

}

