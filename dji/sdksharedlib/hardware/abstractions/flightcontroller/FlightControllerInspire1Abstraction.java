package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.LandingGearMode;
import dji.common.flightcontroller.LandingGearState;
import dji.common.util.CallbackUtils;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataFlycFunctionControl.FLYC_COMMAND;
import dji.midware.data.model.P3.DataFlycGetPushDeformStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlightControllerInspire1Abstraction extends FlightControllerAbstraction {
    private static final String lWa;

    public void Kkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction.1 implements DJIDataCallBack {
            final FlightControllerInspire1Abstraction lWb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction.1(FlightControllerInspire1Abstraction flightControllerInspire1Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("EnterTransportMode")
    public void V(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataOsdGetPushCommon.getInstance().isMotorUp()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.FAIL_TO_ENTER_TRANSPORT_MODE_WHEN_MOTORS_ON);
            return;
        }
        if(DataCameraGetPushStateInfo.getInstance().getConnectState()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.COULD_NOT_ENTER_TRANSPORT_MODE);
            return;
        }
        int v = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, ComponentType.CAMERA);
        if((DJIComponentManager.getInstance().dmG().equals(CameraComponentType.None)) && (DJIComponentManager.getInstance().Ir(v).equals(CameraComponentType.None))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_COMMAND.PackMode, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.COULD_NOT_ENTER_TRANSPORT_MODE);
    }

    public void W(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void X(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Y(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Z(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction.2 implements DJIDataCallBack {
            final FlightControllerInspire1Abstraction lWb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction.2(FlightControllerInspire1Abstraction flightControllerInspire1Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = DJIFlycParamInfoManager.read("g_config.gear_cfg.auto_control_enable_0").value.intValue() > 0;
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dec() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean isLandingGearMovable() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushDeformStatus dataFlycGetPushDeformStatus0) {
        if(DataFlycGetPushDeformStatus.getInstance().isGetted()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataFlycGetPushDeformStatus0.isDeformProtected()), this.AY("LandingGearAutomaticMovementEnabled"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingGearMode.find(dataFlycGetPushDeformStatus0.getDeformMode().value()), this.AY("LandingGearMode"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycGetPushDeformStatus0.getDeformMode(), this.AY("DeformMode"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingGearState.find(dataFlycGetPushDeformStatus0.getDeformStatus().value()), this.AY("LandingGearStatus"));
        }
    }
}

