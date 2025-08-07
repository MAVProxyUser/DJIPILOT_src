package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.graphics.Bitmap;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.event.DroneEvent.ComponentKey;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.Orientation;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.domain.model.PhotoRatio;
import com.dji.industry.pilot.domain.model.VideoData;
import com.dji.industry.pilot.domain.model.VideoResolution;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.internal.logics.CommonUtil;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdk.codec.DJICodecManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import javax.inject.Inject;

public class BaseLiveVideoPresenter implements AutoVideoSizeListener, Presenter {
    protected CompositeDisposable cCd;
    private boolean cSh;
    private boolean dDB;
    private int dDC;
    private int dDD;
    private int dDE;
    protected int dDF;
    private CameraMode dDG;
    private Object dDH;
    private PhotoRatio dDI;
    private VideoResolution dDJ;
    private Disposable dDK;
    protected DJICodecManager dDL;
    private AutoVideoSizeCalculator dDM;
    private Object dDN;
    private boolean dDO;
    private boolean dDP;
    protected boolean dDQ;
    private boolean dDR;
    private boolean dDS;
    protected boolean dDT;
    protected boolean dDU;
    AirLinkInteractor dDV;
    protected PayloadRepository dDW;
    private View dDc;
    protected LensIndex dDh;
    protected VideoStreamSource dDi;
    GimbalInteractor dsR;
    public CameraIndex duJ;
    public CameraInteractor dzs;
    protected AircraftInteractor mAircraftInteractor;
    protected Context mContext;
    private int mHeight;
    protected boolean mPaused;
    private int mWidth;

    @Inject
    public BaseLiveVideoPresenter(Context context0, View baseLiveVideoContract$View0, CameraInteractor cameraInteractor0, AircraftInteractor aircraftInteractor0) {
        this.dDF = 0;
        this.dDI = PhotoRatio.RATIO_16_9;
        this.dDJ = VideoResolution.RESOLUTION_1280x720;
        this.dDL = null;
        this.duJ = CameraIndex.UNKNOWN;
        this.dDh = LensIndex.LENS_1;
        this.cSh = false;
        this.dDO = false;
        this.dDP = false;
        this.dDc = baseLiveVideoContract$View0;
        this.mContext = context0;
        this.dzs = cameraInteractor0;
        this.mAircraftInteractor = aircraftInteractor0;
        this.dDM = new AutoVideoSizeCalculator();
        this.dDM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.dDN = new Object() {
            final BaseLiveVideoPresenter dDX;

            @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
            public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
                if(!droneEvent0.isConnected() && ComponentKey.Camera == droneEvent0.anQ()) {
                    LogUtil.e((droneEvent0.anQ().name() + " " + this.dDX.duJ.name()), new Object[0]);
                    this.dDX.dzs.Wwwwwwwwwwwwwwwwwwwwwwww(this.dDX.duJ);
                }
            }
        };
    }

    private void Cccccccc(int v, int v1) {
    }

    private void Ccccccccc(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Cccccccccc(int v, int v1) {
    }

    private void Illlllllll(Boolean boolean0) throws Exception {
    }

    private void Illllllllll(Boolean boolean0) throws Exception {
        this.dDR = boolean0.booleanValue();
    }

    private static void Kkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
        LogUtil.e("LiveVideo", "error:" + throwable0.getMessage());
    }

    private void Sssssssss(long v) {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.3 implements Consumer {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.3(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    static VideoResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
        return baseLiveVideoPresenter0.dDJ;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
        if(lensIndex0 == null) {
            return;
        }
        if(!this.avQ()) {
            return;
        }
        if(!this.cSh) {
            RxBusUtil.register(this.dDN);
            this.cSh = true;
        }
        if(this.cCd == null) {
            this.cCd = new CompositeDisposable();
        }
        this.dDh = lensIndex0;
        this.awq();
        this.awg();
        this.awt();
        this.dDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, this.dDi);
        this.awl();
        this.dDB = this.aws();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, int v) {
    }

    static PhotoRatio Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, PhotoRatio photoRatio0) {
    }

    static VideoResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, VideoResolution videoResolution0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoData videoData0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnGetLiveVideoScreenShotListener baseLiveVideoContract$Presenter$OnGetLiveVideoScreenShotListener0, Bitmap bitmap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, long v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnGetLiveVideoScreenShotListener baseLiveVideoContract$Presenter$OnGetLiveVideoScreenShotListener0) {
    }

    private void aie() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void ar(Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public boolean avM() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public LensIndex avN() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public boolean avO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public int avP() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public boolean avQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public boolean avR() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void avS() {
    }

    private void awg() {
    }

    protected void awh() {
    }

    protected void awi() {
    }

    private void awj() {
    }

    private void awk() {
    }

    private void awl() {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.Illlllllll(this.duJ).onErrorReturnItem(Orientation.LANDSCAPE).subscribe(new Consumer() {
            final BaseLiveVideoPresenter dDX;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation cameraSetting$Orientation0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Orientation)object0));
            }
        }));
    }

    private VideoType awm() {
        VideoType autoVideoSizeCalculator$Options$VideoType0 = VideoType.Ratio4X3;
        if(CommonUtil.isPM430Platform()) {
            int v = this.dDL == null ? 16 : ((int)this.dDL.getVideoWidth());
            DJICodecManager dJICodecManager0 = this.dDL;
            return dJICodecManager0 == null ? AutoVideoSizeCalculator.Uuuuuuuuuuu(((float)v) * 1.0f / 9.0f) : AutoVideoSizeCalculator.Uuuuuuuuuuu(((float)v) * 1.0f / ((float)(((int)dJICodecManager0.getVideoHeight()))));
        }
        return autoVideoSizeCalculator$Options$VideoType0;
    }

    private VideoType awn() {
    }

    private void awo() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.5 implements Consumer {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.5(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoRatio photoRatio0) throws Exception {
                LogUtil.e(photoRatio0.name(), new Object[0]);
                BaseLiveVideoPresenter baseLiveVideoPresenter0 = this.dDX;
                if(photoRatio0 == PhotoRatio.UNKNOWN) {
                    photoRatio0 = PhotoRatio.RATIO_16_9;
                }
                BaseLiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLiveVideoPresenter0, photoRatio0);
                BaseLiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dDX, 300L);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.6 implements Function {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.6(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public PhotoRatio Kkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void awp() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.7 implements Consumer {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.7(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution videoResolution0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.8 implements Function {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.8(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public VideoResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution videoResolution0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.9 implements Function {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.9() {
                BaseLiveVideoPresenter.this = baseLiveVideoPresenter0;
                super();
            }

            public VideoResolution Kkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return VideoResolution.RESOLUTION_1280x720;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void awq() {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.10 implements Consumer {
            final BaseLiveVideoPresenter dDX;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.10(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private Size awr() {
    }

    private boolean aws() {
    }

    private void awt() {
    }

    protected void awu() {
    }

    private void awv() {
    }

    private void aww() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void du(boolean z) {
    }

    private void dx(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public CameraIndex getCameraIndex() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public String getCameraName() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public VideoStreamSource getStreamSource() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public int getVideoHeight() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public int getVideoWidth() {
    }

    public static void lambda$3cpHmAW_pTkdvumr7prcaY6U3kw(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    public static void lambda$3lFpwDcAwC-ORIJ-wUEexpdAc1o(Throwable throwable0) {
    }

    public static void lambda$5CARpXHJeaEwYGfLOEQRlkR7UpE(BaseLiveVideoPresenter baseLiveVideoPresenter0, Boolean boolean0) {
    }

    public static void lambda$UBj2QOAxzjyHROY2-JP8BZ3iBNg(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    public static void lambda$ZkSBPaMryn3XU4-OAlD8e2Y-RJY(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
    }

    public static void lambda$emEhWDi8rJ93GlghxxLTPmVyS20(BaseLiveVideoPresenter baseLiveVideoPresenter0, Boolean boolean0) {
    }

    public static void lambda$kzGRmuDNvZ06G60XnW5qmajz52A(BaseLiveVideoPresenter baseLiveVideoPresenter0, byte[] arr_b, int v) {
    }

    public static void lambda$runlbWwrwP0ZwMcpd27jO3WnD6s(OnGetLiveVideoScreenShotListener baseLiveVideoContract$Presenter$OnGetLiveVideoScreenShotListener0, Bitmap bitmap0) {
    }

    public static void lambda$w_3la3yah2LIkzE18LD9uiuIbYE(BaseLiveVideoPresenter baseLiveVideoPresenter0, int v, int v1) {
        baseLiveVideoPresenter0.Cccccccc(v, v1);
    }

    private void nm(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.AutoVideoSizeCalculator$AutoVideoSizeListener
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {

        class com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.2 implements Runnable {
            final BaseLiveVideoPresenter dDX;
            final int dDY;
            final int dDZ;
            final int dEa;
            final int val$height;

            com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter.2(BaseLiveVideoPresenter baseLiveVideoPresenter0, int v, int v1, int v2, int v3) {
            }

            @Override
            public void run() {
                BaseLiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dDX).onVideoSizeChanged(this.dDY, this.val$height, this.dDZ, this.dEa);
            }
        }

    }
}

