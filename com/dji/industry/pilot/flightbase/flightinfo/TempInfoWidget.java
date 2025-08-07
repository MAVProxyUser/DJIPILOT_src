package com.dji.industry.pilot.flightbase.flightinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotTool;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.utils.UnitUtils;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.text.DecimalFormat;

public class TempInfoWidget extends RelativeLayout implements KeyView, ICameraLayer, IScreenShotView {
    private KeyPresenter drg;
    private int dwT;
    private static DecimalFormat dzj;
    private String dzk;
    private float dzl;
    private float dzm;
    private float dzn;
    private float dzo;
    private boolean dzp;
    private CameraIndex dzq;
    private final SparseBooleanArray dzr;
    CameraInteractor dzs;
    private ScreenShotTool dzt;
    private DJIKey dzu;
    private int dzv;
    private boolean dzw;
    View mAreaMeteringShot;
    ImageView mDotBlueIv;
    ImageView mDotRedIv;
    TextView mOsdTempAvgTv;
    TextView mOsdTempMaxTv;
    TextView mOsdTempMinTv;
    TextView mTempAlert;
    RelativeLayout mTempAlertRl;
    TextView mTempAvg;
    RelativeLayout mTempAvgRl;
    TextView mTempMax;
    TextView mTempMeasuringStatusTv;
    TextView mTempMin;
    LinearLayout mTempView;
    LinearLayout mTempViewContainer;
    LinearLayout mTemperaturell;

    static {
    }

    public TempInfoWidget(Context context0) {
    }

    public TempInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public TempInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkk(float f, float f1) {
        return ((double)Math.abs(f1 - f)) >= 0.1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
    }

    private void aa(View view0) {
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

    private void atN() {
    }

    private void atO() {
    }

    public void atP() {
    }

    private void atd() {
    }

    private void dn(boolean z) {
        this.mTempView.setVisibility((z ? 0 : 8));
        if(this.dzv == 0) {
            if(this.mTempView.getVisibility() == 0) {
                new SimpleEvent("tag_on_rng_laser_widget_state", Boolean.valueOf(false), this.dzq.value()).send();
                return;
            }
            new SimpleEvent("tag_on_rng_laser_widget_state", Boolean.valueOf(true), this.dzq.value()).send();
        }
    }

    private void do(boolean z) {

        class com.dji.industry.pilot.flightbase.flightinfo.TempInfoWidget.1 implements Animation.AnimationListener {
            final TempInfoWidget dzx;

            com.dji.industry.pilot.flightbase.flightinfo.TempInfoWidget.1(TempInfoWidget tempInfoWidget0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }

    }

    private void dp(boolean z) {
    }

    private void init(Context context0) {
    }

    public static void lambda$blie0K6OOdwFnpjiSudE-e5VBfM(TempInfoWidget tempInfoWidget0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$oEYFGG1PdJqtUIFIN9qMl99bqhY(TempInfoWidget tempInfoWidget0, View view0) {
    }

    public void onAreaMeteringStateChanged(SimpleEvent simpleEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        RxBus.aWN().register(this);
        super.onAttachedToWindow();
    }

    public void onCameraIndexChanged(CameraIndex cameraIndex0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_temp_calibration_value")}, thread = EventThread.MAIN_THREAD)
    public void onEventTempCalibration(Float float0) {
        if(CommonUtil.isGD610Camera(this.dwT)) {
            this.dzo = (float)float0;
            this.mTempMax.setText(TempInfoWidget.dzj.format(((double)UnitUtils.al(this.dzl + this.dzo))) + this.dzk);
            this.mTempMin.setText(TempInfoWidget.dzj.format(((double)UnitUtils.al(this.dzm + this.dzo))) + this.dzk);
            this.mTempAvg.setText(TempInfoWidget.dzj.format(((double)UnitUtils.al(this.dzn + this.dzo))) + this.dzk);
        }
    }

    public void onEventTemperatureUnitChanged(Integer integer0) {
    }

    public void onEventUpdateLiveVideoPanel(SimpleEvent simpleEvent0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        this.asD();
    }

    public void onMainCameraIndexChanged(CameraIndex cameraIndex0) {
    }

    public void onTemperatureWidgetState(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer
    public void setCameraIndex(CameraIndex cameraIndex0) {
        this.dwT = cameraIndex0.value();
        this.asD();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

