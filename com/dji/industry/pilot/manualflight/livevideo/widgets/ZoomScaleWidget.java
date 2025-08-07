package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;

public class ZoomScaleWidget extends LinearLayout implements View.OnTouchListener {
    class CompositeScale {
        final ZoomScaleWidget fhq;
        boolean fhs;
        float scale;

        CompositeScale(ZoomScaleWidget zoomScaleWidget0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomScaleWidgetStatus extends Enum {
        public static final enum ZoomScaleWidgetStatus HIDE;
        public static final enum ZoomScaleWidgetStatus SHOW;
        private static final ZoomScaleWidgetStatus[] fht;

        static {
        }

        private ZoomScaleWidgetStatus(String s, int v) {
            super(s, v);
        }

        public static ZoomScaleWidgetStatus valueOf(String s) {
        }

        public static ZoomScaleWidgetStatus[] values() {
        }
    }

    private CameraIndex duJ;
    CameraInteractor dzs;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private Disposable fhl;
    private CompositeDisposable fhm;
    private boolean fhn;
    private boolean fho;
    private ZoomScaleWidgetStatus fhp;
    private CompositeDisposable mCompositeDisposable;
    TextView mZoomM;
    Button mZoomR;
    Button mZoomT;
    Button mZoomW;

    public ZoomScaleWidget(Context context0) {
    }

    public ZoomScaleWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ZoomScaleWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void Uu(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget zoomScaleWidget0) {
        zoomScaleWidget0.bhF();
    }

    private void aGf() {
    }

    private void atQ() {
    }

    private void bN(Boolean boolean0) throws Exception {
        this.bdk();
    }

    private ObservableSource bO(Boolean boolean0) throws Exception {
    }

    private void bdk() {
    }

    public void bgS() {
        this.bhE();
    }

    public void bgU() {
        if(((this.dzs.Wwwwwwwwwwwwww(this.duJ)) || (this.dzs.Ccccc(this.duJ))) && (this.dzs.QQOOOOOOOO(this.duJ)) && !this.eBR && !this.eBS && this.fhp == ZoomScaleWidgetStatus.SHOW) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    private void bhE() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.1 implements Consumer {
            final ZoomScaleWidget fhq;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.1(ZoomScaleWidget zoomScaleWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompositeScale zoomScaleWidget$CompositeScale0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.2 implements BiFunction {
            final ZoomScaleWidget fhq;
            final CompositeScale fhr;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.2(ZoomScaleWidget zoomScaleWidget0) {
            }

            public CompositeScale Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
            }

            @Override  // io.reactivex.functions.BiFunction
            public Object apply(Object object0, Object object1) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Float)object0), ((Float)object1));
            }
        }

    }

    private void bhF() {
    }

    public void hide() {
    }

    private void im(boolean z) {
        this.fhn = false;
        this.fho = false;
        if(z) {
            this.fhn = true;
        }
        else {
            this.fho = true;
        }
        this.fhl = this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, z).subscribe(new Consumer() {
            final ZoomScaleWidget fhq;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                LogUtil.e(("startContinuousOpticalZoom " + boolean0), new Object[0]);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
    }

    private void in(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.6 implements Runnable {
            final ZoomScaleWidget fhq;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.6() {
                ZoomScaleWidget.this = zoomScaleWidget0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void lambda$-NDCY0QUcyK5nuQSOb3gDqzKPZg(Throwable throwable0) {
    }

    public static void lambda$BC9O0llzMKOLyF--OGbzkBMxO6Y(ZoomScaleWidget zoomScaleWidget0, Boolean boolean0) {
        zoomScaleWidget0.bN(boolean0);
    }

    public static ObservableSource lambda$LES2-N0hCKZtHHd5-j0ddZ0igAU(ZoomScaleWidget zoomScaleWidget0, Boolean boolean0) {
    }

    public static void lambda$j3Zfjhsx9chZDVycJe6JkPmKO8Q(ZoomScaleWidget zoomScaleWidget0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$s38fHcOkcd_Ko3Y-0bpnfl4apkQ(ZoomScaleWidget zoomScaleWidget0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        zoomScaleWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$CameraSettingExposurePanelControlEvent0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    protected void onClickZoomR() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.3 implements Consumer {
            final ZoomScaleWidget fhq;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.3() {
                ZoomScaleWidget.this = zoomScaleWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.4 implements Consumer {
            final ZoomScaleWidget fhq;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.4(ZoomScaleWidget zoomScaleWidget0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        try {
            LogUtil.d("unregister", new Object[0]);
            RxBus.aWN().unregister(this);
            if(this.fhm != null && !this.fhm.isDisposed()) {
                this.fhm.dispose();
            }
            if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
                this.mCompositeDisposable.dispose();
            }
            this.aGf();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        Subscription subscription0 = this.eBP;
        if(subscription0 != null) {
            subscription0.unsubscribe();
        }
        Subscription subscription1 = this.eBQ;
        if(subscription1 != null) {
            subscription1.unsubscribe();
        }
        super.onDetachedFromWindow();
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventStatus(ZoomScaleWidgetStatus zoomScaleWidget$ZoomScaleWidgetStatus0) {
        this.fhp = zoomScaleWidget$ZoomScaleWidgetStatus0;
        this.bdk();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
        this.duJ = cameraIndex0;
        this.bhE();
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        this.mCompositeDisposable = new CompositeDisposable();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.OO00(this.duJ).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ZoomScaleWidget.BC9O0llzMKOLyF--OGbzkBMxO6Y(this), -..Lambda.ZoomScaleWidget.-NDCY0QUcyK5nuQSOb3gDqzKPZg.INSTANCE));
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget.7 {
        static final int[] fdp;

        static {
        }
    }

}

