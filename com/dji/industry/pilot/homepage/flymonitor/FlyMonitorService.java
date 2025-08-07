package com.dji.industry.pilot.homepage.flymonitor;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.FlyLimitArea.Position;
import com.dji.industry.pilot.domain.model.FlyRecord;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.FlightControllerState;
import dji.sdk.products.Aircraft;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class FlyMonitorService extends Service {
    final class FlyMonitorHandler extends Handler {
        final FlyMonitorService eHy;

        public FlyMonitorHandler(FlyMonitorService flyMonitorService0, Looper looper0) {
        }

        private void D(Boolean boolean0) throws Exception {
        }

        private void QQO(Throwable throwable0) throws Exception {
            this.eHy.eHs = false;
            LogUtil.e(FlyMonitorService.access$000(), "checkFhDrone error:" + throwable0.getMessage());
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {

            class com.dji.industry.pilot.homepage.flymonitor.FlyMonitorService.FlyMonitorHandler.1 implements SingleObserver {
                final FlyMonitorHandler eHz;

                com.dji.industry.pilot.homepage.flymonitor.FlyMonitorService.FlyMonitorHandler.1(FlyMonitorHandler flyMonitorService$FlyMonitorHandler0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onError(Throwable throwable0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable0) {
                }

                public void onSuccess(Boolean boolean0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onSuccess(Object object0) {
                }
            }

        }

        public static void lambda$cpcyLQUNtYl-s5H8CidI4oFs-Jw(FlyMonitorHandler flyMonitorService$FlyMonitorHandler0, Boolean boolean0) {
        }

        public static void lambda$nj-ej2dbDz6pHTuT1FI2Tcx3rBM(FlyMonitorHandler flyMonitorService$FlyMonitorHandler0, Throwable throwable0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FlyState extends Enum {
        public static final enum FlyState eHA;
        public static final enum FlyState eHB;
        public static final enum FlyState eHC;
        public static final enum FlyState eHD;
        private static final FlyState[] eHE;

        static {
        }

        private FlyState(String s, int v) {
        }

        public static FlyState valueOf(String s) {
        }

        public static FlyState[] values() {
        }
    }

    private static final String Sm;
    private static final String TAG;
    UserRepository csM;
    private Disposable csu;
    FlightControllerRepository dGo;
    AircraftRepository dJo;
    public static final int eGR;
    public static final int eGS;
    public static final int eGT;
    public static final int eGU;
    public static final int eGV;
    public static final int eGW;
    public static final int eGX;
    public static final int eGY;
    public static final int eGZ;
    public static final int eHa;
    public static final int eHb;
    public static final int eHc;
    private static final int eHd;
    private static final int eHe;
    private volatile FlyMonitorHandler eHf;
    private LocationManager eHg;
    private Location2D eHh;
    private String eHi;
    private String eHj;
    private String eHk;
    private String eHl;
    private long eHm;
    private int eHn;
    private int eHo;
    private boolean eHp;
    private boolean eHq;
    private boolean eHr;
    private boolean eHs;
    private FlyRecord eHt;
    private Disposable eHu;
    FlightHubInteractor eHv;
    private Aircraft eHw;
    private static ServiceConnection eHx;
    private String ezd;
    private static boolean isRunning;
    private CompositeDisposable mCompositeDisposable;
    private volatile HandlerThread mHandlerThread;
    private volatile Looper mServiceLooper;
    private String mSn;

    static {
    }

    public static void Kkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static void Kkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    protected static void Lllllll(Context context0) {
    }

    private static void QQOO(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
        this.ezd = user0.getNickName();
        this.eHi = user0.are() ? user0.getRegisterPhone() : user0.getEmail();
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerState flightControllerState0) throws Exception {
    }

    private FlyState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerState flightControllerState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
        flyMonitorService0.onDisconnect();
    }

    protected static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent intent0) {
    }

    private FlyRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerState flightControllerState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerState flightControllerState0, Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlowableEmitter flowableEmitter0) throws Exception {
    }

    private void aSU() {
    }

    private void aSV() {
    }

    private void aSW() {
    }

    private Observable aSX() {
    }

    static String access$000() {
    }

    private void aoG() {
    }

    private void iO(String s) throws Exception {
    }

    private void iP(String s) throws Exception {
    }

    private void initialize() {
    }

    public static boolean isRunning() {
    }

    public static void lambda$-sBuBm0a66h4vp4YG_b6sgmC4xk(FlyMonitorService flyMonitorService0, String s) {
    }

    public static void lambda$9GL22kyOXj2273PlqCSTHUl8rto(FlyMonitorService flyMonitorService0, FlightControllerState flightControllerState0) {
    }

    public static void lambda$9hqI-Z-SqUAOwKliFcUJW2o9Z9c(FlyMonitorService flyMonitorService0, FlowableEmitter flowableEmitter0) {
        flyMonitorService0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableEmitter0);
    }

    public static void lambda$B99KE0_OVdQTTsbAxLSARTWNMWw(FlyMonitorService flyMonitorService0, Location location0) {
    }

    public static void lambda$jlHthJYGTchTADaZeiz2ZGKL3o8(Throwable throwable0) {
    }

    public static void lambda$uIumV4jFCYOIxEdFGbTbctdMOgc(FlyMonitorService flyMonitorService0, String s) {
    }

    public static void lambda$v0TMEFCdZ0vB1VH5Y9tdnunC-XM(FlyMonitorService flyMonitorService0, FlightControllerState flightControllerState0, Long long0) {
    }

    public static void lambda$vzdpqnem2gb1LUobkoZz1yQgyD0(FlyMonitorService flyMonitorService0, User user0) {
        flyMonitorService0.Wwwwwwwwwwwwwwwwwwwwww(user0);
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    private void onDisconnect() {
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    @Subscribe(thread = EventThread.IO)
    public void onEventDroneConnectedChanged(FlightControllerState flightControllerState0) {
        long v = System.currentTimeMillis();
        FlyState flyMonitorService$FlyState0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerState0);
        if(this.eHl == null || flyMonitorService$FlyState0 == FlyState.eHC) {
            this.eHl = "fb7ef5aa-bf62-4810-afe2-7ddacf423d47";
        }
        if(v - this.eHm >= ((long)this.eHn) && (FlyMonitorService.isRunning)) {
            this.eHt = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerState0);
            this.aSU();
            if(!this.eHq) {
                int v1 = this.eHo;
                if(v1 < 5) {
                    this.eHo = v1 + 1;
                    Message message0 = this.eHf.obtainMessage();
                    message0.what = 1;
                    message0.obj = new Position(this.eHt.getLatitude(), this.eHt.getLongitude());
                    this.eHf.sendMessage(message0);
                }
            }
            if((this.eHr) && !TextUtils.isEmpty(this.mSn) && (this.eHs)) {
                Message message1 = this.eHf.obtainMessage();
                message1.obj = this.eHt;
                message1.what = 4;
                if(this.eHf.hasMessages(4)) {
                    this.eHf.removeMessages(4);
                }
                this.eHf.sendMessage(message1);
                this.eHm = v;
                return;
            }
            if(this.eHf.hasMessages(4)) {
                this.eHf.removeMessages(4);
            }
        }
    }

    public void onEventNetChanged(Integer integer0) {
    }

    public void onEventRefreshBindDrone(Boolean boolean0) {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }

    private void subscribe() {
    }

    private void unInitialize() {
    }

    final class com.dji.industry.pilot.homepage.flymonitor.FlyMonitorService.1 implements ServiceConnection {
        @Override  // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        }

        @Override  // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName0) {
        }
    }

}

