package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.utils.UnitUtils.UnitType;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.model.LocationCoordinate2D;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HSIMarkerLayer implements HSILayer {
    static class BearingDistance {
        private static final float aFv;
        private float fqh;
        private float fqi;
        private float mDistance;

        private BearingDistance() {
        }

        BearingDistance(com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIMarkerLayer.1 hSIMarkerLayer$10) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0) {
            return hSIMarkerLayer$BearingDistance0.mDistance;
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0, float f) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0, float f) {
            hSIMarkerLayer$BearingDistance0.mDistance = f;
            return f;
        }

        boolean bjh() {
        }
    }

    @interface IndicatorAlign {
    }

    private CompositeDisposable cCd;
    private final BehaviorSubject dcv;
    private final DJIKey dyZ;
    private LocationCoordinate3D fhh;
    private static final Path foe;
    private final DJIKey fpA;
    private final Bitmap fpB;
    private final int fpC;
    private final int fpD;
    private final Bitmap fpE;
    private final int fpF;
    private final int fpG;
    private final int fpH;
    private final int fpI;
    private final int fpJ;
    private final int fpK;
    private final int fpL;
    private final int fpM;
    private final Bitmap fpN;
    private final int fpO;
    private final int fpP;
    private final Bitmap fpQ;
    private final int fpR;
    private final int fpS;
    private final Bitmap fpT;
    private final int fpU;
    private final int fpV;
    private final int fpW;
    private final int fpX;
    private LocationCoordinate2D fpY;
    private BearingDistance fpZ;
    private static final Path fpw;
    private HSIContainer fpx;
    private final float[] fpy;
    private static final BearingDistance fpz;
    private final List fqa;
    private BearingDistance fqb;
    private BearingDistance fqc;
    private static final int fqd;
    private static final int fqe;
    private static final int fqf;
    private static final int fqg;

    static {
        HSIMarkerLayer.foe = new Path();
        HSIMarkerLayer.fpw = new Path();
        HSIMarkerLayer.fpz = new BearingDistance(null);
    }

    public HSIMarkerLayer(Context context0, AttributeSet attributeSet0, HSIContainer hSIContract$HSIContainer0) {
        this.fpy = new float[2];
        this.dcv = BehaviorSubject.ekQ();
        this.fqa = new ArrayList();
        this.fpx = hSIContract$HSIContainer0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.HSIView);
        this.fpC = typedArray0.getDimensionPixelSize(13, context0.getResources().getDimensionPixelSize(0x7F0709A4));  // dimen:s_12_dp
        this.fpB = BitmapFactory.decodeResource(context0.getResources(), typedArray0.getResourceId(12, 0x7F0802B1));  // drawable:fpv_pfd_hsi_home_point
        this.fpD = typedArray0.getColor(14, Color.parseColor("#FFCC00"));
        this.fpF = typedArray0.getDimensionPixelSize(40, context0.getResources().getDimensionPixelSize(0x7F0709A4));  // dimen:s_12_dp
        this.fpE = BitmapFactory.decodeResource(context0.getResources(), typedArray0.getResourceId(39, 0x7F0802B5));  // drawable:fpv_pfd_hsi_waypoint
        this.fpG = typedArray0.getColor(41, ContextCompat.Wwwwwwwwwwwwwwwww(context0, 0x7F060058));  // color:blue_highlight
        this.fpO = typedArray0.getDimensionPixelSize(27, context0.getResources().getDimensionPixelSize(0x7F0709A4));  // dimen:s_12_dp
        this.fpN = BitmapFactory.decodeResource(context0.getResources(), typedArray0.getResourceId(26, 0x7F0802B2));  // drawable:fpv_pfd_hsi_pin_point
        this.fpP = typedArray0.getColor(28, Color.parseColor("#99FFAA"));
        this.fpU = typedArray0.getDimensionPixelSize(37, context0.getResources().getDimensionPixelSize(0x7F0709A4));  // dimen:s_12_dp
        this.fpT = BitmapFactory.decodeResource(context0.getResources(), typedArray0.getResourceId(36, 0x7F0802B4));  // drawable:fpv_pfd_hsi_smart_track_point
        this.fpV = typedArray0.getColor(38, Color.parseColor("#99FFAA"));
        this.fpR = typedArray0.getDimensionPixelSize(34, context0.getResources().getDimensionPixelSize(0x7F0709A4));  // dimen:s_12_dp
        this.fpQ = BitmapFactory.decodeResource(context0.getResources(), typedArray0.getResourceId(33, 0x7F0802B3));  // drawable:fpv_pfd_hsi_rng_point
        this.fpS = typedArray0.getColor(35, context0.getResources().getColor(0x7F0602AA));  // color:pfd_barrier_color
        this.fpX = typedArray0.getDimensionPixelSize(21, 0);
        this.fpW = typedArray0.getDimensionPixelSize(22, 0);
        this.fpH = typedArray0.getDimensionPixelSize(19, context0.getResources().getDimensionPixelSize(0x7F07039E));  // dimen:dic_text_size_14sp
        this.fpJ = typedArray0.getDimensionPixelSize(20, context0.getResources().getDimensionPixelSize(0x7F070A4A));  // dimen:s_27_dp
        this.fpI = typedArray0.getDimensionPixelSize(16, context0.getResources().getDimensionPixelSize(0x7F070A1E));  // dimen:s_23_dp
        this.fpM = typedArray0.getDimensionPixelSize(17, context0.getResources().getDimensionPixelSize(0x7F0709F2));  // dimen:s_1_dp
        this.fpK = typedArray0.getColor(18, Color.parseColor("#3399FFAA"));
        this.fpL = typedArray0.getColor(15, Color.parseColor("#33000000"));
        typedArray0.recycle();
        this.dyZ = FlightControllerKey.create("AircraftLocation");
        this.fpA = FlightControllerKey.create("HomeLocation");
    }

    private String Mmm(float f) {
        if(!UnitUtils.bOS()) {
            return String.format(Locale.getDefault(), "%.0f%s", UnitUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, UnitType.IMPERIAL), "ft");
        }
        return f > 1000.0f ? String.format(Locale.getDefault(), "%.01f%s", ((float)(f / 1000.0f)), "km") : String.format(Locale.getDefault(), "%.0f%s", f, "m");
    }

    private BearingDistance Wwwwwwwwwwwww(double f, double f1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private BearingDistance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, Location3D location3D0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0) throws Exception {
    }

    private BearingDistance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, Location3D location3D0) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, int v3, int v4, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, Bitmap bitmap0, int v3, int v4, int v5, int v6, BearingDistance hSIMarkerLayer$BearingDistance0, int v7, int v8, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Bitmap bitmap0, int v, int v1, float f, float f1, Paint paint0) {
        int v2 = paint0.getFlags();
        paint0.setFlags(v2 | 2);
        canvas0.save();
        canvas0.translate(f - ((float)v) / 2.0f, f1 - ((float)v1) / 2.0f);
        int v3 = bitmap0.getWidth();
        int v4 = bitmap0.getHeight();
        HSIView.cnk.set(0, 0, v3, v4);
        HSIView.fqR.set(0, 0, v, v1);
        canvas0.drawBitmap(bitmap0, HSIView.cnk, HSIView.fqR, paint0);
        canvas0.restore();
        paint0.setFlags(v2);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Bitmap bitmap0, int v, int v1, int v2, int v3, BearingDistance hSIMarkerLayer$BearingDistance0, int v4, int v5, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v, BearingDistance hSIMarkerLayer$BearingDistance0, Bitmap bitmap0, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BearingDistance hSIMarkerLayer$BearingDistance0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
        paint0.setStyle(Paint.Style.FILL);
        paint0.setColor(-1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
    }

    private boolean bjr() {
    }

    private LocationCoordinate2D bjs() {
        List list0 = PilotWaypointMissionOperator.getInstance().getPointList();
        if(list0.size() > 0) {
            Location3D location3D0 = (Location3D)list0.get(0);
            return new LocationCoordinate2D(location3D0.latitude, location3D0.longitude);
        }
        return null;
    }

    public static BearingDistance lambda$Wcz44kRAkEgVBoZ7QlHfeSDGCDY(HSIMarkerLayer hSIMarkerLayer0, LocationCoordinate3D locationCoordinate3D0, Location3D location3D0) {
    }

    public static void lambda$idCCuy_syAHTR4-1k4giXohTDt4(HSIMarkerLayer hSIMarkerLayer0, List list0) {
    }

    public static List lambda$jKMivqpD1oRI5sDwDhJJJWffSvk(HSIMarkerLayer hSIMarkerLayer0, LocationCoordinate3D locationCoordinate3D0, List list0) {
    }

    public static void lambda$kUqU658bLGijxAJIJY4YhJNyUls(HSIMarkerLayer hSIMarkerLayer0, BearingDistance hSIMarkerLayer$BearingDistance0) {
        hSIMarkerLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hSIMarkerLayer$BearingDistance0);
    }

    public static BearingDistance lambda$t55tEEv2ABWnOOVwordlF4z7GKg(HSIMarkerLayer hSIMarkerLayer0, LocationCoordinate3D locationCoordinate3D0, Location3D location3D0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void onStop() {
    }

    private void t(List list0) throws Exception {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIMarkerLayer.1 {
    }

}

