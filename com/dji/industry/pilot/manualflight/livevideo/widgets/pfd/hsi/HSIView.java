package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.GimbalKey;
import dji.keysdk.RadarKey;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

public class HSIView extends View implements KeyView, HSIContainer {
    static final class ObservableSource implements ObservableOnSubscribe {
        private final WeakReference frG;

        public ObservableSource(HSIView hSIView0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HSIView hSIView0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, float f, float f1, float f2, float f3, float f4, float f5) {
        }

        public static void lambda$8Z0onlq3yhYMOFxoUOaMChhDKtc(HSIView hSIView0) {
        }

        public static void lambda$vBbUQHvM5qMw78T-Pj97a8jc4KM(ObservableEmitter observableEmitter0, float f, float f1, float f2, float f3, float f4, float f5) {
        }

        @Override  // io.reactivex.ObservableOnSubscribe
        public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
        }
    }

    interface OnAircraftAttitudeChangeListener {
        void onAttitudeChanged(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6);
    }

    public static final Rect cnk;
    private Disposable csu;
    private final DJIKey dEs;
    private final DJIKey dEt;
    private final DJIKey dEu;
    private final DJIKey dEv;
    private final DJIKey dEw;
    private boolean drZ;
    private final DJIKey dsi;
    private final KeyPresenter dtQ;
    private final DJIKey dyR;
    private float dyw;
    private float eZW;
    private float eZX;
    private float eZY;
    private float fna;
    private float fnb;
    private static final int foR;
    private static final int foS;
    public static final Rect fqR;
    public static final int fqS;
    private static final int fqT;
    private float fqU;
    private boolean fqV;
    private boolean fqW;
    private boolean fqX;
    private float fqY;
    private float fqZ;
    public static final Path fr;
    private final DJIKey frA;
    private final DJIKey frB;
    private final DJIKey frC;
    private final HSILayer frD;
    private final HSILayer frE;
    private OnAircraftAttitudeChangeListener frF;
    private float fra;
    private boolean frb;
    private float frd;
    private float fre;
    private final int frf;
    private final int frg;
    private final int frh;
    private final int fri;
    private final int frj;
    private final int frk;
    private final int frl;
    private final int frm;
    private final int frn;
    private final int fro;
    private final int frp;
    private final int frq;
    private final Bitmap frr;
    private final Bitmap frs;
    private final Bitmap frt;
    private final Bitmap fru;
    private final GradientDrawable frv;
    private final DJIKey frw;
    private final DJIKey frx;
    private final DJIKey fry;
    private final DJIKey frz;
    private final Handler.Callback mCallback;
    private Handler mHandler;
    private final Paint mPaint;

    static {
        HSIView.cnk = new Rect();
        HSIView.fqR = new Rect();
        HSIView.fr = new Path();
    }

    public HSIView(Context context0) {
        this(context0, null);
    }

    public HSIView(Context context0, AttributeSet attributeSet0) {
    }

    public HSIView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mCallback = new -..Lambda.HSIView.ot9D2rQzgZucRHVKqhR2DVDPnnk(this);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.HSIView);
        this.frq = typedArray0.getDimensionPixelSize(4, this.getResources().getDimensionPixelSize(0x7F070A61));  // dimen:s_2_dp
        this.frh = typedArray0.getDimensionPixelSize(2, this.getResources().getDimensionPixelSize(0x7F07098E));  // dimen:s_10_dp
        this.frf = typedArray0.getDimensionPixelSize(10, this.getResources().getDimensionPixelSize(0x7F070ABE));  // dimen:s_5_dp
        this.frg = typedArray0.getDimensionPixelSize(9, this.getResources().getDimensionPixelSize(0x7F07098E));  // dimen:s_10_dp
        this.frj = typedArray0.getDimensionPixelSize(8, this.getResources().getDimensionPixelSize(0x7F070AFC));  // dimen:s_7_dp
        this.frk = typedArray0.getDimensionPixelSize(6, this.getResources().getDimensionPixelSize(0x7F070A80));  // dimen:s_3_dp
        this.fri = typedArray0.getDimensionPixelSize(7, this.getResources().getDimensionPixelSize(0x7F07039D));  // dimen:dic_text_size_12sp
        this.frl = typedArray0.getColor(5, this.getResources().getColor(0x7F0602B2));  // color:pfd_main_color
        this.frd = (float)typedArray0.getDimensionPixelSize(0, 0);
        this.fre = (float)typedArray0.getDimensionPixelSize(1, 0);
        this.frp = typedArray0.getDimensionPixelSize(11, this.getResources().getDimensionPixelSize(0x7F0709F2));  // dimen:s_1_dp
        typedArray0.recycle();
        this.frm = this.getResources().getColor(0x7F06013A);  // color:gimbal_mark_1
        this.frn = this.getResources().getColor(0x7F06013B);  // color:gimbal_mark_2
        this.fro = this.getResources().getColor(0x7F06013C);  // color:gimbal_mark_3
        this.mPaint = new Paint(5);
        float f = (float)this.getResources().getDimensionPixelSize(0x7F0709F2);  // dimen:s_1_dp
        this.mPaint.setStrokeWidth(f);
        this.frr = BitmapFactory.decodeResource(this.getResources(), 0x7F0801EC);  // drawable:compass
        this.frs = BitmapFactory.decodeResource(this.getResources(), 0x7F08034A);  // drawable:hsiview_aircraft
        this.frt = BitmapFactory.decodeResource(this.getResources(), 0x7F08034B);  // drawable:hsiview_aircraft_radar_available
        this.fru = BitmapFactory.decodeResource(this.getResources(), 0x7F08034C);  // drawable:hsiview_aircraft_radar_unavailable
        this.frv = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{this.getResources().getColor(0x7F060390), this.getResources().getColor(0x7F060389)});  // color:white_alpha_03
        this.frv.setGradientType(0);
        this.frv.setShape(0);
        float f1 = (float)this.getResources().getDimensionPixelSize(0x7F0709F2);  // dimen:s_1_dp
        this.frv.setCornerRadius(f1);
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dyR = FlightControllerKey.create("AttitudeYaw");
        this.dEs = FlightControllerKey.create("AttitudeRoll");
        this.dEt = FlightControllerKey.create("AttitudePitch");
        this.dEu = FlightControllerKey.create("VelocityX");
        this.dEv = FlightControllerKey.create("VelocityZ");
        this.dEw = FlightControllerKey.create("VelocityY");
        this.frw = GimbalKey.create("Connection", 0);
        this.frx = GimbalKey.create("Connection", 1);
        this.fry = GimbalKey.create("Connection", 2);
        this.frz = GimbalKey.create("YawAngleWithAircraftInDegree", 0);
        this.frA = GimbalKey.create("YawAngleWithAircraftInDegree", 1);
        this.frB = GimbalKey.create("YawAngleWithAircraftInDegree", 2);
        this.dsi = RadarKey.create("Connection");
        this.frC = RadarKey.create("RadarHorizontalObstacleAvoidanceEnabled");
        this.frD = new HSIMarkerLayer(context0, attributeSet0, this);
        this.frE = new HSIPerceptionLayer(context0, attributeSet0, this);
    }

    private int Wwwwwwwww(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public void Wwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
        canvas0.save();
        canvas0.translate(-((float)v) / 2.0f, 0.0f);
        Bitmap bitmap0 = this.frs;
        if(this.drZ) {
            bitmap0 = this.frb ? this.frt : this.fru;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, bitmap0, this.frh, this.frh, ((float)v) / 2.0f, ((float)v) / 2.0f, this.mPaint);
        canvas0.restore();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, float f, float f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, int v, boolean z, float f1, float f2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Bitmap bitmap0, int v, int v1, float f, float f1, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Path path0, Paint paint0, float f, float f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HSIView hSIView0, OnAircraftAttitudeChangeListener hSIView$OnAircraftAttitudeChangeListener0) {
    }

    private static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public void ame() {
    }

    private void bjg() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public int getAircraftSize() {
        return this.frh;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public float getCalibrationAreaWidth() {
        return (float)this.frg;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public float getCompassBitmapOffset() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public float getCurrentDegree() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public float getDegreeIndicatorHeight() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSIContainer
    public int getVisibleDistanceInHsiInMeters() {
    }

    public static void lambda$BAJOnKVk-taHFPQy3pQmMt8b7jU(HSIView hSIView0, float[] arr_f) {
    }

    public static float[] lambda$bE9LOWk9qiShiLlxvTJb4dVGrgU(float[] arr_f) {
    }

    public static boolean lambda$ot9D2rQzgZucRHVKqhR2DVDPnnk(HSIView hSIView0, Message message0) {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    private void setListener(OnAircraftAttitudeChangeListener hSIView$OnAircraftAttitudeChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

