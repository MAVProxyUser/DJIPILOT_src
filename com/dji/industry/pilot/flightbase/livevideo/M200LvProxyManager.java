package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.frame.util.V_JsonUtil;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.Stick;
import dji.log.DJILog;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class M200LvProxyManager implements LiveVideoDisplay, LiveVideoProxyManager {
    private static final String TAG;
    protected static final int dEH;
    protected static final float dEI;
    protected static final float dEJ;
    private static final float dEK;
    protected static final int dEL;
    protected static final int dEM;
    protected static final int dEN;
    protected VideoCameraManager dEO;
    protected CameraInteractor dEP;
    protected AirLinkInteractor dEQ;
    protected FlightControllerInteractor dER;
    protected Disposable dES;
    protected int dET;
    protected List dEU;
    private Object dEV;
    protected Object dEW;
    protected Object dEX;
    private boolean hasGimbalControl;
    protected CompositeDisposable mCompositeDisposable;
    protected RemoteControllerInteractor mRcInteractor;

    private void Illlllll(Boolean boolean0) throws Exception {
    }

    private static void Illllllll(Boolean boolean0) throws Exception {
        LogUtil.d(("setControlGimbalBehavior " + boolean0), new Object[0]);
    }

    protected void Ll(List list0) {
    }

    protected void Lll(List list0) {
    }

    protected void Llll(List list0) {
    }

    public void Lllll(List list0) {
    }

    protected List Llllll(List list0) {
    }

    protected void Uuuuuuuuuuu(List list0) {
    }

    protected boolean Uuuuuuuuuuuu(List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CameraIndex cameraIndex0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraIndex cameraIndex1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream, Boolean boolean0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager m200LvProxyManager0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraManager videoCameraManager0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraParam videoCameraParam0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
        if(this.dES != null && !this.dES.isDisposed()) {
            this.dES.dispose();
        }
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        Scheduler scheduler0 = AndroidSchedulers.eiu();
        -..Lambda.M200LvProxyManager.tv2yISgr9OFaFQt7-oclP8-V1Is -$$Lambda$M200LvProxyManager$tv2yISgr9OFaFQt7-oclP8-V1Is0 = new -..Lambda.M200LvProxyManager.tv2yISgr9OFaFQt7-oclP8-V1Is(this, arr_liveVideoStream);
        this.dES = Single.fE(Boolean.valueOf(true)).Www(500L, timeUnit0).Wwwwwwwwwwwwwwwwwwww(scheduler0).subscribe(-$$Lambda$M200LvProxyManager$tv2yISgr9OFaFQt7-oclP8-V1Is0);
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, LiveVideoStream liveVideoStream0) {
    }

    protected void atQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void awH() {
    }

    protected void awL() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.mRcInteractor.agH().onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.M200LvProxyManager.GNiSHFciUKX1xcVoxYkVf4DNl74(this)));
        RxBusUtil.register(this.dEV);
        DJILog.d("M200LvProxyManager", "register gimbal control success", new Object[0]);
    }

    protected void awM() {
        RxBusUtil.register(this.dEW);
        RxBusUtil.register(this.dEX);
        DJILog.d("M200LvProxyManager", "register video change success", new Object[0]);
    }

    protected void awN() {
        List list0 = this.dEP.acL();
        this.Lllll(list0);
        DJILog.d("M200LvProxyManager", "available video cameras = " + V_JsonUtil.Kkkkkkk(list0), new Object[0]);
        if(list0 != null && !list0.isEmpty()) {
            if(list0.size() > 0) {
                Collections.sort(list0, -..Lambda.M200LvProxyManager.cXPy-ZoxSRzMTtDQdgYulzhryCk.INSTANCE);
            }
            List list1 = this.Llllll(list0);
            DJILog.d("M200LvProxyManager", "find video cameras = " + V_JsonUtil.Kkkkkkk(list1), new Object[0]);
            this.Ll(list1);
            if(this.Uuuuuuuuuuuu(list1)) {
                this.Llll(list1);
                return;
            }
            this.Lll(list1);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LiveVideoStream[0]);
    }

    protected void awO() {
    }

    protected void awP() {
    }

    private boolean awQ() {
    }

    private boolean awR() {
    }

    protected void initKeyListener() {
    }

    public static int lambda$EeXgyw_HhCp0oQHD3kMpIMMDAQM(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    public static void lambda$GNiSHFciUKX1xcVoxYkVf4DNl74(M200LvProxyManager m200LvProxyManager0, Boolean boolean0) {
        m200LvProxyManager0.Illlllll(boolean0);
    }

    public static int lambda$cXPy-ZoxSRzMTtDQdgYulzhryCk(CameraIndex cameraIndex0, CameraIndex cameraIndex1) {
    }

    public static void lambda$tv2yISgr9OFaFQt7-oclP8-V1Is(M200LvProxyManager m200LvProxyManager0, LiveVideoStream[] arr_liveVideoStream, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onCreate() {
        if(this.dET != 0) {
            return;
        }
        this.dET = 1;
        this.dEO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.initKeyListener();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onDestroy() {
        if(this.dET != 1) {
            return;
        }
        this.dET = 2;
        this.dEO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.mCompositeDisposable.dispose();
        Object[] arr_object = {this.dEV, this.dEW, this.dEX};
        for(int v = 0; v < 3; ++v) {
            Object object0 = arr_object[v];
            try {
                RxBusUtil.unregister(object0);
            }
            catch(Exception unused_ex) {
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    class com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.1 {
        final M200LvProxyManager dEY;

        com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.1() {
            M200LvProxyManager.this = m200LvProxyManager0;
            super();
        }

        public void onEventLeftStickValueChange(Stick stick0) {
        }

        public void onEventLeftWheelValueChange(Integer integer0) {
        }
    }


    class com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.2 {
        final M200LvProxyManager dEY;

        com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.2(M200LvProxyManager m200LvProxyManager0) {
        }

        public void onEventFpvSwitchChanged(SimpleEvent simpleEvent0) {
        }
    }


    class com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.3 {
        final M200LvProxyManager dEY;
        private Disposable dEZ;

        com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.3(M200LvProxyManager m200LvProxyManager0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
        }

        private void awS() {
        }

        public static void lambda$GtSKCvHq0KF9DDNaQCxmDlVs-iQ(com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager.3 m200LvProxyManager$30) {
        }

        @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
        public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
            DJILog.d("M200LvProxyManager", " DroneConnectEvent = " + droneEvent0, new Object[0]);
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(droneEvent0)) {
                if(this.dEZ != null && !this.dEZ.isDisposed()) {
                    this.dEZ.dispose();
                }
                this.dEZ = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.M200LvProxyManager.3.GtSKCvHq0KF9DDNaQCxmDlVs-iQ(this), 700L, TimeUnit.MILLISECONDS);
            }
        }
    }

}

