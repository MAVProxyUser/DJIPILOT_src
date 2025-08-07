package dji.ui.widget.dashboard;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.MobileGPSLocationUtil;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.compass.DULGimbalYawView;
import dji.ui.internal.compass.DULVisualCompassView;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.DJISDKModel;

public class CompassWidget extends DULFrameLayoutWidget implements SensorEventListener {
    private static final String TAG;
    private long cLS;
    private static final float cnj;
    private double jFu;
    private double jFv;
    private static final int lPJ;
    private BaseWidgetAppearances msQ;
    private DULGimbalYawView nbA;
    private float nbB;
    private Display nbC;
    private static final int nbD;
    private static final int nbE;
    private int nbF;
    private float nbG;
    private float nbH;
    private float nbI;
    private float nbJ;
    private DJIKey nbK;
    private DJIKey nbL;
    private DJIKey nbM;
    private DJIKey nbN;
    private DJIKey nbO;
    private DJIKey nbP;
    private DJIKey nbQ;
    private DJIKey nbR;
    private DJIKey nbS;
    private ImageView nbT;
    private Sensor nbU;
    private ImageView nbV;
    private float nbW;
    private float nbX;
    private ImageView nbY;
    private float nbZ;
    private static final int nbi;
    private float nbj;
    private float nbk;
    private float nbl;
    private float nbm;
    private double nbn;
    private double nbo;
    private double nbp;
    private double nbq;
    private SensorManager nbr;
    private static final int nbs;
    private ImageView nbt;
    private ImageView nbu;
    private ImageView nbv;
    private ImageView nbw;
    private ImageView nbx;
    private ProgressBar nby;
    private DULVisualCompassView nbz;
    private MobileGPSLocationUtil nca;
    private boolean ncb;
    private static final int ncc;
    private int ncd;
    private int nce;
    private int ncf;
    private int ncg;
    private int nch;
    private LocationCoordinate2D nci;
    private float[] ncj;
    private float nck;
    private float[] values;

    public CompassWidget(Context context0) {
    }

    public CompassWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CompassWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void OO000000(float f, float f1) {
    }

    private void VE(int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
        return compassWidget0.nbV;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
        compassWidget0.edO();
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0, double f) {
        compassWidget0.nbo = f;
        return f;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0, double f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassWidget compassWidget0) {
        compassWidget0.edR();
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ayC() {
    }

    private float dI(float f) {
    }

    private int dJ(float f) {
    }

    private void dK(float f) {
    }

    private void dL(float f) {
    }

    private void dM(float f) {
    }

    private void edI() {
        dji.ui.widget.dashboard.CompassWidget.1 compassWidget$10 = new LocationListener() {
            final CompassWidget ncl;

            @Override  // android.location.LocationListener
            public void onLocationChanged(Location location0) {

                class dji.ui.widget.dashboard.CompassWidget.1.1 implements Action1 {
                    final dji.ui.widget.dashboard.CompassWidget.1 ncm;

                    dji.ui.widget.dashboard.CompassWidget.1.1(dji.ui.widget.dashboard.CompassWidget.1 compassWidget$10) {
                    }

                    public void call(Boolean boolean0) {
                        CompassWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ncm.ncl);
                        CompassWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ncm.ncl);
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                        this.call(((Boolean)object0));
                    }
                }

            }

            @Override  // android.location.LocationListener
            public void onProviderDisabled(String s) {
            }

            @Override  // android.location.LocationListener
            public void onProviderEnabled(String s) {
            }

            @Override  // android.location.LocationListener
            public void onStatusChanged(String s, int v, Bundle bundle0) {
            }
        };
        this.nca = new MobileGPSLocationUtil(this.context, compassWidget$10);
    }

    private void edJ() {
    }

    private void edK() {

        class dji.ui.widget.dashboard.CompassWidget.3 implements Runnable {
            final CompassWidget ncl;
            final float ncn;
            final float nco;

            dji.ui.widget.dashboard.CompassWidget.3(CompassWidget compassWidget0, float f, float f1) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void edL() {
    }

    private void edM() {
    }

    private void edN() {
    }

    private void edO() {
    }

    private void edP() {
    }

    private void edQ() {
    }

    private void edR() {
    }

    private int getDisplayRotation() {
    }

    private float getMaxDistance() {
    }

    private static void getRotationMatrixFromVector(float[] arr_f, float[] arr_f1) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    private void initState() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.edL();
        this.nbW = ((float)this.nbV.getWidth()) / 2.0f;
        this.nbX = ((float)this.nbY.getWidth()) / 2.0f;
        this.nbZ = ((float)this.getWidth()) - ((float)this.nbY.getWidth());
    }

    @Override  // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent0) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {

        class dji.ui.widget.dashboard.CompassWidget.2 implements Runnable {
            final CompassWidget ncl;

            dji.ui.widget.dashboard.CompassWidget.2(CompassWidget compassWidget0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void setKeyIndex(int v) {
        if(this.keyIndex != v) {
            super.setKeyIndex(v);
            DJISDKModel.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.ajs();
            this.dXW();
        }
    }

    private void unregisterListener() {
    }
}

