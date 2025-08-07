package dji.sdksharedlib.hardware.abstractions.handheldcontroller;

import android.os.Handler;
import dji.common.error.DJIError;
import dji.common.handheld.HandheldButtonClickEvent;
import dji.common.handheld.LEDColorPattern;
import dji.common.handheld.LEDCommand;
import dji.common.handheld.StickHorizontalDirection;
import dji.common.handheld.StickVerticalDirection;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShutterCmd;
import dji.midware.data.model.P3.DataGimbalGetPushHandheldStickState;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataGimbalSetHandheldStickControlEnabled;
import dji.midware.data.model.P3.DataOsdSetLED;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MobileHandheldControllerAbstraction extends HandheldControllerAbstraction {
    private long maN;
    private long maO;
    private long maP;
    private Handler maQ;
    private Runnable maR;

    @Setter("StickGimbalControlEnabled")
    public void Ill(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataGimbalSetHandheldStickControlEnabled.getInstance().sC(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final MobileHandheldControllerAbstraction maS;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private int Kkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction.2 implements DJIDataCallBack {
            final MobileHandheldControllerAbstraction maS;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction.2(MobileHandheldControllerAbstraction mobileHandheldControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileHandheldControllerAbstraction mobileHandheldControllerAbstraction0, Object object0, String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDColorPattern lEDColorPattern0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDCommand lEDCommand0) {
    }

    @Action("LEDCommand")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LEDCommand lEDCommand0) {
        if(lEDCommand0 != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lEDCommand0))) {
            DataOsdSetLED dataOsdSetLED0 = new DataOsdSetLED();
            dataOsdSetLED0.dvT();
            dataOsdSetLED0.Kkkkkkkkkkkkkkkkkkkkk(1, this.Kkkkkkkkkkkkkkkkkkkkk(lEDCommand0.red.pattern), lEDCommand0.red.pattern.size(), lEDCommand0.red.repeatTimes);
            dataOsdSetLED0.Kkkkkkkkkkkkkkkkkkkk(1, this.Kkkkkkkkkkkkkkkkkkkkk(lEDCommand0.blue.pattern), lEDCommand0.blue.pattern.size(), lEDCommand0.blue.repeatTimes);
            dataOsdSetLED0.Kkkkkkkkkkkkkkkkkkk(1, this.Kkkkkkkkkkkkkkkkkkkkk(lEDCommand0.green.pattern), lEDCommand0.green.pattern.size(), lEDCommand0.green.repeatTimes);
            dataOsdSetLED0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final MobileHandheldControllerAbstraction maS;
                final InnerCallback val$callback;

                {
                    MobileHandheldControllerAbstraction.this = mobileHandheldControllerAbstraction0;
                    this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                }
            });
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void cS(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean dVm() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerBaseAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerBaseAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShutterCmd dataCameraGetPushShutterCmd0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushHandheldStickState dataGimbalGetPushHandheldStickState0) {
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
        if(dataGimbalGetPushParams0 != null) {
            if(this.dVm()) {
                if(dataGimbalGetPushParams0.getMode().value() == 0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(true), "IsTriggerBeingPressed");
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), "IsTriggerBeingPressed");
                }
            }
            if((dataGimbalGetPushParams0.isSingleClick()) && (this.maN == 0L || System.currentTimeMillis() - this.maN >= 1000L)) {
                if(this.dVm()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.SINGLE_CLICK, "TriggerButtonState");
                    this.maN = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "TriggerButtonState");
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.SINGLE_CLICK, "ModeButtonState");
                    this.maN = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "ModeButtonState");
                }
            }
            if((dataGimbalGetPushParams0.isDoubleClick()) && (this.maO == 0L || System.currentTimeMillis() - this.maO >= 1000L)) {
                if(this.dVm()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.DOUBLE_CLICK, "TriggerButtonState");
                    this.maO = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "TriggerButtonState");
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.DOUBLE_CLICK, "ModeButtonState");
                    this.maO = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "ModeButtonState");
                }
            }
            if((dataGimbalGetPushParams0.isTripleClick()) && (this.maP == 0L || System.currentTimeMillis() - this.maP >= 1000L)) {
                if(this.dVm()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.TRIPLE_CLICK, "TriggerButtonState");
                    this.maP = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "TriggerButtonState");
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.TRIPLE_CLICK, "ModeButtonState");
                    this.maP = System.currentTimeMillis();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldButtonClickEvent.IDLE, "ModeButtonState");
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(StickHorizontalDirection.values()[dataGimbalGetPushParams0.getJoystickHorDirection()], "StickHorizontalDirection");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(StickVerticalDirection.values()[dataGimbalGetPushParams0.getJoystickVerDirection()], "StickVerticalDirection");
        }
    }

    class dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction.1 implements Runnable {
        final MobileHandheldControllerAbstraction maS;

        dji.sdksharedlib.hardware.abstractions.handheldcontroller.MobileHandheldControllerAbstraction.1(MobileHandheldControllerAbstraction mobileHandheldControllerAbstraction0) {
        }

        @Override
        public void run() {
        }
    }

}

