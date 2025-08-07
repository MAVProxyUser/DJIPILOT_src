package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.MultiDeviceState;
import dji.common.remotecontroller.PairingDevice;
import dji.common.util.CallbackUtils;
import dji.internal.rtk.NetworkRTKParam.Builder;
import dji.internal.rtk.NetworkRTKParam;
import dji.internal.rtk.RequestType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataGetPushMultiRcPairingStatus;
import dji.midware.data.model.P3.DataRTKGetSecCode.NetworkRtkCmdType;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.data.model.P3.DataRcMultiPairing.PairAction;
import dji.midware.data.model.P3.DataRcMultiPairing.PairMode;
import dji.midware.data.model.P3.DataRcMultiPairing.PairTarget;
import dji.midware.data.model.P3.DataRcMultiPairing;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.AccManager;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.listener.DJIParamAccessListener;

public class DJIRCPhantom4RTKAbstraction extends DJIRCPhantom3Abstraction implements DJIParamAccessListener {
    private static final int RETRY_TIMES;
    private Handler.Callback callback;
    private Handler handler;
    private static final int mdH;
    private int mdI;

    public void IIll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.2 implements DJIDataCallBack {
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.2(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void IIlllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.7 implements DJIDataCallBack {
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.7(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIRemoteControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.8 implements DJIDataCallBack {
            final DataCommonGetVersion jda;
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.8(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private MultiDeviceState TG(int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, int v) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0) {
    }

    private DataRcMultiPairing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairAction dataRcMultiPairing$PairAction0, PairingDevice pairingDevice0) {
        return new DataRcMultiPairing().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcMultiPairing$PairAction0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairMode.AGRICULTURE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairTarget.find(pairingDevice0.value()));
    }

    static DataRcMultiPairing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, PairAction dataRcMultiPairing$PairAction0, PairingDevice pairingDevice0) {
    }

    @Action("StartMultiDevicePairing")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PairingDevice pairingDevice0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PairAction.ENTER_PAIRING, pairingDevice0).dwF().start(new DJIDataCallBack(pairingDevice0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCPhantom4RTKAbstraction mdJ;
            final PairingDevice mdL;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.3.1 implements DJIDataCallBack {
                    final DataRcMultiPairing mdM;
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.3 mdN;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.3.1(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.3 dJIRCPhantom4RTKAbstraction$30, DataRcMultiPairing dataRcMultiPairing0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.9 implements DJIDataCallBack {
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.9(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom3Abstraction
    protected String dVD() {
        return "Phantom 4 RTK Controller";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void deb() {
        super.deb();
        this.handler.sendEmptyMessage(1);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void destroy() {
    }

    public void ev(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.5 implements DJIDataCallBack {
            final DataRTKGetSecCode lZh;
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.5(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, DataRTKGetSecCode dataRTKGetSecCode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lZh.isReturnSuccessfully()) {
                    String s = this.lZh.getEncSn();
                    int v = this.lZh.getEncVersion();
                    NetworkRTKParam networkRTKParam0 = new Builder().wt(new String(Base64.encode(this.lZh.getSecData(), 2))).Hx(v).wu(s).dfC();
                    CallbackUtils.onSuccess(this.val$callback, networkRTKParam0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIRemoteControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    @Getter("NetworkRtkActivateB")
    public void ew(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(TextUtils.isEmpty(AccManager.dKm())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.NOT_LOGGED_IN);
            return;
        }
        DataRTKGetSecCode dataRTKGetSecCode0 = new DataRTKGetSecCode();
        String s = AccManager.dKm();
        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.6 dJIRCPhantom4RTKAbstraction$60 = new DJIDataCallBack(dataRTKGetSecCode0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataRTKGetSecCode lZh;
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lZh.isReturnSuccessfully()) {
                    String s = this.lZh.getEncSn();
                    int v = this.lZh.getEncVersion();
                    NetworkRTKParam networkRTKParam0 = new Builder().wt(new String(Base64.encode(this.lZh.getSecData(), 2))).Hx(v).wu(s).dfC();
                    CallbackUtils.onSuccess(this.val$callback, networkRTKParam0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIRemoteControllerError.COMMON_EXECUTION_FAILED);
            }
        };
        dataRTKGetSecCode0.setRequestCmdType(NetworkRtkCmdType.find(RequestType.ACTIVATE_PLAN_B.value())).setUserId(s).start(dJIRCPhantom4RTKAbstraction$60);
    }

    public void ez(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.4 implements DJIDataCallBack {
            final DJIRCPhantom4RTKAbstraction mdJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.4(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected boolean isMultiDevicePairingSupported() {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcPairingStatus dataGetPushMultiRcPairingStatus0) {
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1 implements Handler.Callback {
        final DJIRCPhantom4RTKAbstraction mdJ;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1(DJIRCPhantom4RTKAbstraction dJIRCPhantom4RTKAbstraction0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {

            class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1.1 implements DJIDataCallBack {
                final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1 mdK;

                dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1.1() {
                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4RTKAbstraction.1.this = dJIRCPhantom4RTKAbstraction$10;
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
    }

}

