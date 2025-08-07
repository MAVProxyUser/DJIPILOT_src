package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.datareporter.reporter.WindowChangeReporter;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.view.SwappableLayout.SwapListener;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.hwangjr.rxbus.RxBus;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.ui.internal.DULGridLine;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class BaseLiveVideoPanel extends RelativeLayout implements View, VideoProxySurfaceListener, SwapListener {
    public interface OnViewStateChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState arg1);
    }

    private CompositeDisposable cCd;
    private GestureDetector dDe;
    private ViewState dDf;
    private boolean dDg;
    protected LensIndex dDh;
    protected VideoStreamSource dDi;
    Presenter dDj;
    protected boolean dDk;
    public DULGridLine dDl;
    protected android.view.View dDm;
    protected android.view.View dDn;
    private Object dDo;
    private boolean dDp;
    private LiveVideoStream dDq;
    protected OnViewStateChangeListener dDr;
    protected boolean dDs;
    public CameraIndex duJ;
    ImageView mIvToMedium;
    ImageView mIvToMinimize;
    ImageView mIvToSelectVideo;
    TextView mTvCameraName;
    public VideoProxyView mVideoView;

    public BaseLiveVideoPanel(Context context0) {
    }

    public BaseLiveVideoPanel(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public BaseLiveVideoPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllll(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        this.dDj.Wwwwwwwwwwwwwwwwwwwwwwww(object0, v, v1);
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPanel baseLiveVideoPanel0) {
    }

    static ViewState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPanel baseLiveVideoPanel0) {
        return baseLiveVideoPanel0.dDf;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPanel baseLiveVideoPanel0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0, ViewState swappableLayout$ViewState1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPanel baseLiveVideoPanel0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void as(Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avT() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avU() {
        return true;
    }

    private void avY() {
    }

    public void avZ() {
    }

    private void awa() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.3 extends GestureDetector.SimpleOnGestureListener {
            final BaseLiveVideoPanel dDt;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.3(BaseLiveVideoPanel baseLiveVideoPanel0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTap(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public void onLongPress(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent0) {
                return false;
            }
        }


        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.4 implements Consumer {
            final BaseLiveVideoPanel dDt;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.4(BaseLiveVideoPanel baseLiveVideoPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GestureDetector gestureDetector0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public boolean awb() {
    }

    public void awc() {
        if(this.dDf == ViewState.Medium) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("video_view_state_request_maximal", this);
            WindowChangeReporter.Ssssssssss(this.getPanelStr(), "1");
            return;
        }
        if(this.dDf == ViewState.Minimal) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("view_state_request_medium", this);
            WindowChangeReporter.Ssssssssss(this.getPanelStr(), "2");
        }
    }

    public boolean awd() {
    }

    public boolean awe() {
    }

    private void awf() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void dv(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void dw(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public CameraIndex getCameraIndex() {
    }

    protected int getLayout() {
    }

    public int getLiveHeight() {
        return this.dDj.getVideoHeight();
    }

    public int getLiveWidth() {
    }

    private String getPanelStr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public VideoStreamSource getVideoStreamSource() {
        return this.dDi;
    }

    public ViewState getViewState() {
    }

    protected void initializeInjector() {
        DaggerBaseLiveVideoComponent.awy().Wwwwwwwwwwwwwwwww(((AppActivity)this.getContext()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwww(((AppActivity)this.getContext()).getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BaseLiveVideoModule(this)).awz().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$EvEeFwSeSQw_R3cptcBhr_gHWto(BaseLiveVideoPanel baseLiveVideoPanel0, Boolean boolean0) {
    }

    public static void lambda$idBbwGv7teZXttNq1ajU8sH580Y(BaseLiveVideoPanel baseLiveVideoPanel0, Bitmap bitmap0) {
    }

    public static void lambda$ykWske76Dpt7_HN5Oan-qphegEs(BaseLiveVideoPanel baseLiveVideoPanel0, Bitmap bitmap0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.2 {
            final BaseLiveVideoPanel dDt;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.2() {
                BaseLiveVideoPanel.this = baseLiveVideoPanel0;
                super();
            }

            public void onDroneEvent(DroneEvent droneEvent0) {
            }
        }

    }

    public void onClick() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onDestroy() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public boolean onDoubleTap(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.1 implements ViewTreeObserver.OnGlobalLayoutListener {
            final BaseLiveVideoPanel dDt;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.1(BaseLiveVideoPanel baseLiveVideoPanel0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.dDt.dDj.Cccccccccc(this.dDt.getWidth(), this.dDt.getHeight());
                this.dDt.mVideoView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }

    }

    public void onLongPress(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onPause() {
        this.dDj.onPause();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onResume() {
        this.dDj.onResume();
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void requestChangedViewState() {
    }

    public void setIsMissionFpv(boolean z) {
        this.dDs = z;
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void setLiveVideoStream(LiveVideoStream liveVideoStream0) {
    }

    public void setViewStateChangeListener(OnViewStateChangeListener baseLiveVideoPanel$OnViewStateChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void setVisible(boolean z) {
    }

    class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel.5 {
        static final int[] dDu;

        static {
        }
    }

}

