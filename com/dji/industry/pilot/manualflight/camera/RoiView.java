package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.uikit.layout.DraggableLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.domain.model.PointF;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.utils.UnitUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataCameraGetPushTauParam.MeasuringStatus;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public class RoiView extends DraggableLayout implements StaticHoler, KeyView {
    private static final boolean DEBUG;
    private static final String TAG;
    private KeyPresenter drg;
    private int dwT;
    private int dym;
    private float dzo;
    private DJIKey dzu;
    private Presenter eWD;
    private static final float eYK;
    private static final float eYL;
    private float eYM;
    private float eYN;
    private boolean eYO;
    private int[] eYP;
    private int[] eYQ;
    private int eYR;
    private int eYS;
    private float eYT;
    private PointF eYU;
    private Disposable eYV;
    private Disposable eYW;
    private MeasuringStatus eYX;
    private boolean eYY;
    private boolean eYZ;
    private boolean eZa;
    private TextView epW;
    private CompositeDisposable mCompositeDisposable;
    private ImageView mImgBg;
    private float mTemperature;

    static {
    }

    public RoiView(Context context0) {
    }

    public RoiView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mImgBg = null;
        this.epW = null;
        this.dzo = 0.0f;
        this.eYM = 0.0f;
        this.eYN = 0.0f;
        this.mTemperature = 3.402823E+38f;
        this.eYP = null;
        this.eYQ = null;
        this.eYR = 0;
        this.eYS = 0;
        this.eYT = 0.0f;
        this.eYU = new PointF();
        this.dwT = 0;
        this.eYY = false;
        this.eYZ = false;
        this.eZa = false;
        this.dym = DisplayMode.OTHER.value();
        LayoutInflater.from(context0).inflate(0x7F0D0092, this, true);  // layout:camera_roi_view
    }

    private void Cccccc(float f) {
    }

    private void Kkkkkkkkkkkkkk(float f, float f1) {

        class com.dji.industry.pilot.manualflight.camera.RoiView.4 implements Consumer {
            final RoiView eZb;
            final float eZc;
            final float eZd;

            com.dji.industry.pilot.manualflight.camera.RoiView.4(RoiView roiView0, float f, float f1) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private boolean Kkkkkkkkkkkkkkk(float f, float f1) {
    }

    private void OO0000000(Integer integer0) throws Exception {
    }

    private static void Uuuuuuuuuuu(Throwable throwable0) throws Exception {
    }

    private static void Uuuuuuuuuuuu(Throwable throwable0) throws Exception {
        if(RoiView.DEBUG) {
            LogUtil.saveLog(RoiView.TAG, "getThermalSpotMeteringTargetPoint error=" + throwable0);
        }
    }

    public void Wwwwww(MotionEvent motionEvent0) {
        if(!this.eYZ) {
            return;
        }
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        if(((((float)this.eYP[0]) < f)) && ((f < ((float)this.eYP[1]))) && (((((float)this.eYQ[0]) < f1)) && ((f1 < ((float)this.eYQ[1]))))) {
            Disposable disposable0 = this.eYV;
            if(disposable0 != null) {
                disposable0.dispose();
            }
            float f2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.eYP);
            float f3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, this.eYQ);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, f2, f3);
            this.Kkkkkkkkkkkkkk(f2, f3);
        }
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int[] arr_v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0, int v) {
        roiView0.eYS = v;
        return v;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int[] arr_v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0, int v) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0) {
        return roiView0.mImgBg;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, Throwable throwable0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0, float f) {
        roiView0.Cccccc(f);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0, boolean z, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, float f, float f1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoiView roiView0, boolean z) {
        roiView0.eYZ = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private void asD() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        int v = CommonUtil.getIrLensIndex(this.dwT);
        this.dzu = CameraKey.createLensKey("ThermalMeasuringStatus", this.dwT, v);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dzu);
        this.drg.onStart();
    }

    public void bcX() {
    }

    private void bdc() {
    }

    private void bdd() {
        Disposable disposable0 = this.eYW;
        if(disposable0 != null) {
            disposable0.dispose();
        }
        this.eYW = this.eWD.bdJ().subscribe(new Consumer() {
            final RoiView eZb;

            public void Kkkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
                RoiView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZb, float0.floatValue());
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
    }

    static boolean bde() {
    }

    static String bdf() {
    }

    private void getSpotTargetPoint() {

        class com.dji.industry.pilot.manualflight.camera.RoiView.2 implements Consumer {
            final RoiView eZb;

            com.dji.industry.pilot.manualflight.camera.RoiView.2(RoiView roiView0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void init() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eWD.bdI().subscribe(new Consumer() {
            final RoiView eZb;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }, -..Lambda.RoiView.TLpfybw8PFirEoZobYN0xcWAbh4.INSTANCE));
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$3MvmucnRAsMSBot5FnaBhDCaI34(float f, float f1, Throwable throwable0) {
        RoiView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, throwable0);
    }

    public static void lambda$3xcKfI-XLuyA9pxgT3SuD1GlPTQ(Throwable throwable0) {
    }

    public static void lambda$9BTfHuvFSQ4RG1NEiGe2ihUpprA(RoiView roiView0, Integer integer0) {
        roiView0.OO0000000(integer0);
    }

    public static void lambda$TLpfybw8PFirEoZobYN0xcWAbh4(Throwable throwable0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.bcX();
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        Disposable disposable0 = this.eYW;
        if(disposable0 != null) {
            disposable0.dispose();
        }
        Disposable disposable1 = this.eYV;
        if(disposable1 != null) {
            disposable1.dispose();
        }
        this.drg = null;
        super.onDetachedFromWindow();
    }

    @Subscribe(tags = {@Tag("tag_temp_calibration_value")}, thread = EventThread.MAIN_THREAD)
    public void onEventTempCalibration(Float float0) {
        if(this.eWD.bdE()) {
            this.dzo = (float)float0;
            this.epW.setText(UnitUtils.am(this.mTemperature + this.dzo));
        }
    }

    public void onEventTemperatureUnitChanged(Integer integer0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.widget.RelativeLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    public void showView() {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DraggableLayout
    public void trackXY(float f, float f1) {
        if(this.isInEditMode()) {
            return;
        }
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.epW.getLayoutParams();
        int v = relativeLayout$LayoutParams0.getRules()[3] == 0 ? 1 : 0;
        this.setX(f - ((float)(this.eYR / 2)));
        if(v != 0) {
            this.setY(f1 - ((float)(this.eYS / 2)) - ((float)relativeLayout$LayoutParams0.bottomMargin) - ((float)this.epW.getMeasuredHeight()));
            return;
        }
        this.setY(f1 - ((float)(this.eYS / 2)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

