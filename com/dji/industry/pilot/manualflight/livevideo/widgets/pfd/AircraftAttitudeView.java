package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.flightbase.livevideo.MatrixUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

public class AircraftAttitudeView extends View {
    static final class ViewModel {
        float fnf;
        float fng;
        float fnh;
        float fni;

        private ViewModel() {
        }

        ViewModel(com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AircraftAttitudeView.1 aircraftAttitudeView$10) {
        }

        boolean bjh() {
        }
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    private float dyw;
    private float eZW;
    private float eZX;
    private float eZY;
    private static final int fmL;
    private static final int fmM;
    private static final float[] fmN;
    private static final float fmO;
    private static final float fmP;
    private static final float[] fmQ;
    private static final float fmR;
    private static final float fmS;
    private static final float fmT;
    private static final float fmU;
    private int fmV;
    private int fmW;
    private int fmX;
    private int fmY;
    private final int fmZ;
    private float fna;
    private float fnb;
    private final List fnc;
    private final PublishSubject fnd;
    private ViewModel fne;
    private final Paint mPaint;

    static {
    }

    public AircraftAttitudeView(Context context0) {
    }

    public AircraftAttitudeView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public AircraftAttitudeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void D(int v, int v1) {
    }

    private float[] Illllllllllllllllllll(Long long0) throws Exception {
    }

    private float[][] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) throws Exception {
    }

    private static ViewModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[][] arr2_f) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
        canvas0.drawLine(((float)(this.getWidth() - v)) / 2.0f, ((float)this.getHeight()) / 2.0f, ((float)(this.getWidth() + v)) / 2.0f, ((float)this.getHeight()) / 2.0f, this.mPaint);
        canvas0.drawLine(((float)this.getWidth()) / 2.0f, ((float)(this.getHeight() + v)) / 2.0f, ((float)this.getWidth()) / 2.0f, ((float)(this.getHeight() - v)) / 2.0f, this.mPaint);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel aircraftAttitudeView$ViewModel0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel aircraftAttitudeView$ViewModel0, int v, int v1, float f, float f1, float f2) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel aircraftAttitudeView$ViewModel0, int v, int v1, float f, float f1, float f2, float f3, float f4, float f5) {
        float f9;
        float f8;
        float[] arr_f = MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, f, f2);
        float[] arr_f1 = MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f);
        float[] arr_f2 = {f3, f4, f5};
        if((MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f2, arr_f1)[0] >= 0.0f)) {
            float[] arr_f3 = MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, AircraftAttitudeView.fmQ));
            float[] arr_f4 = MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f2, MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatrixUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(1716.119995f, 1716.119995f, 2028.0f, 1520.0f), arr_f3));
            arr_f4[0] /= arr_f4[2];
            arr_f4[1] /= arr_f4[2];
            float f6 = (arr_f4[0] - 2028.0f) * ((float)v) / 4056.0f;
            float f7 = (arr_f4[1] - 1520.0f) * ((float)v1) / 3040.0f;
            if(f6 >= -((float)v) / 2.0f && f6 <= ((float)v) / 2.0f) {
                f8 = f6;
            }
            else {
                f8 = f6 > ((float)v) / 2.0f ? ((float)v) / 2.0f : Math.max(f6, ((float)(-v)) / 2.0f);
                f7 *= f8 / f6;
            }
            if(f7 >= -((float)v1) / 2.0f && f7 <= ((float)v1) / 2.0f) {
                f9 = f7;
            }
            else {
                f9 = f7 > ((float)v1) / 2.0f ? ((float)v1) / 2.0f : Math.max(f7, ((float)(-v1)) / 2.0f);
                f8 = f8 / f7 * f9;
            }
            aircraftAttitudeView$ViewModel0.fnh = f8;
            aircraftAttitudeView$ViewModel0.fni = f9;
        }
    }

    private static Boolean Xxxxxxx(Throwable throwable0) throws Exception {
    }

    private static ViewModel Xxxxxxxx(Throwable throwable0) throws Exception {
    }

    private void bjg() {
    }

    public static void lambda$20FfN05Y29VuKiPP2RlpdHvfJ_8(AircraftAttitudeView aircraftAttitudeView0, ViewModel aircraftAttitudeView$ViewModel0) {
    }

    public static ViewModel lambda$EO6I9jeVOmjCes-mugMGNZ_oef8(float[] arr_f) {
        return AircraftAttitudeView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f);
    }

    public static Boolean lambda$JD-UxfA4MtRrS0uOJk0HL00dxtc(Throwable throwable0) {
        return AircraftAttitudeView.Xxxxxxx(throwable0);
    }

    public static float[][] lambda$N6CCAm1lu8BfGQu7QlE3L6zBOxY(AircraftAttitudeView aircraftAttitudeView0, float[] arr_f) {
    }

    public static Boolean lambda$d9DyVPwIkZHVILKl70Nc74LOe64(AircraftAttitudeView aircraftAttitudeView0, float[][] arr2_f) {
        return aircraftAttitudeView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr2_f);
    }

    public static ViewModel lambda$k86k9tsyt0RAMjedUZAs_0nspEY(Throwable throwable0) {
    }

    public static float[] lambda$lRLdkLeWkYolHsnTtTqE_dgSwRw(AircraftAttitudeView aircraftAttitudeView0, Long long0) {
        return aircraftAttitudeView0.Illllllllllllllllllll(long0);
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

    public void setPitch(float f) {
    }

    public void setRoll(float f) {
    }

    public void setSpeedX(float f) {
    }

    public void setSpeedY(float f) {
    }

    public void setSpeedZ(float f) {
    }

    public void setYaw(float f) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AircraftAttitudeView.1 {
    }

}

