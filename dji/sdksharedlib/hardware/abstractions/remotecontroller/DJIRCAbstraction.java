package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.text.TextUtils;
import dji.common.Stick;
import dji.common.error.DJIError;
import dji.common.error.DJINarrowBandModuleError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.AircraftMapping;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.CalibrationState;
import dji.common.remotecontroller.ChargeMobileMode;
import dji.common.remotecontroller.ChargeRemaining;
import dji.common.remotecontroller.Credentials;
import dji.common.remotecontroller.CustomButtonTags;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.GimbalControlSpeedCoefficient;
import dji.common.remotecontroller.GimbalMapping;
import dji.common.remotecontroller.GimbalMappingStyle;
import dji.common.remotecontroller.GimbalStickMapping;
import dji.common.remotecontroller.HardwareState.Button;
import dji.common.remotecontroller.HardwareState.FiveDButton;
import dji.common.remotecontroller.HardwareState.FiveDButtonDirection;
import dji.common.remotecontroller.HardwareState.FlightModeSwitch;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.common.remotecontroller.HardwareState.TransformationSwitch;
import dji.common.remotecontroller.HardwareState;
import dji.common.remotecontroller.PIPPosition;
import dji.common.remotecontroller.RCMode;
import dji.common.remotecontroller.ResponseForGimbalControl;
import dji.common.remotecontroller.SecondaryVideoDisplayMode;
import dji.common.remotecontroller.SecondaryVideoFormat;
import dji.common.remotecontroller.SecondaryVideoOSDUnit;
import dji.common.remotecontroller.SecondaryVideoOutputPort;
import dji.common.util.CallbackUtils;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.data.model.P3.DataDm368GetGParams;
import dji.midware.data.model.P3.DataDm368SetGParams.CmdId;
import dji.midware.data.model.P3.DataOsdActiveStatus;
import dji.midware.data.model.P3.DataOsdGetPushCheckStatus;
import dji.midware.data.model.P3.DataRcGetControlMode;
import dji.midware.data.model.P3.DataRcGetDialGain;
import dji.midware.data.model.P3.DataRcGetGimbalControlMode;
import dji.midware.data.model.P3.DataRcGetGimbalSpeed;
import dji.midware.data.model.P3.DataRcGetMaster;
import dji.midware.data.model.P3.DataRcGetPassword;
import dji.midware.data.model.P3.DataRcGetPushBatteryInfo;
import dji.midware.data.model.P3.DataRcGetPushFollowFocus2;
import dji.midware.data.model.P3.DataRcGetPushFollowFocus;
import dji.midware.data.model.P3.DataRcGetPushGpsInfo;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcGetPushRcCustomButtonsStatus;
import dji.midware.data.model.P3.DataRcGetSlaveList.RcModel;
import dji.midware.data.model.P3.DataRcGetToggle;
import dji.midware.data.model.P3.DataRcSetAppSpecialControl.RcAircraftType;
import dji.midware.data.model.P3.DataRcSetAppSpecialControl;
import dji.midware.data.model.P3.DataRcSetConnectMaster;
import dji.midware.data.model.P3.DataRcSetFrequency.FreqMode;
import dji.midware.data.model.P3.DataRcSetFrequency;
import dji.midware.data.model.P3.DataRcSetGimbalControlMode.MODE;
import dji.midware.data.model.P3.DataRcSetGimbalControlMode;
import dji.midware.data.model.P3.DataRcSetSlaveMode.SlaveCustomModel;
import dji.midware.data.model.P3.DataRcSetToggle;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.remotecontroller.merge.CalibrationStatusMergeGet;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIRCAbstraction extends DJISDKCacheHWAbstraction implements DJIParamAccessListener {
    private static final int CALLBACK_TIMEOUT;
    public static final String DEFAULT_FIRMWARE_VERSION;
    public static final String DisplayNameCendence;
    public static final String DisplayNameCendenceSDR;
    public static final String DisplayNameDJISmartController;
    public static final String DisplayNameInspire1;
    public static final String DisplayNameInspire2;
    public static final String DisplayNameLightbridge2;
    public static final String DisplayNameMavic2;
    public static final String DisplayNameMavic2Enterprise;
    public static final String DisplayNameMavicAir;
    public static final String DisplayNameMavicPro;
    public static final String DisplayNamePhantom3Professinal;
    public static final String DisplayNamePhantom3Standard;
    public static final String DisplayNamePhantom4Advanced;
    public static final String DisplayNamePhantom4Pro;
    public static final String DisplayNamePhantom4ProV2;
    public static final String DisplayNameSpark;
    private static final String TAG;
    protected static final int lKW;
    protected HardwareState lKZ;
    private long lLc;
    private Timer lLd;
    private TimerTask lLe;
    public static final String mcj;
    private static final int mck;
    protected boolean mcl;
    protected boolean mcm;
    protected boolean mcn;
    protected ArrayList mco;
    private ChargeRemaining mcp;
    private CalibrationStatusMergeGet mcq;

    protected DJISDKCacheKey Bf(String s) {
        return new Builder().Bt("RemoteController").Bv(s).dXB();
    }

    private static boolean Bh(String s) {
    }

    public void IIllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("SecondaryVideoOSDEnabled")
    public void IIlllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.ShowOsd, ((int)z), dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void IIllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void IIlllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.51 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.51(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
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

    public void Il(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Ill(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("SecondaryVideoOSDLeftMargin")
    public void Illl(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(v >= 0 && v <= 50) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.SetOsdLeft, v, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(DJIError.COMMON_PARAM_ILLEGAL);
        }
    }

    public void Illll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.52 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.52(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(object0);
            }
        }

    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, 0);
    }

    public void Mmmmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.14 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.14(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.11 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.11(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.43 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final Boolean mcx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.43(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Boolean boolean0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0, String s, int v) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            if(!TextUtils.isEmpty(s) && !"N/A".equals(s)) {
                dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(s);
                return;
            }
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.UNABLE_TO_GET_FIRMWARE_VERSION);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Setter("SDIOutputFormat")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoFormat secondaryVideoFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(secondaryVideoFormat0 != null && !secondaryVideoFormat0.equals(SecondaryVideoFormat.UNKNOWN)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.SetSDIFormat, secondaryVideoFormat0.value(), dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
        }
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0, long v) {
        dJIRCAbstraction0.lLc = v;
        return v;
    }

    private SlaveCustomModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalStickMapping gimbalStickMapping0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38(DJIRCAbstraction dJIRCAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38 mct;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38.1(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.38 dJIRCAbstraction$380) {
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


        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.39 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final DataOsdActiveStatus mcu;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.39(DataOsdActiveStatus dataOsdActiveStatus0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.mcu = dataOsdActiveStatus0;
                this.val$state = v;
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, FreqMode dataRcSetFrequency$FreqMode0) {
        DataRcSetFrequency.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcSetFrequency$FreqMode0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCAbstraction dJIRCAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    protected RightDial Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMapping aircraftMapping0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.9 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.9(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.6 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.6(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.7 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.19 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.19(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(object0);
            }
        }

    }

    @Setter("ChargeMobileMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChargeMobileMode chargeMobileMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(Ccode.NOT_SUPPORT_CURRENT_STATE));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomButtonTags customButtonTags0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.2 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.2(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    @Setter("LeftDialGimbalControlAxis")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis gimbalAxis0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(gimbalAxis0 == null) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(Ccode.INVALID_PARAM));
            }
            return;
        }
        DataRcSetGimbalControlMode dataRcSetGimbalControlMode0 = DataRcSetGimbalControlMode.getInstance();
        dataRcSetGimbalControlMode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.find(gimbalAxis0.value()));
        dataRcSetGimbalControlMode0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalControlSpeedCoefficient gimbalControlSpeedCoefficient0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMapping gimbalMapping0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMappingStyle gimbalMappingStyle0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("PIPPosition")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition pIPPosition0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(pIPPosition0 != null && !pIPPosition0.equals(PIPPosition.UNKNOWN)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.SetOutputLoc, pIPPosition0.value(), dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
        }
    }

    @Setter("Mode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        boolean z = false;
        if(((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRemoteControllerKey("IsNarrowBandModuleConnected"), Boolean.valueOf(false))).booleanValue()) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJINarrowBandModuleError.NARROW_BAND_INSERTED);
            return;
        }
        DJILog.d("DJIRCAbstraction", "set workmode start", true, true);
        if(rCMode0 == null) {
            DJILog.d("DJIRCAbstraction", "set workmode 0", true, true);
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_INVALID);
            }
            return;
        }
        if(!this.mcl && !this.mcm) {
            DJILog.d("DJIRCAbstraction", "set workmode 1", true, true);
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_UNSUPPORTED);
            }
            return;
        }
        if(rCMode0 != RCMode.NORMAL) {
            z = true;
        }
        DataRcSetToggle.getInstance().tq(z).start(new DJIDataCallBack(rCMode0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final RCMode mcv;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.42.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.42 mcw;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.42.1(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.42 dJIRCAbstraction$420) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoDisplayMode secondaryVideoDisplayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoFormat secondaryVideoFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("SecondaryVideoOSDUnits")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOSDUnit secondaryVideoOSDUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(secondaryVideoOSDUnit0 != null && !secondaryVideoOSDUnit0.equals(SecondaryVideoOSDUnit.UNKNOWN)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.ShowUnit, secondaryVideoOSDUnit0.value(), dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort secondaryVideoOutputPort0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId dataDm368SetGParams$CmdId0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.66 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.66(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcAircraftType dataRcSetAppSpecialControl$RcAircraftType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.47 implements DJIDataCallBack {
            final RcAircraftType mcA;
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.47(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, RcAircraftType dataRcSetAppSpecialControl$RcAircraftType0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(this.mcA);
                }
            }
        }

    }

    @Action("connectToMaster")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Credentials credentials0) {
        if(credentials0 != null && credentials0.getName() != null && credentials0.getPassword() != null) {
            if(!TextUtils.isEmpty(credentials0.getName()) && !TextUtils.isEmpty(credentials0.getPassword())) {
                if(!this.mcl) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
                    return;
                }
                RcModel dataRcGetSlaveList$RcModel0 = new RcModel();
                dataRcGetSlaveList$RcModel0.id = credentials0.getID();
                dataRcGetSlaveList$RcModel0.isOpen = true;
                dataRcGetSlaveList$RcModel0.name = credentials0.getName();
                dataRcGetSlaveList$RcModel0.password = Integer.parseInt(credentials0.getPassword());
                DataRcSetConnectMaster.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcGetSlaveList$RcModel0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                    final DJIRCAbstraction mcr;
                    final InnerCallback val$callback;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
                return;
            }
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    @Action("StartModePairing")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, RCMode rCMode0) {
        FreqMode dataRcSetFrequency$FreqMode0;
        switch(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.68.$SwitchMap$dji$common$remotecontroller$RCMode[rCMode0.ordinal()]) {
            case 1: 
            case 2: {
                dataRcSetFrequency$FreqMode0 = FreqMode.MasterEnter;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, dataRcSetFrequency$FreqMode0);
                return;
            }
            case 3: 
            case 4: {
                dataRcSetFrequency$FreqMode0 = FreqMode.SlaveEnter;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, dataRcSetFrequency$FreqMode0);
                return;
            }
            default: {
                dataRcSetFrequency$FreqMode0 = FreqMode.Enter;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, dataRcSetFrequency$FreqMode0);
                return;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ResponseForGimbalControl responseForGimbalControl0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.mcq = new CalibrationStatusMergeGet();
        DJIEventBusUtil.register(this);
    }

    public void dA(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.26 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.26(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.27 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.27(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.28 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.28(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.29 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.29(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dE(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.30 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;
            final ArrayList val$result;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.30(DJIRCAbstraction dJIRCAbstraction0, ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dF(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.31 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.31(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.32 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.32(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dH(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.33 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.33(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dI(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.35 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;
            final ArrayList val$result;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.35(DJIRCAbstraction dJIRCAbstraction0, ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.36 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.36(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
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

    public void dK(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.37 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.37(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dL(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void dM(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.41 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.41(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIRemoteControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44 mcy;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44.1() {
                        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44.this = dJIRCAbstraction$440;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        RCMode rCMode0 = RCMode.find(((DataRcGetMaster)object0).getMode().value());
                        if(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44.this.val$callback != null) {
                            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.44.this.val$callback.onSuccess(rCMode0);
                        }
                    }
                }

            }
        }

    }

    @Getter("RcMasterSlaveOpen")
    public void dO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRemoteControllerKey("IsNarrowBandModuleConnected"), Boolean.valueOf(false))).booleanValue()) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJINarrowBandModuleError.NARROW_BAND_INSERTED);
            return;
        }
        new DataRcGetToggle().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void dP(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.46 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final DataRcSetAppSpecialControl mcz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.46(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataRcSetAppSpecialControl dataRcSetAppSpecialControl0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean dQE() {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return productType0 == ProductType.P34K || productType0 == ProductType.litchiS || productType0 == ProductType.litchiX;
    }

    public void dR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.49 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.49(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Integer integer0 = DataRcGetDialGain.getInstance().getGain();
                CallbackUtils.onSuccess(this.val$callback, integer0);
            }
        }

    }

    public void dS(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.50 implements DJIDataCallBack {
            final DataDm368GetGParams mcC;
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.50(DJIRCAbstraction dJIRCAbstraction0, DataDm368GetGParams dataDm368GetGParams0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected Class dSM() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
    }

    public void dT(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.53 implements DJIDataCallBack {
            final DataDm368GetGParams mcD;
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.53(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataDm368GetGParams dataDm368GetGParams0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dU(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.54 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.54(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dV(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.55 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.55(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                SecondaryVideoDisplayMode secondaryVideoDisplayMode0 = SecondaryVideoDisplayMode.find(DataDm368GetGParams.getInstance().getOutputMode());
                this.val$callback.onSuccess(secondaryVideoDisplayMode0);
            }
        }

    }

    protected String dVD() {
    }

    private void dVE() {
        FiveDButton hardwareState$FiveDButton0 = (FiveDButton)CacheHelper.AT("FiveDButton");
        TransformationSwitch hardwareState$TransformationSwitch0 = (TransformationSwitch)CacheHelper.AT("TransformationSwitch");
        Stick stick0 = (Stick)CacheHelper.AT("LeftStickValue");
        Stick stick1 = (Stick)CacheHelper.AT("RightStickValue");
        RightDial hardwareState$RightDial0 = (RightDial)CacheHelper.AT("RightDial");
        int v = CacheHelper.toInt(CacheHelper.AT("LeftDial"));
        FlightModeSwitch hardwareState$FlightModeSwitch0 = (FlightModeSwitch)CacheHelper.AT("FlightModeSwitchPosition");
        Button hardwareState$Button0 = (Button)CacheHelper.AT("CustomButton3");
        Button hardwareState$Button1 = (Button)CacheHelper.AT("GoHomeButton");
        Button hardwareState$Button2 = (Button)CacheHelper.AT("RecordButton");
        Button hardwareState$Button3 = (Button)CacheHelper.AT("ShutterButton");
        Button hardwareState$Button4 = (Button)CacheHelper.AT("PlaybackButton");
        Button hardwareState$Button5 = (Button)CacheHelper.AT("PauseButton");
        Button hardwareState$Button6 = (Button)CacheHelper.AT("CustomButton1");
        Button hardwareState$Button7 = (Button)CacheHelper.AT("FunctionButton");
        Button hardwareState$Button8 = (Button)CacheHelper.AT("CustomButton2");
        Button hardwareState$Button9 = (Button)CacheHelper.AT("MenuButton");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new dji.common.remotecontroller.HardwareState.Builder().transformationSwitch(hardwareState$TransformationSwitch0).c1Button(hardwareState$Button6).c2Button(hardwareState$Button8).c3Button(hardwareState$Button0).fiveDButton(hardwareState$FiveDButton0).flightModeSwitch(hardwareState$FlightModeSwitch0).functionButton(hardwareState$Button7).leftStick(stick0).rightStick(stick1).leftDial(v).rightDial(hardwareState$RightDial0).menuButton(hardwareState$Button9).goHomeButton(hardwareState$Button1).pauseButton(hardwareState$Button5).playbackButton(hardwareState$Button4).recordButton(hardwareState$Button2).shutterButton(hardwareState$Button3).build(), this.Bf("HardwareState"));
    }

    protected boolean dVF() {
    }

    protected void dVG() {
    }

    private void dVH() {
    }

    protected boolean dVI() {
    }

    protected boolean dVJ() {
    }

    protected boolean dVK() {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return productType0 == ProductType.Pomato || productType0 == ProductType.Potato;
    }

    protected void dVL() {
    }

    protected boolean dVM() {
    }

    public void dW(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.56 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.56(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dX(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.57 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.57(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.58 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.58(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("SecondaryVideoOSDBottomMargin")
    public void dZ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            DataDm368GetGParams dataDm368GetGParams0 = DataDm368GetGParams.getInstance();
            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.59 dJIRCAbstraction$590 = new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIRCAbstraction mcr;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    DJIError dJIError0 = DJIError.getDJIError(ccode0);
                    this.val$callback.onFails(dJIError0);
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            };
            dataDm368GetGParams0.setType(this.dVM()).start(dJIRCAbstraction$590);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    protected boolean dec() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        if(DataRcGetPushParams.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushParams.getInstance());
        }
        if(DataRcGetPushGpsInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushGpsInfo.getInstance());
        }
        if(DataRcGetPushBatteryInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushBatteryInfo.getInstance());
        }
        if(DataRcGetPushFollowFocus.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushFollowFocus.getInstance());
        }
        if(DataRcGetPushFollowFocus2.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushFollowFocus2.getInstance());
        }
        if(DataOsdGetPushCheckStatus.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOsdGetPushCheckStatus.getInstance());
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dVD(), "DisplayName");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new String[]{"StickMapping"});
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isMultiDevicePairingSupported()), "isMultiDevicePairingSupported");
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void dj(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.1 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.1(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    public void dk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.3 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.3(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("LeftDialGimbalControlAxis")
    public void dl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRcGetGimbalControlMode dataRcGetGimbalControlMode0 = DataRcGetGimbalControlMode.getInstance();
        dataRcGetGimbalControlMode0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataRcGetGimbalControlMode0) {
            final DataRcGetGimbalControlMode mcB;
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void dm(int v, int v1) {
    }

    @Getter("AircraftMappingStyle")
    public void dm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRcGetControlMode.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void dn(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.10 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.10(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("Password")
    public void do(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRcGetPassword.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void dp(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.13 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.13(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dq(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.15 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.15(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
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

    public void dr(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.16 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final DataRcGetGimbalSpeed mcs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.16(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataRcGetGimbalSpeed dataRcGetGimbalSpeed0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                GimbalControlSpeedCoefficient gimbalControlSpeedCoefficient0 = new GimbalControlSpeedCoefficient(((int)(((short)this.mcs.getPitch()))), ((int)(((short)this.mcs.getRoll()))), ((int)(((short)this.mcs.getYaw()))));
                CallbackUtils.onSuccess(this.val$callback, gimbalControlSpeedCoefficient0);
            }
        }

    }

    public void ds(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.17 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.17(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dt(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.18 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.18(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RemoteControllerBAxisStatus")
    public void du(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.mcq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RemoteControllerBAxisStatus", new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void dv(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.21 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.21(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCAbstraction.this = dJIRCAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    public void dw(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.22 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.22(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RemoteControllerEAxisStatus")
    public void dx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.mcq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RemoteControllerEAxisStatus", new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void dy(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.24 implements DJISDKCacheCommonMergeCallback {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.24(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    @Getter("RemoteControllerGAxisStatus")
    public void dz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.mcq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RemoteControllerGAxisStatus", new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void ea(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.60 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.60(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void eb(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.61 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.61(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                SecondaryVideoOSDUnit secondaryVideoOSDUnit0 = DataDm368GetGParams.getInstance().getUnit() ? SecondaryVideoOSDUnit.METRIC : SecondaryVideoOSDUnit.IMPERIAL;
                this.val$callback.onSuccess(secondaryVideoOSDUnit0);
            }
        }

    }

    public void ec(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.62 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.62(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ed(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.63 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.63(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ee(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.64 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.64(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                this.val$callback.onFails(dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("LiveViewSimultaneousOutputEnabled")
    public void ef(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            DataDm368GetGParams dataDm368GetGParams0 = DataDm368GetGParams.getInstance();
            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.65 dJIRCAbstraction$650 = new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIRCAbstraction mcr;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            };
            dataDm368GetGParams0.setType(this.dVM()).start(dJIRCAbstraction$650);
        }
    }

    public void eg(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.67 implements DJIDataCallBack {
            final DJIRCAbstraction mcr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.67(DJIRCAbstraction dJIRCAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean isMultiDevicePairingSupported() {
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCheckStatus dataOsdGetPushCheckStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushBatteryInfo dataRcGetPushBatteryInfo0) {
        if(((this instanceof DJIRCRM500Abstraction)) && !this.dVF()) {
            return;
        }
        this.dVG();
        this.mcp = new ChargeRemaining(dataRcGetPushBatteryInfo0.getBatteryVolume(), dataRcGetPushBatteryInfo0.getBattery(), dataRcGetPushBatteryInfo0.isCharging());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mcp, this.Bf("ChargeRemaining"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataRcGetPushBatteryInfo0.getSecondeBattery()), this.Bf("SecondChargeRemaining"));
        this.dVL();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushFollowFocus2 dataRcGetPushFollowFocus20) {
        if(dataRcGetPushFollowFocus20.isGetted()) {
            if(this.lLc == -1L) {
                this.lLe = new TimerTask() {
                    final DJIRCAbstraction mcr;

                    @Override
                    public void run() {
                    }
                };
                this.lLd = new Timer();
                this.lLd.schedule(this.lLe, 0L, 2000L);
            }
            this.lLc = System.currentTimeMillis();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataRcGetPushFollowFocus20.getCurCtrlStatus() == 1), this.Bf("FocusControllerIsWorking"));
            this.dm(dataRcGetPushFollowFocus20.getCtrlType().value(), dataRcGetPushFollowFocus20.getCtrlDirection().value());
            this.dVH();
        }
    }

    public void onEvent3BackgroundThread(DataRcGetPushFollowFocus dataRcGetPushFollowFocus0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushGpsInfo dataRcGetPushGpsInfo0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushRcCustomButtonsStatus dataRcGetPushRcCustomButtonsStatus0) {
        if(this.lKZ.getFiveDButton().isPresent()) {
            FiveDButtonDirection hardwareState$FiveDButtonDirection0 = FiveDButtonDirection.MIDDLE;
            FiveDButtonDirection hardwareState$FiveDButtonDirection1 = FiveDButtonDirection.MIDDLE;
            if(dataRcGetPushRcCustomButtonsStatus0.isUp()) {
                hardwareState$FiveDButtonDirection0 = FiveDButtonDirection.POSITIVE;
            }
            if(dataRcGetPushRcCustomButtonsStatus0.isDown()) {
                hardwareState$FiveDButtonDirection0 = FiveDButtonDirection.NEGATIVE;
            }
            if(dataRcGetPushRcCustomButtonsStatus0.isLeft()) {
                hardwareState$FiveDButtonDirection1 = FiveDButtonDirection.NEGATIVE;
            }
            if(dataRcGetPushRcCustomButtonsStatus0.isRight()) {
                hardwareState$FiveDButtonDirection1 = FiveDButtonDirection.POSITIVE;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FiveDButton(dataRcGetPushRcCustomButtonsStatus0.isPressed(), this.lKZ.getFiveDButton().isPresent(), hardwareState$FiveDButtonDirection0, hardwareState$FiveDButtonDirection1), this.Bf("FiveDButton"));
        }
        this.dVE();
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction.68 {
        static final int[] $SwitchMap$dji$common$remotecontroller$RCMode;
        static final int[] mcE;

        static {
        }
    }

}

