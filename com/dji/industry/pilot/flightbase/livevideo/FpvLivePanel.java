package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.datareporter.reporter.WindowChangeReporter;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.keysdk.DJIKey;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class FpvLivePanel extends RelativeLayout implements KeyView, View, VideoProxySurfaceListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ViewState extends Enum {
        public static final enum ViewState FullScreen;
        public static final enum ViewState Maximal;
        public static final enum ViewState Medium;
        public static final enum ViewState Minimal;
        private static final ViewState[] dEr;

        static {
        }

        private ViewState(String s, int v) {
        }

        public static ViewState valueOf(String s) {
        }

        public static ViewState[] values() {
            return (ViewState[])ViewState.dEr.clone();
        }
    }

    private static int aIw;
    private GestureDetector dDe;
    Presenter dDj;
    private Object dDo;
    private LiveVideoStream dDq;
    private VideoStreamSource dEk;
    private boolean dEl;
    private static int dEm;
    private Size dEn;
    protected ViewState dEo;
    protected ViewState dEp;
    protected KeyPresenter drg;
    CameraInteractor dzs;
    ImageView mIvZoomIn;
    ImageView mIvZoomOut;
    TextView mTvCameraName;
    VideoProxyView mVideoView;

    public FpvLivePanel(Context context0) {
        this(context0, null);
    }

    public FpvLivePanel(Context context0, AttributeSet attributeSet0) {
    }

    public FpvLivePanel(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.awB();
    }

    public FpvLivePanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState fpvLivePanel$ViewState0, ViewState fpvLivePanel$ViewState1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState fpvLivePanel$ViewState0) {
        int v3;
        int v2;
        int v1;
        if(!this.dEl && this.dEp != fpvLivePanel$ViewState0) {
            int v = 1;
            this.dEl = true;
            this.dEo = fpvLivePanel$ViewState0;
            if(ViewState.FullScreen == fpvLivePanel$ViewState0) {
                v1 = AndUtil.OO0000(this.getContext());
                v2 = AndUtil.OO00000(this.getContext());
                v3 = v1;
                v = v2;
            }
            else {
                if(ViewState.Maximal == fpvLivePanel$ViewState0) {
                    v1 = (int)(((float)AndUtil.OO0000(this.getContext())) * 0.7f);
                    v2 = (int)(((float)v1) * 1.333333f);
                    v3 = v1;
                    v = v2;
                    goto label_24;
                }
                if(ViewState.Medium == fpvLivePanel$ViewState0) {
                    v = this.dEn.getWidth();
                    v3 = this.dEn.getHeight();
                }
                else if(ViewState.Minimal == fpvLivePanel$ViewState0) {
                    v = FpvLivePanel.aIw;
                    v3 = v;
                }
                else {
                    v3 = 1;
                }
            }
        label_24:
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(v, v3);
            frameLayout$LayoutParams0.gravity = fpvLivePanel$ViewState0 == ViewState.Maximal ? 17 : 85;
            this.setLayoutParams(frameLayout$LayoutParams0);
            this.mIvZoomIn.setVisibility(8);
            this.mIvZoomOut.setVisibility(8);
            this.mTvCameraName.setVisibility(8);
            if(this.dEo == ViewState.Minimal) {
                WindowChangeReporter.gd("3");
                this.mIvZoomOut.setVisibility(0);
                this.setBackgroundResource(0);
                this.setPadding(0, 0, 0, 0);
            }
            else {
                this.mTvCameraName.setVisibility(0);
                if(this.dEo == ViewState.Maximal) {
                    WindowChangeReporter.gd("1");
                    this.setBackgroundResource(0x7F080AA6);  // drawable:white_rectage
                    this.setPadding(FpvLivePanel.dEm, FpvLivePanel.dEm, FpvLivePanel.dEm, FpvLivePanel.dEm);
                }
                else {
                    WindowChangeReporter.gd("2");
                    this.setBackgroundResource(0);
                    this.setPadding(0, 0, 0, 0);
                }
            }
            if(this.dEo != ViewState.Minimal) {
                this.mIvZoomIn.setVisibility(0);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dEp, this.dEo);
            this.dEp = this.dEo;
            this.dEl = false;
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void as(Object object0) {
    }

    protected void asD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avT() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avU() {
    }

    protected void awB() {
    }

    public void awC() {
    }

    private void awD() {
        LiveVideoStream liveVideoStream0 = this.dDq;
        if(liveVideoStream0 != null) {
            String s = this.dzs.Wwwwwwwwwwwwwwwwwwwww(liveVideoStream0.getCameraIndex());
            if(this.dDq.awI() == Type.LTE) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("4G ");
                if(s == null) {
                    s = " ";
                }
                stringBuilder0.append(s);
                s = stringBuilder0.toString();
            }
            this.mTvCameraName.setText(s);
        }
    }

    private void awE() {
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

    public ViewState getCurrentState() {
    }

    protected int getLayoutId() {
        return 0x7F0D03C8;  // layout:widget_layout_fpv
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public VideoStreamSource getVideoStreamSource() {
    }

    public static void lambda$NuV2ohzbwP0VbmeLO75K3_cJzYg(FpvLivePanel fpvLivePanel0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel.2 {
            final FpvLivePanel dEq;

            com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel.2() {
                FpvLivePanel.this = fpvLivePanel0;
                super();
            }

            public void onDroneEvent(DroneEvent droneEvent0) {
            }
        }

    }

    protected void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onDestroy() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel.1 extends GestureDetector.SimpleOnGestureListener {
            final FpvLivePanel dEq;

            com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel.1() {
                FpvLivePanel.this = fpvLivePanel0;
                super();
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onPause() {
        this.dDj.onPause();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onResume() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        this.dDe.onTouchEvent(motionEvent0);
        return true;
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void setLiveVideoStream(LiveVideoStream liveVideoStream0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void setVisible(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

