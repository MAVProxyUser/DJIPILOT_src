package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.flightcontroller.CompassSensorState;
import dji.common.flightcontroller.CompassState;
import dji.common.flightcontroller.ConnectionFailSafeBehavior;
import dji.common.flightcontroller.DJIMultiLEDControlMode;
import dji.common.flightcontroller.FlightOrientationMode;
import dji.common.flightcontroller.GoHomeExecutionState;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.RemoteControllerFlightMode;
import dji.common.flightcontroller.UrgentStopMotorMode;
import dji.common.flightcontroller.VisionLandingProtectionState;
import dji.common.flightcontroller.adsb.AirSenseDirection;
import dji.common.flightcontroller.imu.CalibrationState;
import dji.common.flightcontroller.imu.IMUState;
import dji.common.flightcontroller.imu.SensorState;
import dji.common.flightcontroller.simulator.InitializationData;
import dji.common.flightcontroller.simulator.SimulatorWindData;
import dji.common.flightcontroller.virtualstick.FlightControlData;
import dji.common.flightcontroller.virtualstick.FlightCoordinateSystem;
import dji.common.flightcontroller.virtualstick.RollPitchControlMode;
import dji.common.flightcontroller.virtualstick.VerticalControlMode;
import dji.common.flightcontroller.virtualstick.YawControlMode;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.common.util.DJIParamMinMaxCapability;
import dji.internal.ExternalMotorInfo.RegisterInfo;
import dji.internal.ExternalMotorInfo.UnregisterInfo;
import dji.internal.PackInfo.ImuCoordinateTran;
import dji.internal.PackInfo.PackFactory;
import dji.internal.PackInfo.PackType;
import dji.internal.PackInfo;
import dji.log.DJILog;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.Data1860GetPushCheckStatus;
import dji.midware.data.model.P3.DataADSBGetPushAvoidanceAction;
import dji.midware.data.model.P3.DataADSBGetPushWarning;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataCommonSetGet1860TipsAudio.AudioSubCmd;
import dji.midware.data.model.P3.DataCommonSetGet1860TipsAudio;
import dji.midware.data.model.P3.DataEyeGetPushFlatCheck;
import dji.midware.data.model.P3.DataFlyc2GetWaypointInfo;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.P3.DataFlycDetection.SubCmdId;
import dji.midware.data.model.P3.DataFlycDetection;
import dji.midware.data.model.P3.DataFlycDownloadWayPointMissionMsg;
import dji.midware.data.model.P3.DataFlycFunctionControl.FLYC_COMMAND;
import dji.midware.data.model.P3.DataFlycFunctionControl;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycGetPlaneName;
import dji.midware.data.model.P3.DataFlycGetPushAvoid;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.midware.data.model.P3.DataFlycGetPushFlycInstallError;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushParamsByHash;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataFlycGetSetProductConfig;
import dji.midware.data.model.P3.DataFlycGetVoltageWarnning.WarnningLevel;
import dji.midware.data.model.P3.DataFlycNavigationSwitch.GS_COMMAND;
import dji.midware.data.model.P3.DataFlycPackPushInfo;
import dji.midware.data.model.P3.DataFlycPushRedundancyStatus;
import dji.midware.data.model.P3.DataFlycRegisterExternalMotorError;
import dji.midware.data.model.P3.DataFlycSetEscEcho.SetEchoCmd;
import dji.midware.data.model.P3.DataFlycSetEscEcho;
import dji.midware.data.model.P3.DataFlycSetGetVerPhone;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.model.P3.DataFlycStartIoc.IOCType;
import dji.midware.data.model.P3.DataFlycUnregisterExternalMotorError;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataSimulatorConnectHeartPacket;
import dji.midware.data.model.P3.DataSimulatorGetPushConnectHeartPacket;
import dji.midware.data.model.P3.DataSimulatorGetPushFlightStatusParams;
import dji.midware.data.model.P3.DataSimulatorGetPushMainControllerReturnParams;
import dji.midware.data.model.P3.DataSimulatorRequestMainControllerParams;
import dji.midware.data.model.P3.DataSimulatorSetGetWind;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.pilot.flyforbid.sdk.SDKFlyZoneWarningState;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.MergeGetFlycParamInfo;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.MergeGetNewFlyParamInfo;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.MergeSetFlyParamInfo;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.DJICompletionHelper;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.ConfigRange;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class FlightControllerAbstraction extends DJISDKCacheHWAbstraction {
    class HeartPinTimerTask extends TimerTask {
        final FlightControllerAbstraction lVu;

        private HeartPinTimerTask(FlightControllerAbstraction flightControllerAbstraction0) {
        }

        HeartPinTimerTask(FlightControllerAbstraction flightControllerAbstraction0, dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.1 flightControllerAbstraction$10) {
        }

        @Override
        public void run() {
            if(FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu) != SimulatorInternalState.lVV && FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu) != SimulatorInternalState.lVT && FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu) != SimulatorInternalState.lVU) {
                return;
            }
            DataSimulatorConnectHeartPacket.getInstance().PA((FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu) == SimulatorInternalState.lVT ? 1 : 0)).start(new DJIDataCallBack() {
                final HeartPinTimerTask lVQ;

                {
                    HeartPinTimerTask.this = flightControllerAbstraction$HeartPinTimerTask0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    class RealNameSupportTimerTask extends TimerTask {
        final FlightControllerAbstraction lVu;
        int repeatTimes;

        RealNameSupportTimerTask(FlightControllerAbstraction flightControllerAbstraction0) {
        }

        @Override
        public void run() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SimulatorInternalState extends Enum {
        public static final enum SimulatorInternalState lVR;
        public static final enum SimulatorInternalState lVS;
        public static final enum SimulatorInternalState lVT;
        public static final enum SimulatorInternalState lVU;
        public static final enum SimulatorInternalState lVV;
        public static final enum SimulatorInternalState lVW;
        public static final enum SimulatorInternalState lVX;
        private static final SimulatorInternalState[] lVY;

        static {
        }

        private SimulatorInternalState(String s, int v) {
            super(s, v);
        }

        public static SimulatorInternalState valueOf(String s) {
        }

        public static SimulatorInternalState[] values() {
        }
    }

    private static final int AIRPORT_WARNING_MAX_HEIGHT;
    private static String TAG;
    private Handler.Callback callback;
    private DJIParamAccessListener connectionListener;
    private Handler handler;
    private static final int ifY;
    protected final String kJf;
    private static final int lEA;
    private static final int lEB;
    private static final int lEC;
    private static final int lED;
    private static final int lEE;
    private static final int lEF;
    private static final int lEG;
    private static final int lEH;
    private static final int lEN;
    private static final int lEO;
    private static final int lEP;
    private static final int lEQ;
    private CompassCalibrationState lET;
    private static final int lEu;
    private static final int lEv;
    private static final int lEw;
    private static final int lEx;
    private static final int lEy;
    private static final int lEz;
    private boolean lFb;
    private boolean lFu;
    private static int lUC;
    private static int lUD;
    private static int lUE;
    private static int lUF;
    private static int lUG;
    private static final int lUH;
    private static final int lUI;
    private static final int lUJ;
    private static final int lUK;
    private static final int lUL;
    private static final String lUM;
    private static final int lUN;
    private boolean lUO;
    private GoHomeExecutionState lUP;
    protected MergeGetFlycParamInfo lUQ;
    protected MergeGetNewFlyParamInfo lUR;
    private LocationCoordinate3D lUS;
    protected int lUT;
    protected int lUU;
    protected int lUV;
    protected int lUW;
    protected int lUX;
    private boolean lUY;
    private int lUZ;
    private SimulatorInternalState lVa;
    private Timer lVb;
    private DJILatLng lVc;
    private InitializationData lVd;
    private InnerCallback lVe;
    private InnerCallback lVf;
    private static final int lVg;
    private static final int lVh;
    private final String[] lVi;
    private final String[] lVj;
    private final String[] lVk;
    private static final String[] lVl;
    private final String[] lVm;
    private final String[] lVn;
    protected MergeSetFlyParamInfo lVo;
    private final String[] lVp;
    private DJIParamAccessListener lVq;
    private Timer lVr;
    private RealNameSupportTimerTask lVs;
    private DJICompletionHelper lVt;

    static {
    }

    public void A(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.92 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.92(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    protected CalibrationState Am(String s) {
    }

    public void B(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.94 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.94(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                Integer integer0 = ((Number)object0).intValue();
                CallbackUtils.onSuccess(this.val$callback, integer0);
            }
        }

    }

    @Getter("FlightControllerConfigHotpointMaxAcceleration")
    public void C(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lUR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("FlightControllerConfigHotpointMaxAcceleration", new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                Float float0 = ((Number)object0).floatValue();
                CallbackUtils.onSuccess(this.val$callback, float0);
            }
        });
    }

    public void Cc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.25 implements ParamInfoCallBack {
            final InnerCallback lPZ;
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.25(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("redundancyImuStatus")
    public void Ccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lUQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("g_status.topology_verify.user_interface.imu_status_0", new ParamInfoCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final InnerCallback lPZ;
            final FlightControllerAbstraction lVu;

            {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lPZ = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    @Getter("structGapTime")
    public void Cccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(this.lVp).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final InnerCallback lPZ;
            final FlightControllerAbstraction lVu;

            {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lPZ = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Ccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.22 implements ParamInfoCallBack {
            final InnerCallback lPZ;
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.22(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Getter("CompassState")
    public void Cccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(this.dUu()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final InnerCallback lPZ;
            final FlightControllerAbstraction lVu;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Ccccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.15 implements DJIDataCallBack {
            final DataFlycSetGetVerPhone hhJ;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.15(FlightControllerAbstraction flightControllerAbstraction0, DataFlycSetGetVerPhone dataFlycSetGetVerPhone0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RealNameSystemEnabled")
    public void Cccccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycDetection dataFlycDetection0 = new DataFlycDetection(null);
        dataFlycDetection0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubCmdId.GetDJIAppFlag).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataFlycDetection0) {
            final DataFlycDetection lVA;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Action("RealNameSystemEnabled")
    public void Ccccccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycDetection().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubCmdId.SetDJIAppFlag).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Cccccccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.12 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.12(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Ccccccccccc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.9 implements DJIDataCallBack {
            final DataFlycDetection lVA;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.9(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataFlycDetection dataFlycDetection0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void D(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.96 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.96(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    public void E(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.98 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.98(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void F(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void G(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void H(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.100 implements InnerCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.100(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private int Hk(int v) {
    }

    public void I(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private AirSenseDirection IIl(double f, double f1) {
    }

    public void Illlllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.31 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.31(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.20 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.20(FlightControllerAbstraction flightControllerAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.val$dcgv.getFirmVer(".");
                if(this.val$callback != null) {
                    if(!TextUtils.isEmpty(s)) {
                        this.val$callback.onSuccess(s);
                        return;
                    }
                    this.val$callback.onFails(DJIError.UNABLE_TO_GET_FIRMWARE_VERSION);
                }
            }
        }

    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.26 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.26(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = ((DataFlycActiveStatus)object0).getSN();
                String s1 = FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction.this, s, 0);
                CallbackUtils.onSuccess(this.val$callback, s1);
            }
        }

    }

    public void J(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.102 implements InnerCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.102(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                DJIParamMinMaxCapability dJIParamMinMaxCapability0 = new DJIParamMinMaxCapability(true, ((ConfigRange)object0).kKf, ((ConfigRange)object0).kKg);
                CallbackUtils.onSuccess(this.val$callback, dJIParamMinMaxCapability0);
            }
        }

    }

    public void K(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.104 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.104(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(CacheHelper.toInt(object0) == 2));
            }
        }

    }

    public void Kkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.119 implements InnerCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.119(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.99 implements DJIGetCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;
            final int val$value;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.99(FlightControllerAbstraction flightControllerAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.112 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final boolean lVw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.112(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(ccode0 == Ccode.INVALID_PARAM) {
                    DJILog.saveLog(("FlightControllerKeys tempLockMotors: ccode=" + ccode0.relValue() + ", cmd:" + this.lVw));
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.97 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.97(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.111 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final boolean lVw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.111(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lVw = z;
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

    @Setter("ConfigYawRateInNormal")
    public void Kkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lVo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ConfigYawRateInNormal", Integer.valueOf(v), new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    @Setter("upgrade_voice_open")
    public void Kkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonSetGet1860TipsAudio.getInstance().setAudioSubCmd((z ? AudioSubCmd.ENABLE_SOUND : AudioSubCmd.DISABLE_SOUND)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Setter("ConfigYawRateInAvoidance")
    public void Kkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lVo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ConfigYawRateInAvoidance", Integer.valueOf(v), new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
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

    public void Kkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.62 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.62(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.84 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.84(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.82 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.82(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    public void Kkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35 implements DJIDataCallBack {
            final int lUs;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35(FlightControllerAbstraction flightControllerAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35 lVD;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35.1() {
                        dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.35.this = flightControllerAbstraction$350;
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

    public void Kkkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.34 implements InnerCallback {
            final int lUs;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.34(FlightControllerAbstraction flightControllerAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                if((object0 instanceof Integer)) {
                    int v = this.lUs;
                    if(v > ((int)(((Integer)object0)))) {
                        CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.GO_HOME_ALTITUDE_HIGHER_THAN_MAX_FLIGHT_HEIGHT);
                        return;
                    }
                    this.lVu.Kkkkkkkkkkkkkkkkkkkkkkk(v, this.val$callback);
                }
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.70 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.70(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.66 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.66(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("MaxFlightRadiusEnabled")
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.advanced_function.radius_limit_enabled_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{((int)z)});
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.61 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.61(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("VirtualStickControlModeEnabled")
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwww(z, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Getter("ActivationTime")
    public void L(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("upgrade_voice_open")
    public void M(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonSetGet1860TipsAudio dataCommonSetGet1860TipsAudio0 = DataCommonSetGet1860TipsAudio.getInstance();
        dataCommonSetGet1860TipsAudio0.setAudioSubCmd(AudioSubCmd.GET_SOUND).start(new DJIDataCallBack(dataCommonSetGet1860TipsAudio0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCommonSetGet1860TipsAudio gtb;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Mm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Mmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.47 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.47(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Mmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.45 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.45(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Mmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.43 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.43(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    @Getter("ESCBeepingEnabled")
    public void Mmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetEscEcho dataFlycSetEscEcho0 = new DataFlycSetEscEcho();
        dataFlycSetEscEcho0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetEchoCmd.REQUEST_SOME).MD(0).start(new DJIDataCallBack(dataFlycSetEscEcho0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataFlycSetEscEcho lVE;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("AircraftName")
    public void Mmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycGetPlaneName.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = ((DataFlycGetPlaneName)object0).getName();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        });
    }

    public void Mmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.38 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.38(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Mmmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.32 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.32(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
                Float float0 = (float)(((float)DataOsdGetPushCommon.getInstance().getHeight()) / 10.0f);
                DJISDKCacheKey dJISDKCacheKey0 = FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, "HomePointAltitude");
                FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, float0, dJISDKCacheKey0);
                Double double0 = DataOsdGetPushCommon.getInstance().getLatitude();
                DJISDKCacheKey dJISDKCacheKey1 = FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, "HomeLocationLatitude");
                FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, double0, dJISDKCacheKey1);
                Double double1 = DataOsdGetPushCommon.getInstance().getLongitude();
                DJISDKCacheKey dJISDKCacheKey2 = FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, "HomeLocationLongitude");
                FlightControllerAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lVu, double1, dJISDKCacheKey2);
            }
        }

    }

    @Getter("FullSerialNumberHash")
    public void Mmmmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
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

    public void Mmmmmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.27 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.27(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void N(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void O(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.113 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.113(FlightControllerAbstraction flightControllerAbstraction0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    private boolean O0000000000(double f, double f1) {
    }

    public void P(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.114 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.114(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lVx = s;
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

    public void Q(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.115 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.115(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lVx = s;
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

    @Getter("LastAircraftTotalFlightDuration")
    public void R(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        String s = this.dUA() ? "g_status.user_info.statistical_info_new_last.total_motor_start_time_new_0" : "g_status.user_info.statistical_info_last.total_motor_start_time_0";
        new DataFlycGetParams().setInfos(new String[]{s}).start(new DJIDataCallBack(s, dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("LastAircraftTotalFlightTimes")
    public void S(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        String s = this.dUA() ? "g_status.user_info.statistical_info_new_last.total_fly_times_new_0" : "g_status.user_info.statistical_info_last.total_fly_times_0";
        new DataFlycGetParams().setInfos(new String[]{s}).start(new DJIDataCallBack(s, dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void T(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.118 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final String lVx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.118(FlightControllerAbstraction flightControllerAbstraction0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(this.lVx);
                if(paramInfo0 != null) {
                    double f = paramInfo0.value.doubleValue();
                    CallbackUtils.onSuccess(this.val$callback, Double.valueOf(f));
                    return;
                }
                DJIError dJIError0 = DJIError.getDJIError(Ccode.INVALID_PARAM);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    public void U(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.120 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.120(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Www(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.53 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.53(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.41 implements DJIDataCallBack {
            final DataFlycSetEscEcho lVE;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.41(FlightControllerAbstraction flightControllerAbstraction0, DataFlycSetEscEcho dataFlycSetEscEcho0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("NoviceModeEnabled")
    public void Wwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.novice_cfg.novice_func_enabled_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{((int)z)});
        dataFlycSetParams0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.class));
    }

    public void Wwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("AutoLanding")
    public void Wwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_COMMAND.AUTO_LANDING, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void Wwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.46 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.46(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.101 implements DJIGetCallback {
            final FlightControllerAbstraction lVu;
            final float lVv;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.101(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lVv = f;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.89 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.89(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.87 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.87(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.85 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.85(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29 implements DJIDataCallBack {
            final DataCommonActiveGetVer bGV;
            final DJIDataCallBack jkz;
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29(FlightControllerAbstraction flightControllerAbstraction0, DataCommonActiveGetVer dataCommonActiveGetVer0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29.1 implements DJIDataCallBack {
                    final DataFlycActiveStatus bPl;
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29 lVC;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.29 flightControllerAbstraction$290, DataFlycActiveStatus dataFlycActiveStatus0) {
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


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.30 implements DJIDataCallBack {
            final DataFlycActiveStatus bHI;
            final DJIDataCallBack jkz;
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.30(FlightControllerAbstraction flightControllerAbstraction0, DJIDataCallBack dJIDataCallBack0, DataFlycActiveStatus dataFlycActiveStatus0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.jkz.onFailure(ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("AreaCode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!TextUtils.isEmpty(s) && s.length() <= 2) {
            DataFlycGetSetProductConfig.getInstance().setAreaCode(s).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final FlightControllerAbstraction lVu;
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
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(Ccode.INVALID_PARAM));
        }
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        flightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    @Setter("ConfigRTHInCurrentAltitude")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lVo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ConfigRTHInCurrentAltitude", Integer.valueOf(((int)CacheHelper.toBool(boolean0))), CallbackUtils.getFlightControllerDefaultMergeSetCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.10 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.10(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57 implements InnerCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57 lVL;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.57 flightControllerAbstraction$570) {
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


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.58 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.58(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static CompassState Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
        return flightControllerAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static RealNameSupportTimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
        return flightControllerAbstraction0.lVf;
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
        return flightControllerAbstraction0.AY(s);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0, int v) {
        SensorState sensorState0 = SensorState.find(DJIFlycParamInfoManager.read("g_config.fdi_sensor[2].gyr_stat_0").value.intValue());
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sensorState0, "g_config.fdi_sensor[1].gyr_bias_0");
        SensorState sensorState1 = SensorState.find(DJIFlycParamInfoManager.read("g_config.fdi_sensor[2].acc_stat_0").value.intValue());
        float f1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sensorState1, "g_config.fdi_sensor[1].acc_bias_0");
        int v1 = DJIFlycParamInfoManager.read("g_status.acc_gyro[2].cali_cnt_0").value.byteValue();
        if(v <= 0) {
            v = v1;
        }
        CalibrationState calibrationState0 = this.Am("g_status.acc_gyro[2].state_0");
        boolean z = false;
        Builder dJISDKCacheKey$Builder0 = new Builder().Bt("FlightController").TQ(0).Bu("Imu").TR(2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sensorState0, dJISDKCacheKey$Builder0.Bv("IMUStateGyroscopeState").dXB());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sensorState1, dJISDKCacheKey$Builder0.Bv("IMUStateAcceleratorState").dXB());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), dJISDKCacheKey$Builder0.Bv("IMUStateCalibrationProgress").dXB());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(calibrationState0, dJISDKCacheKey$Builder0.Bv("IMUStateCalibrationState").dXB());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), dJISDKCacheKey$Builder0.Bv("IMUStateGyroscopeValue").dXB());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f1), dJISDKCacheKey$Builder0.Bv("IMUStateAcceleratorValue").dXB());
        if(iMUState0 != null) {
            iMUState0.getSubIMUState()[2].setGyroscopeState(sensorState0);
            iMUState0.getSubIMUState()[2].setAccelerometerState(sensorState1);
            IMUState iMUState1 = iMUState0.getSubIMUState()[2];
            if(sensorState0 != SensorState.DISCONNECTED && sensorState1 != SensorState.DISCONNECTED) {
                z = true;
            }
            iMUState1.setIsConnected(z);
            iMUState0.getSubIMUState()[2].setCalibrationProgress(v);
            iMUState0.getSubIMUState()[2].setCalibrationState(calibrationState0);
            iMUState0.getSubIMUState()[2].setGyroscopeValue(f);
            iMUState0.getSubIMUState()[2].setAccelerometerValue(f1);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, int v) {
        flightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iMUState0, v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneType dataOsdGetPushCommon$DroneType0) {
        return dataOsdGetPushCommon$DroneType0 == DroneType.P4 || dataOsdGetPushCommon$DroneType0 == DroneType.wm220 || dataOsdGetPushCommon$DroneType0 == DroneType.Orange2 || dataOsdGetPushCommon$DroneType0 == DroneType.M200 || dataOsdGetPushCommon$DroneType0 == DroneType.M210 || dataOsdGetPushCommon$DroneType0 == DroneType.M210RTK || dataOsdGetPushCommon$DroneType0 == DroneType.PM420 || dataOsdGetPushCommon$DroneType0 == DroneType.PM420PRO || dataOsdGetPushCommon$DroneType0 == DroneType.PM420PRO_RTK || dataOsdGetPushCommon$DroneType0 == DroneType.Pomato || dataOsdGetPushCommon$DroneType0 == DroneType.Potato;
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SensorState sensorState0, String s) {
    }

    private RemoteControllerFlightMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcModeChannel dataOsdGetPushCommon$RcModeChannel0) {
        switch(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.121.gRk[dataOsdGetPushCommon$RcModeChannel0.ordinal()]) {
            case 1: {
                return RemoteControllerFlightMode.P;
            }
            case 2: {
                return RemoteControllerFlightMode.F;
            }
            case 3: {
                return RemoteControllerFlightMode.G;
            }
            case 4: {
                return RemoteControllerFlightMode.M;
            }
            case 5: {
                return RemoteControllerFlightMode.A;
            }
            case 6: {
                return RemoteControllerFlightMode.S;
            }
            case 7: {
                return RemoteControllerFlightMode.T;
            }
            default: {
                return RemoteControllerFlightMode.UNKNOWN;
            }
        }
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static SimulatorInternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
        return flightControllerAbstraction0.AY(s);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiLEDControlMode dJIMultiLEDControlMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.44 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.44(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.40 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.40(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    @Action("StartIMUCalibrationWithID")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.103 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.103(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalControlMode verticalControlMode0, RollPitchControlMode rollPitchControlMode0, YawControlMode yawControlMode0, FlightCoordinateSystem flightCoordinateSystem0, boolean z) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SensorState sensorState0, String s) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassSensorState compassSensorState0, String s) {
    }

    private FlightControlData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControlData flightControlData0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static SimulatorInternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, SimulatorInternalState flightControllerAbstraction$SimulatorInternalState0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WarnningLevel dataFlycGetVoltageWarnning$WarnningLevel0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.75 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.75(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.17 implements DJIDataCallBack {
            final int iSw;
            final IMUState lVB;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.17(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.18 implements DJIDataCallBack {
            final int iSw;
            final IMUState lVB;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.18(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.19 implements DJIDataCallBack {
            final IMUState lVB;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.19(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarnningLevel dataFlycGetVoltageWarnning$WarnningLevel0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.76 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.76(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GS_COMMAND dataFlycNavigationSwitch$GS_COMMAND0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.55 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.55(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, IMUState iMUState0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, GS_COMMAND dataFlycNavigationSwitch$GS_COMMAND0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerAbstraction flightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, IOCType dataFlycStartIoc$IOCType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72 implements InnerCallback {
            final IOCType lVN;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72(FlightControllerAbstraction flightControllerAbstraction0, IOCType dataFlycStartIoc$IOCType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72 lVO;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.72 flightControllerAbstraction$720) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        CallbackUtils.onFailure(this.lVO.val$callback, ccode0);
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.73 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.73(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, Number[] arr_number, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49 implements DJIDataCallBack {
            final Number[] lVF;
            final String[] lVG;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49(FlightControllerAbstraction flightControllerAbstraction0, Number[] arr_number, String[] arr_s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49 lVH;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49.1() {
                        dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.49.this = flightControllerAbstraction$490;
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


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.50 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.50(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, boolean z) {
        int[] arr_v = {0xFF, 0xFF};
        DataRcGetPushParams dataRcGetPushParams0 = DataRcGetPushParams.getInstance();
        if(FLYC_STATE.Manula == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 0;
        }
        else if(FLYC_STATE.Atti == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 1;
        }
        else if(FLYC_STATE.Atti_CL == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 1;
            arr_v[1] = 0;
        }
        else if(FLYC_STATE.Atti_Hover == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 1;
        }
        else if(FLYC_STATE.Atti_Limited == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 1;
        }
        else if(FLYC_STATE.AttiLangding == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 2;
        }
        else if(FLYC_STATE.AutoLanding == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 2;
        }
        else if(FLYC_STATE.AssitedTakeoff == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 3;
        }
        else if(FLYC_STATE.AutoTakeoff == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 3;
        }
        else if(FLYC_STATE.GoHome == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 4;
        }
        else if(FLYC_STATE.GPS_Atti == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
        }
        else if(FLYC_STATE.GPS_Blake == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
        }
        else if(FLYC_STATE.GPS_CL == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
            arr_v[1] = 0;
        }
        else if(FLYC_STATE.GPS_HomeLock == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
            arr_v[1] = 1;
        }
        else if(FLYC_STATE.GPS_HotPoint == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
            arr_v[1] = 2;
        }
        else if(FLYC_STATE.Hover == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 10;
        }
        else if(FLYC_STATE.Joystick == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 5;
        }
        else if(FLYC_STATE.NaviGo == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 6;
        }
        else if(FLYC_STATE.ClickGo == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 7;
        }
        else if(FLYC_STATE.NaviSubMode_Tracking == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 14;
        }
        else if(FLYC_STATE.NaviSubMode_Pointing == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 15;
        }
        else if(FLYC_STATE.SPORT == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 16;
        }
        else if(FLYC_STATE.NOVICE == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 17;
        }
        else if(FLYC_STATE.NaviSubMode_Draw == dataOsdGetPushCommon$FLYC_STATE0) {
            arr_v[0] = 18;
        }
        switch(arr_v[0]) {
            case 1: {
                int v = DataOsdGetPushCommon.getInstance().getModeChannel().value();
                if(DataOsdGetPushHome.getInstance().isMultipleModeOpen()) {
                    switch(v) {
                        case 0: 
                        case 2: {
                            arr_v[0] = 8;
                        }
                    }
                }
                else {
                    arr_v[0] = 8;
                }
                break;
            }
            case 10: {
                if(z) {
                    arr_v[0] = 9;
                }
            }
        }
        switch(arr_v[0]) {
            case 8: 
            case 9: 
            case 10: {
                break;
            }
            default: {
                return arr_v;
            }
        }
        if(dataRcGetPushParams0.getMode() == 2) {
            arr_v[0] += 3;
        }
        return arr_v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionFailSafeBehavior connectionFailSafeBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.37 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.37(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOrientationMode flightOrientationMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51 implements InnerCallback {
            final FlightOrientationMode lVI;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51(FlightOrientationMode flightOrientationMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.lVI = flightOrientationMode0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51 lVJ;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.51 flightControllerAbstraction$510) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UrgentStopMotorMode urgentStopMotorMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimulatorWindData simulatorWindData0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.6 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.6(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.33 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.33(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_COMMAND dataFlycFunctionControl$FLYC_COMMAND0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.77 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.77(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InitializationData initializationData0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, FlightControlData flightControlData0, VerticalControlMode verticalControlMode0, RollPitchControlMode rollPitchControlMode0, YawControlMode yawControlMode0, FlightCoordinateSystem flightCoordinateSystem0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, RegisterInfo externalMotorInfo$RegisterInfo0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.108 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.108(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataFlycRegisterExternalMotorError)object0).isSuccess()) {
                    RegisterInfo externalMotorInfo$RegisterInfo0 = new dji.internal.ExternalMotorInfo.RegisterInfo.Builder().FV(((DataFlycRegisterExternalMotorError)object0).getId()).h(((DataFlycRegisterExternalMotorError)object0).getRequestId()).FW(((DataFlycRegisterExternalMotorError)object0).cUW()).FX(((DataFlycRegisterExternalMotorError)object0).cUX()).cUZ();
                    CallbackUtils.onSuccess(this.val$callback, externalMotorInfo$RegisterInfo0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UnregisterInfo externalMotorInfo$UnregisterInfo0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.109 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.109(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataFlycUnregisterExternalMotorError)object0).isSuccess()) {
                    Integer integer0 = ((DataFlycUnregisterExternalMotorError)object0).duA();
                    CallbackUtils.onSuccess(this.val$callback, integer0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ArrayList arrayList0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.110 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.110(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, byte[] arr_b) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.56 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.56(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheStoreLayer0);
        IntelligentFlightAssistantAbstraction intelligentFlightAssistantAbstraction0 = this.ded();
        if(intelligentFlightAssistantAbstraction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intelligentFlightAssistantAbstraction0, "IntelligentFlightAssistant", 0, dJISDKCacheStoreLayer0);
        }
        RTKAbstraction rTKAbstraction0 = this.dUi();
        if(rTKAbstraction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKAbstraction0, "RTK", 0, dJISDKCacheStoreLayer0);
        }
        VirtualFenceAbstraction virtualFenceAbstraction0 = this.dUl();
        if(virtualFenceAbstraction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(virtualFenceAbstraction0, "VirtualFence", 0, dJISDKCacheStoreLayer0);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.16 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.16(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Xx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.36 implements ParamInfoCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.36(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    public void Xxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.67 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.67(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Xxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.65 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.65(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Integer integer0 = DJIFlycParamInfoManager.read("g_config.flying_limit.max_height_0").value.intValue();
                CallbackUtils.onSuccess(this.val$callback, integer0);
            }
        }

    }

    public void Zz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.8 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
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

    public void Zzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Zzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.3 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.3(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void a(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52.1 implements InnerCallback {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52 lVK;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.52 flightControllerAbstraction$520) {
                    }

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    static String access$300() {
    }

    private void b(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.54 implements InnerCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.54(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void c(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void d(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.59 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.59(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
    }

    protected boolean dUA() {
    }

    protected void dUg() {
        this.lUU = 1;
        this.lUV = 1;
        DJISDKCacheKey dJISDKCacheKey0 = this.AY("IsLandingGearMovable");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isLandingGearMovable()), dJISDKCacheKey0);
        DJISDKCacheKey dJISDKCacheKey1 = this.AY("IsOnBoardSDKAvailable");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.dUh()), dJISDKCacheKey1);
        Boolean boolean0 = Boolean.valueOf(false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("isOnboardFChannelAvailable"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("RtkSupported"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.lUU), this.AY("ImuCount"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.lUV), this.AY("CompassCount"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("IntelligentFlightAssistantSupported"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("NeedLimitFlightHeight"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("isLandingConfirmationNeeded"));
        DJISDKCacheKey dJISDKCacheKey2 = this.AY("IsVirtualFenceSupported");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isVirtualFenceSupported()), dJISDKCacheKey2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, this.AY("isInLandingMode"));
        DJISDKCacheKey dJISDKCacheKey3 = this.AY("AccessLockerSupported");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.dUy()), dJISDKCacheKey3);
        DJISDKCacheKey dJISDKCacheKey4 = this.AY("IsPropellerCalibrationSupported");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isPropellerCalibrationSupported()), dJISDKCacheKey4);
    }

    protected boolean dUh() {
    }

    protected RTKAbstraction dUi() {
    }

    protected void dUj() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.2 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.2(FlightControllerAbstraction flightControllerAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void dUk() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.4 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.4(FlightControllerAbstraction flightControllerAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected VirtualFenceAbstraction dUl() {
    }

    private void dUm() {
    }

    private void dUn() {
    }

    private void dUo() {
    }

    private void dUp() {
    }

    protected void dUq() {
        this.dUv();
        this.dUt();
    }

    private String[] dUr() {
    }

    public void dUs() {
    }

    protected void dUt() {
    }

    private String[] dUu() {
    }

    private CompassState dUv() {
        CompassState compassState0 = new CompassState(this.lUV);
        if(this.lUV > 0) {
            CompassSensorState compassSensorState0 = CompassSensorState.find(DJIFlycParamInfoManager.read("g_config.fdi_sensor[0].mag_stat_0").value.intValue());
            int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compassSensorState0, "g_config.fdi_sensor[0].mag_over_0");
            compassState0.getSubCompassStates()[0].setSensorState(compassSensorState0);
            compassState0.getSubCompassStates()[0].setSensorValue(v);
        }
        if(this.lUV > 1) {
            CompassSensorState compassSensorState1 = CompassSensorState.find(DJIFlycParamInfoManager.read("g_config.fdi_sensor[1].mag_stat_0").value.intValue());
            int v1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compassSensorState1, "g_config.fdi_sensor[1].mag_over_0");
            compassState0.getSubCompassStates()[1].setSensorState(compassSensorState1);
            compassState0.getSubCompassStates()[1].setSensorValue(v1);
        }
        if(this.lUV > 2) {
            CompassSensorState compassSensorState2 = CompassSensorState.find(DJIFlycParamInfoManager.read("g_config.fdi_sensor[2].mag_stat_0").value.intValue());
            int v2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compassSensorState2, "g_config.fdi_sensor[2].mag_over_0");
            compassState0.getSubCompassStates()[2].setSensorState(compassSensorState2);
            compassState0.getSubCompassStates()[2].setSensorValue(v2);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(compassState0, "CompassState");
        return compassState0;
    }

    protected boolean dUw() {
    }

    protected boolean dUx() {
    }

    protected boolean dUy() {
    }

    private boolean dUz() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    protected abstract boolean dec();

    protected IntelligentFlightAssistantAbstraction ded() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    @Getter("TerrainFollowModeEnabled")
    public void e(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataOsdGetPushCommon.getInstance().getRecData() != null) {
            if(DataOsdGetPushCommon.getInstance().getFlycState().equals(FLYC_STATE.TERRAIN_TRACKING)) {
                CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Boolean.valueOf(true));
                return;
            }
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Boolean.valueOf(false));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void f(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.60 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.60(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    @Action("CompassStartCalibration")
    public void g(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_COMMAND.Calibration, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    private float get(DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0, int v) {
    }

    public void h(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void i(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean isLandingGearMovable() {
    }

    private boolean isOldMC() {
    }

    protected boolean isPropellerCalibrationSupported() {
    }

    protected boolean isVirtualFenceSupported() {
        return false;
    }

    public void j(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.63 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.63(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void k(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.64 implements DJIDataCallBack {
            final int lVM;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.64(FlightControllerAbstraction flightControllerAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("MaxFlightRadiusRange")
    public void l(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Integer integer0 = (int)15;
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, (DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(null) ? new DJIParamMinMaxCapability(true, integer0, ((int)100)) : new DJIParamMinMaxCapability(true, integer0, ((int)8000))));
    }

    public void m(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.69 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.69(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = DJIFlycParamInfoManager.read("g_config.advanced_function.radius_limit_enabled_0").value.intValue() == 1;
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        }

    }

    public void n(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void o(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.71 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.71(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(Data1860GetPushCheckStatus data1860GetPushCheckStatus0) {
        if(data1860GetPushCheckStatus0.isGetted()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(data1860GetPushCheckStatus0.isSystemUpgradeAbnormal()), this.AY("IsSystemUpgradeAbnormal"));
        }
    }

    public void onEvent3BackgroundThread(DataADSBGetPushAvoidanceAction dataADSBGetPushAvoidanceAction0) {
    }

    public void onEvent3BackgroundThread(DataADSBGetPushWarning dataADSBGetPushWarning0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushAvoid dataFlycGetPushAvoid0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataFlycGetPushAvoid0.isVisualSensorEnable()), this.AY("IsVisionSensorEnable"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataFlycGetPushAvoid0.isVisualSensorWork()), this.AY("IswaypointProtocol"));
    }

    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushFlycInstallError dataFlycGetPushFlycInstallError0) {
        Integer integer0 = (int)2;
        if(dataFlycGetPushFlycInstallError0.getYawInstallErrorLevel() >= 2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, this.AY("DeviceInstallErrorYaw"));
        }
        if(dataFlycGetPushFlycInstallError0.getRollInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getPitchInstallErrorLevel() >= 2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, this.AY("DeviceInstallErrorMassCenter"));
        }
        if(dataFlycGetPushFlycInstallError0.getGyroXInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getGyroYInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getGyroZInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getAccXInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getAccYInstallErrorLevel() >= 2 || dataFlycGetPushFlycInstallError0.getAccZInstallErrorLevel() >= 2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, this.AY("DeviceInstallErrorVibration"));
        }
        if(dataFlycGetPushFlycInstallError0.getThrustInstallErrorLevel() >= 2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, this.AY("DeviceInstallErrorHoverThrustLow"));
        }
    }

    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycPackPushInfo dataFlycPackPushInfo0) {
        if(dataFlycPackPushInfo0.isGetted()) {
            PackType packInfo$PackType0 = PackType.fromPackId(dataFlycPackPushInfo0.getPackId());
            PackInfo packInfo0 = PackFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(packInfo$PackType0);
            if(packInfo0 == null) {
                return;
            }
            packInfo0.parse(dataFlycPackPushInfo0.getData());
            switch(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.121.jka[packInfo$PackType0.ordinal()]) {
                case 1: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(packInfo0, this.AY("WayPointGimbal"));
                    return;
                }
                case 2: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((ImuCoordinateTran)packInfo0).jkb), this.AY("ImuCoordinateTran"));
                    return;
                }
                case 3: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(packInfo0, this.AY("UserFlightInfo"));
            return;
        }
    }

    public void onEvent3BackgroundThread(DataFlycPushRedundancyStatus dataFlycPushRedundancyStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataSimulatorGetPushConnectHeartPacket dataSimulatorGetPushConnectHeartPacket0) {
        if(this.lVa == SimulatorInternalState.lVT) {
            this.lVa = SimulatorInternalState.lVU;
            DataSimulatorRequestMainControllerParams.getInstance().start(null);
        }
    }

    public void onEvent3BackgroundThread(DataSimulatorGetPushFlightStatusParams dataSimulatorGetPushFlightStatusParams0) {
    }

    public void onEvent3BackgroundThread(DataSimulatorGetPushMainControllerReturnParams dataSimulatorGetPushMainControllerReturnParams0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.7 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.7(FlightControllerAbstraction flightControllerAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void onEvent3BackgroundThread(DataSimulatorSetGetWind dataSimulatorSetGetWind0) {
    }

    public void onEvent3BackgroundThread(SDKFlyZoneWarningState sDKFlyZoneWarningState0) {
    }

    @Action("confirmLanding")
    public void p(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        VisionLandingProtectionState visionLandingProtectionState0 = VisionLandingProtectionState.find(DataEyeGetPushFlatCheck.getInstance().getFlatStatus().value());
        if(!visionLandingProtectionState0.equals(VisionLandingProtectionState.ANALYZING) && !visionLandingProtectionState0.equals(VisionLandingProtectionState.NOT_SAFE_TO_LAND)) {
            DataFlycFunctionControl.getInstance().setCommand(FLYC_COMMAND.ForceLanding).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        DataFlycFunctionControl.getInstance().setCommand(FLYC_COMMAND.ForceLanding2).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void q(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.74 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.74(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    public void r(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void s(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.78 implements DJIDataCallBack {
            final DataFlycDownloadWayPointMissionMsg jEF;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.78(FlightControllerAbstraction flightControllerAbstraction0, DataFlycDownloadWayPointMissionMsg dataFlycDownloadWayPointMissionMsg0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.jEF.getResult() == 0) {
                    Float float0 = this.jEF.getIdleSpeed();
                    CallbackUtils.onSuccess(this.val$callback, float0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void sometimesNaive(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void t(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.79 implements DJIDataCallBack {
            final DataFlyc2GetWaypointInfo lVP;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.79(FlightControllerAbstraction flightControllerAbstraction0, DataFlyc2GetWaypointInfo dataFlyc2GetWaypointInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void tooSimple(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void tooYoung(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.48 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.48(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJICompletionHelper.getInstance().eS(this.val$callback);
            }
        }

    }

    public void u(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.80 implements DJIDataCallBack {
            final DataFlyc2GetWaypointInfo lVP;
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.80(FlightControllerAbstraction flightControllerAbstraction0, DataFlyc2GetWaypointInfo dataFlyc2GetWaypointInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lVP.getResult() == 0) {
                    Integer integer0 = this.lVP.getMaxWaypointNum();
                    CallbackUtils.onSuccess(this.val$callback, integer0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void v(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.81 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.81(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void w(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.83 implements DJIDataCallBack {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.83(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void x(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.86 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.86(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                Float float0 = ((Number)object0).floatValue();
                CallbackUtils.onSuccess(this.val$callback, float0);
            }
        }

    }

    public void y(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.88 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.88(FlightControllerAbstraction flightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                Float float0 = ((Number)object0).floatValue();
                CallbackUtils.onSuccess(this.val$callback, float0);
            }
        }

    }

    public void z(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.90 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerAbstraction lVu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.90(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerAbstraction.this = flightControllerAbstraction0;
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

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.121 {
        static final int[] gRk;
        static final int[] jka;
        static final int[] lKt;
        static final int[] lVy;
        static final int[] lVz;

        static {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.1 implements Handler.Callback {
        final FlightControllerAbstraction lVu;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.1(FlightControllerAbstraction flightControllerAbstraction0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.5 implements DJIParamAccessListener {
        final FlightControllerAbstraction lVu;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction.5(FlightControllerAbstraction flightControllerAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

