package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.view.DJIRulerView.OnRulerChangeListener;
import com.dji.industry.pilot.view.DJIRulerView;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public class FocusRingWheel extends RelativeLayout {
    private CameraIndex duJ;
    CameraInteractor dzs;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private FocusMode fbx;
    private static final int fdO;
    private float fdP;
    private int fdQ;
    private boolean fdR;
    private int fdS;
    private boolean fdT;
    private CompositeDisposable mCompositeDisposable;
    DJIRulerView mRingWheel;
    private int maxValue;
    private int minValue;

    public FocusRingWheel(Context context0) {
    }

    public FocusRingWheel(Context context0, AttributeSet attributeSet0) {
    }

    public FocusRingWheel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void OO0(Integer integer0) throws Exception {
    }

    private void OO00(Integer integer0) throws Exception {
    }

    private void OO00000(Integer integer0) throws Exception {
    }

    private static void Uuu(Throwable throwable0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        if(events$CameraSettingAdvancedPanelControlEvent0.getIndex() == this.duJ.value()) {
            this.eBR = events$CameraSettingAdvancedPanelControlEvent0.dYu();
            this.bdk();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0, int v) {
        focusRingWheel0.fdS = v;
        return v;
    }

    private void atQ() {
    }

    private void bF(Boolean boolean0) throws Exception {
    }

    private void bG(Boolean boolean0) throws Exception {
        this.fdR = false;
        this.bgR();
    }

    private void bdk() {
        this.bgU();
    }

    private void bgR() {
    }

    protected void bgS() {
    }

    private void bgT() {
        if(!this.fdR) {
            int v = this.fdS;
            int v1 = this.minValue;
            if(v >= v1) {
                int v2 = this.maxValue;
                if(v <= v2 && v2 - v1 > 0) {
                    float f = ((float)(v - v1)) * 1.0f / ((float)(v2 - v1));
                    LogUtil.d(("updateRingWheel: " + f + " min: " + this.minValue + " max: " + this.maxValue + " cur: " + this.fdS), new Object[0]);
                    this.mRingWheel.setCurSizeNow(((int)(f * 200.0f)));
                }
            }
        }
    }

    public void bgU() {
    }

    private void getLensFocusRingValueCallback() {
        CameraInteractor cameraInteractor0 = this.dzs;
        if(cameraInteractor0 != null) {
            Disposable disposable0 = cameraInteractor0.Kkkkkkkkkkkkkkkkkkkkkk(this.duJ).observeOn(AndroidSchedulers.eiu()).subscribe(new Consumer() {
                final FocusRingWheel fdU;

                public void Illllllllllll(Integer integer0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            });
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            return;
        }
        LogUtil.d("presenter is null", new Object[0]);
    }

    public void hide() {
    }

    public static void lambda$1IoITmV5ejOhlZ62SconOokqpMg(FocusRingWheel focusRingWheel0, Integer integer0) {
    }

    public static void lambda$7QQgIXDCbkdWL_aNaXiXwoZm-Lc(FocusRingWheel focusRingWheel0, Boolean boolean0) {
    }

    public static void lambda$bduuYageIE9WJGx840k3z8voZ3c(FocusRingWheel focusRingWheel0, Integer integer0) {
        focusRingWheel0.OO00000(integer0);
    }

    public static void lambda$n6NpL0lfx4d2QcmLDGby67ZOFok(FocusRingWheel focusRingWheel0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    public static void lambda$oZXOLeLqhNj0YLZ-sKXziYCtGzg(FocusRingWheel focusRingWheel0, Integer integer0) {
    }

    public static void lambda$rNPZJEEx4o7Sc0DRlaYsviL5QGc(FocusRingWheel focusRingWheel0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$sBY5-vk_V2Tj3fb4if3vris-EPA(Throwable throwable0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventShowCameraMfDemarcateView(SimpleEvent simpleEvent0) {
    }

    @Subscribe(tags = {@Tag("tag_update_live_video_panel")}, thread = EventThread.MAIN_THREAD)
    public void onEventShowFocusRing(SimpleEvent simpleEvent0) {
        if(simpleEvent0.getCameraIndex() == this.duJ.value()) {
            this.bdk();
        }
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.FocusRingWheel.1 implements OnRulerChangeListener {
            final FocusRingWheel fdU;

            com.dji.industry.pilot.manualflight.livevideo.widgets.FocusRingWheel.1(FocusRingWheel focusRingWheel0) {
            }

            @Override  // com.dji.industry.pilot.view.DJIRulerView$OnRulerChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView dJIRulerView0, int v, int v1, boolean z) {
            }
        }

    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.bgT();
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
        super.onVisibilityChanged(view0, v);
        if(view0 == this && v == 0) {
            this.bgT();
        }
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }
}

