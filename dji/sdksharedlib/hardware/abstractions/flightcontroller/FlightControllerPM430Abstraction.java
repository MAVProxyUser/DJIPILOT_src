package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import android.util.SparseBooleanArray;
import dji.common.error.DJIError;
import dji.common.error.DJIGimbalBehaviorError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.gimbal.BothControlGimbals;
import dji.common.remotecontroller.RCMode;
import dji.common.util.CallbackUtils;
import dji.internal.PackInfo.PackType;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataCommonGetDeviceSerialNumber.SerialNumberType;
import dji.midware.data.model.P3.DataCommonGetDeviceSerialNumber;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataFlyc2GetWaypointBreakInfo;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus.RCModeChannel;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus;
import dji.midware.data.model.P3.DataOnBoardControlGimbalsSimully;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.SingleOnSubscribe;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;

public class FlightControllerPM430Abstraction extends FlightControllerPM420Abstraction {
    private static final String TAG;
    private static final String lWh;
    private static final int lWm;
    private static final int lWn;
    private SparseBooleanArray lWo;
    private boolean lWp;
    private CompositeDisposable lWq;
    private Runnable lWr;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetDeviceSerialNumber dataCommonGetDeviceSerialNumber0 = new DataCommonGetDeviceSerialNumber();
        dataCommonGetDeviceSerialNumber0.setReceiverId(SerialNumberType.ModuleNum.value());
        dataCommonGetDeviceSerialNumber0.start(new DJIDataCallBack(dataCommonGetDeviceSerialNumber0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCommonGetDeviceSerialNumber bIT;
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Kkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    public void Kkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.16 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.16(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire2Abstraction
    public void N(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private boolean Tv(int v) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PackType packInfo$PackType0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.5 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.5(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    static SparseBooleanArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM430Abstraction flightControllerPM430Abstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCModeChannel dataGetPushMultiRcAuthOwnerStatus$RCModeChannel0, RCMode rCMode0) {
        switch(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.18.cQd[dataGetPushMultiRcAuthOwnerStatus$RCModeChannel0.ordinal()]) {
            case 1: {
                return RCMode.CHANNEL_A == rCMode0;
            }
            case 2: {
                return RCMode.CHANNEL_B == rCMode0;
            }
            default: {
                return RCMode.UNKNOWN == rCMode0;
            }
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    @Setter("control_gimbal_behavior")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlGimbalBehavior controlGimbalBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataOnBoardControlGimbalsSimully dataOnBoardControlGimbalsSimully0 = new DataOnBoardControlGimbalsSimully();
        dataOnBoardControlGimbalsSimully0.sO(controlGimbalBehavior0 == ControlGimbalBehavior.BOTH_MOVE);
        for(int v = 0; v < 3; ++v) {
            int v1 = new int[]{0, 1, 2}[v];
            if(this.Tv(v1)) {
                dataOnBoardControlGimbalsSimully0.Kkkkkkkkkkk(v1, true);
            }
        }
        dataOnBoardControlGimbalsSimully0.Wwwwwwwwwwwwww(DeviceType.CENTER).setReceiverId(0, DataOnBoardControlGimbalsSimully.class);
        dataOnBoardControlGimbalsSimully0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJIGimbalBehaviorError.class));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BothControlGimbals bothControlGimbals0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PackType packInfo$PackType0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.4 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.4(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void Zzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    static String access$300() {
        return FlightControllerPM430Abstraction.TAG;
    }

    public void ak(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.3 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final DataFlyc2GetWaypointBreakInfo lWu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.3(DataFlyc2GetWaypointBreakInfo dataFlyc2GetWaypointBreakInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerPM430Abstraction.this = flightControllerPM430Abstraction0;
                this.lWu = dataFlyc2GetWaypointBreakInfo0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("CustomFunctionMode")
    public void al(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwww("CustomFunctionMode", new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void am(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.7 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.7(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void an(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.8 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.8(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ao(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.9 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.9(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ParamInfo paramInfo0 = DJIFlycParamInfoManager.read("fault_sum_history.master_imu_switch_0");
                if(paramInfo0 != null) {
                    int v = paramInfo0.value.intValue();
                    CallbackUtils.onSuccess(this.val$callback, Integer.valueOf(v));
                    return;
                }
                DJIError dJIError0 = DJIError.getDJIError(Ccode.INVALID_PARAM);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    public void ap(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.10 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.10(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aq(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.11 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.11(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ar(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.12 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.12(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void as(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.13 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.13(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("Barometer1ResetTimes")
    public void at(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"fault_sum_history.baro1_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void au(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.15 implements DJIDataCallBack {
            final FlightControllerPM430Abstraction lWs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.15(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    protected boolean dUA() {
    }

    private void dUC() {
    }

    private Single dUD() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17 implements SingleOnSubscribe {
            final FlightControllerPM430Abstraction lWs;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17(FlightControllerPM430Abstraction flightControllerPM430Abstraction0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17.1 implements DJIDataCallBack {
                    final SingleEmitter lJl;
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17 lWt;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.17 flightControllerPM430Abstraction$170, SingleEmitter singleEmitter0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        DJILog.d(FlightControllerPM430Abstraction.access$300(), "get 0802 version failed=" + ccode0, new Object[0]);
                        if(!this.lJl.isDisposed()) {
                            this.lJl.onSuccess(Boolean.valueOf(false));
                        }
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        int v = ((DataCommonGetVersion)object0).getFirmByte(3);
                        DJILog.d(FlightControllerPM430Abstraction.access$300(), "get 0802 version = " + ((DataCommonGetVersion)object0).getFirmVer("."), new Object[0]);
                        if(v >= 8) {
                            if(!this.lJl.isDisposed()) {
                                this.lJl.onSuccess(Boolean.valueOf(true));
                                return;
                            }
                        }
                        else if(!this.lJl.isDisposed()) {
                            this.lJl.onSuccess(Boolean.valueOf(false));
                        }
                    }
                }

            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    protected boolean dUh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    protected RTKAbstraction dUi() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void dUj() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUy() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire2Abstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    public void destroy() {
    }

    private static boolean eo(Boolean boolean0) throws Exception {
        return boolean0.booleanValue();
    }

    private static boolean ep(Boolean boolean0) throws Exception {
        return boolean0.booleanValue();
    }

    public static void lambda$F5k50uK4DtN5pIBJsaVUngE2K8A(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static void lambda$Nn6D3YcEu7nk6RZYy2q9ghRiqzc(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Boolean boolean0) {
    }

    public static void lambda$TPkd5l_FiVEHUUQoJbqN2CTmJOc(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static void lambda$WKQ8y-ddGaUfdah-np-7soTNCWA(FlightControllerPM430Abstraction flightControllerPM430Abstraction0, Boolean boolean0) {
    }

    public static boolean lambda$jvrR3y42mJXmiMBoU0Nlgny_qvE(Ccode ccode0) {
    }

    public static boolean lambda$pMEgOf18arlpv1Z6oxUudnN-Mz8(Boolean boolean0) {
        return FlightControllerPM430Abstraction.ep(boolean0);
    }

    public static boolean lambda$xCmr1P2Bxe4DGoyl3p6lHn6S0ns(Boolean boolean0) {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcAuthOwnerStatus dataGetPushMultiRcAuthOwnerStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction
    public void onEvent3BackgroundThread(DataOnboardGetPushDualGimbals dataOnboardGetPushDualGimbals0) {
    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.18 {
        static final int[] cQd;

        static {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.1 implements Runnable {
        final FlightControllerPM430Abstraction lWs;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM430Abstraction.1(FlightControllerPM430Abstraction flightControllerPM430Abstraction0) {
        }

        @Override
        public void run() {
        }
    }

}

