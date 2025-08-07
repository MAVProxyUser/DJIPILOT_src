package com.dji.industry.pilot.logics;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.thread.StaticHandler;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.disposables.CompositeDisposable;

public class RTKDongleLogic implements StaticHoler, KeyView, IBusinessLogic {
    private static final String TAG;
    private DJIKey dLB;
    private DJIKey dUT;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dtR;
    private static final int eNW;
    private static final int eNX;
    private static final long eNY;
    private DJIKey eNZ;
    private DJIKey eOa;
    private boolean eOb;
    private boolean eOc;
    private boolean eOd;
    private boolean eOe;
    private CompositeDisposable mCompositeDisposable;
    private Handler mHandler;
    private boolean mStarted;

    static {
    }

    RTKDongleLogic() {
        this.dqS = Model.UNKNOWN_AIRCRAFT;
        this.eOb = false;
        this.eOc = false;
        this.eOd = false;
        this.eOe = false;
        this.mCompositeDisposable = new CompositeDisposable();
        this.mStarted = false;
        this.mHandler = new StaticHandler(this, new Handler.Callback() {
            final RTKDongleLogic eOf;

            private static void D(Boolean boolean0) throws Exception {
                DJILog.logWriteD("RTKDongleLogic", "set rtk enable false success.", "RTKDongleLogic");
            }

            private static void N(Boolean boolean0) throws Exception {
            }

            private static void QQO(Throwable throwable0) throws Exception {
            }

            private static void Ssssss(Throwable throwable0) throws Exception {
                DJILog.logWriteE(RTKDongleLogic.Jk(), "set rtk enable fail." + throwable0.getMessage(), RTKDongleLogic.Jk());
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                switch(message0.what) {
                    case 0: {
                        if(!RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf) && (this.eOf.eOe)) {
                            RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf).Wwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf), Boolean.valueOf(false)).subscribe(-..Lambda.RTKDongleLogic.1.kghxM6201TI78VSfsaYimVZ4KhU.INSTANCE, -..Lambda.RTKDongleLogic.1.Y_jGyR-HmkFcmXI99jsexCYul_4.INSTANCE));
                            return true;
                        }
                        DJILog.logWriteD(RTKDongleLogic.Jk(), "飞行中或飞机未连接，不设置RTK状态, flying: " + RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf) + " connection:" + this.eOf.eOe, RTKDongleLogic.Jk());
                        return true;
                    }
                    case 1: {
                        RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf).Wwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eOf), Boolean.valueOf(true)).subscribe(-..Lambda.RTKDongleLogic.1.ZHHqEj0Gy6xuaYP4iMLbp_Injt4.INSTANCE, -..Lambda.RTKDongleLogic.1._lOSHUM_OWvrQjY4v7QqIICG0A0.INSTANCE));
                        return true;
                    }
                    default: {
                        return true;
                    }
                }
            }

            public static void lambda$Y_jGyR-HmkFcmXI99jsexCYul_4(Throwable throwable0) {
            }

            public static void lambda$ZHHqEj0Gy6xuaYP4iMLbp_Injt4(Boolean boolean0) {
            }

            public static void lambda$_lOSHUM_OWvrQjY4v7QqIICG0A0(Throwable throwable0) {
            }
        });
    }

    // String Decryptor: 2 succeeded, 0 failed
    static String Jk() {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic rTKDongleLogic0) {
        return rTKDongleLogic0.mCompositeDisposable;
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic rTKDongleLogic0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic rTKDongleLogic0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKDongleLogic rTKDongleLogic0) {
    }

    private void aXb() {
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void destroy() {
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
        return this.mStarted ^ 1;
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void start() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

