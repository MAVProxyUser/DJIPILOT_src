package dji.internal.diagnostics;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vividsolutions.jts.util.CollectionUtil;
import dji.common.flightcontroller.NavigationSystemError.Component;
import dji.common.flightcontroller.NavigationSystemError;
import dji.common.product.Model;
import dji.internal.logics.SalesStrategicLogic.SalesStrategy;
import dji.internal.util.Util;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataFlyc2GetPushRtkAbnormalStatus;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.data.model.P3.DataOsdGetPushCommon.IMU_INITFAIL_REASON;
import dji.midware.data.model.P3.DataOsdGetPushCommon.MotorFailReason;
import dji.midware.data.model.P3.DataOsdGetPushCommon.MotorStartFailedCause;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.sdk.SDKUtils;
import dji.sdk.base.BaseProduct;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlightControllerOsdDiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean gDP;
    private boolean juA;
    private boolean juB;
    private boolean juC;
    private boolean juD;
    private boolean juE;
    private boolean juF;
    private boolean juG;
    private boolean juH;
    private boolean juI;
    private boolean juJ;
    private boolean juK;
    private boolean juL;
    private boolean juM;
    private boolean juN;
    private boolean juO;
    private boolean juP;
    private boolean juQ;
    private boolean juR;
    private boolean juS;
    private int juT;
    private int juU;
    private int juV;
    private MotorStartFailedCause juW;
    private MotorStartFailedCause juX;
    private MotorStartFailedCause juY;
    private MotorStartFailedCause juZ;
    private static final int juv;
    private FlightControllerSelfCheckDiagnosticsHandler juw;
    private HandlerThread jux;
    private Handler juy;
    private boolean juz;
    private MotorFailReason jva;
    private MotorFailReason jvb;
    private int jvc;
    private int jvd;
    private volatile int jve;
    private static final int jvf;
    private volatile int jvg;
    private static final String[] jvh;
    private long lastUpdateTime;
    private Handler mHandler;

    static {
    }

    public FlightControllerOsdDiagnosticsHandler(FlightControllerSelfCheckDiagnosticsHandler flightControllerSelfCheckDiagnosticsHandler0, DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    private boolean Gt(int v) {
    }

    private String Wwwwwwwwwww(ArrayList arrayList0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
        return flightControllerOsdDiagnosticsHandler0.juU;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, int v) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, int v) {
        flightControllerOsdDiagnosticsHandler0.jvg = v;
        return v;
    }

    private DJIDiagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMU_INITFAIL_REASON dataOsdGetPushCommon$IMU_INITFAIL_REASON0) {
        if(Util.getResouce() == null) {
            return null;
        }
        if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != null && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.None && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.MonitorError && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.ColletingData) {
            switch(dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.8.jvk[dataOsdGetPushCommon$IMU_INITFAIL_REASON0.ordinal()]) {
                case 1: {
                    String s = Util.getString("dji_check_fc_gyroscope_reason");
                    String s1 = Util.getString("dji_check_fc_gyroscope_data_error_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s, s1);
                }
                case 2: {
                    String s2 = Util.getString("dji_check_fc_accelerate_reason");
                    String s3 = Util.getString("dji_check_fc_accelerate_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s2, s3);
                }
                case 3: {
                    String s4 = Util.getString("dji_check_fc_compass_reason");
                    String s5 = Util.getString("dji_check_fc_compass_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s4, s5);
                }
                case 4: 
                case 5: 
                case 6: {
                    String s6 = Util.getString("dji_check_fc_barometer_reason");
                    String s7 = Util.getString("dji_check_fc_barometer_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s6, s7);
                }
                case 7: 
                case 8: {
                    String s8 = Util.getString("dji_check_fc_compass_error_reason");
                    String s9 = Util.getString("dji_check_fc_compass_error_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s8, s9);
                }
                case 9: 
                case 10: {
                    String s10 = Util.getString("dji_check_fc_imu_cali_error_reason");
                    String s11 = Util.getString("dji_check_fc_imu_cali_error_solution");
                    return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s10, s11);
                }
                case 11: 
                case 12: 
                case 13: 
                case 14: {
                    break;
                }
                default: {
                    return null;
                }
            }
            String s12 = Util.getString("dji_check_fc_aircraft_stationary_reason");
            String s13 = Util.getString("dji_check_fc_aircraft_stationary_solution");
            return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), dataOsdGetPushCommon$IMU_INITFAIL_REASON0.value(), s12, s13);
        }
        return null;
    }

    private DJIDiagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotorFailReason dataOsdGetPushCommon$MotorFailReason0) {
    }

    private DJIDiagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotorStartFailedCause dataOsdGetPushCommon$MotorStartFailedCause0, boolean z) {
        if(Util.getResouce() != null) {
            switch(dataOsdGetPushCommon$MotorStartFailedCause0.relValue()) {
                case 0x93: 
                case 0x94: {
                    return null;
                }
                default: {
                    int v = -1;
                    switch(dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.8.jvl[dataOsdGetPushCommon$MotorStartFailedCause0.ordinal()]) {
                        case 1: {
                            break;
                        }
                        case 2: {
                            v = this.gDP ? SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_tips_battery_ico_error_motorOn") : SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_tips_battery_ico_error");
                            break;
                        }
                        case 3: {
                            DJISDKCache.getInstance().getValue(KeyHelper.getFlightControllerKey("SalesStrategy"), null);
                            SalesStrategy salesStrategicLogic$SalesStrategy0 = (SalesStrategy)CacheHelper.AG("SalesStrategy");
                            v = salesStrategicLogic$SalesStrategy0 != null && salesStrategicLogic$SalesStrategy0.getStrategy() != 0 ? SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_flight_restriction_strategy_error") : SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_unknown_error");
                            break;
                        }
                        case 4: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_error");
                            break;
                        }
                        case 5: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_assistant_protected");
                            break;
                        }
                        case 6: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_device_locked");
                            break;
                        }
                        case 7: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_distance_limit");
                            break;
                        }
                        case 8: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_imu_need_calibration");
                            break;
                        }
                        case 9: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_imu_sn_error");
                            break;
                        }
                        case 10: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_imu_warming");
                            break;
                        }
                        case 11: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_calibrating");
                            break;
                        }
                        case 12: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_atti_error");
                            break;
                        }
                        case 13: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_novice_protected");
                            break;
                        }
                        case 14: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_cell_error");
                            break;
                        }
                        case 15: {
                            v = this.gDP ? SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_communite_error_motorOn") : SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_communite_error");
                            break;
                        }
                        case 16: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_seriou_low_voltage");
                            break;
                        }
                        case 17: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_seriou_low_power");
                            break;
                        }
                        case 18: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_low_voltage");
                            break;
                        }
                        case 19: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_output_insufficient");
                            break;
                        }
                        case 20: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_smart_low_to_land");
                            break;
                        }
                        case 21: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_not_ready");
                            break;
                        }
                        case 22: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_simulator_mode");
                            break;
                        }
                        case 23: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_pack_mode");
                            break;
                        }
                        case 24: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_attitude_limit");
                            break;
                        }
                        case 25: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_not_activated");
                            break;
                        }
                        case 26: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_in_fly_limit_zone");
                            break;
                        }
                        case 27: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_bias_limit");
                            break;
                        }
                        case 28: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_esc_error");
                            break;
                        }
                        case 29: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_imu_initing");
                            break;
                        }
                        case 30: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_upgrading");
                            break;
                        }
                        case 0x1F: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_simulator_run");
                            break;
                        }
                        case 0x20: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_imu_calibrating");
                            break;
                        }
                        case 33: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_large_tilt");
                            break;
                        }
                        case 34: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gyro_dead");
                            break;
                        }
                        case 35: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_accelerometer_dead");
                            break;
                        }
                        case 36: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_dead");
                            break;
                        }
                        case 37: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_barometer_dead");
                            break;
                        }
                        case 38: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_barometer_negative");
                            break;
                        }
                        case 39: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_mod_too_large");
                            break;
                        }
                        case 40: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gyro_bias_too_large");
                            break;
                        }
                        case 41: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_accelerometer_bias_too_large");
                            break;
                        }
                        case 42: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_noise_too_large");
                            break;
                        }
                        case 43: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_barometer_noise_too_large");
                            break;
                        }
                        case 44: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_fail_invalid_SN");
                            break;
                        }
                        case 45: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_flash_operation");
                            break;
                        }
                        case 46: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_GPS_disconnect");
                            break;
                        }
                        case 0x2F: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_SD_card_exception");
                            break;
                        }
                        case 0x30: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_IMU_disconnect");
                            break;
                        }
                        case 49: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_is_in_calibration");
                            break;
                        }
                        case 50: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_calibration_exception");
                            break;
                        }
                        case 51: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_calibration_unfinished");
                            break;
                        }
                        case 52: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_center_out_range");
                            break;
                        }
                        case 53: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_mapping_exception");
                            break;
                        }
                        case 54: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_aircraft_type_mismatch");
                            break;
                        }
                        case 55: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_some_module_not_configured");
                            break;
                        }
                        case 56: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gyro_acc_abnormal");
                            break;
                        }
                        case 57: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_baro_abnormal");
                            break;
                        }
                        case 58: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_compass_abnormal");
                            break;
                        }
                        case 59: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gps_abnormal");
                            break;
                        }
                        case 60: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_navigation_system_exception");
                            break;
                        }
                        case 61: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_device_topology_exception");
                            break;
                        }
                        case 62: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_RC_calibration_exception");
                            break;
                        }
                        case 0x3F: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_software_data_invalid");
                            break;
                        }
                        case 0x40: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_number_is_not_engouh");
                            break;
                        }
                        case 65: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_authentication_exception");
                            break;
                        }
                        case 66: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_communication_exception");
                            break;
                        }
                        case 67: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_voltage_difference_large");
                            break;
                        }
                        case 68: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_voltage_difference_very_large");
                            break;
                        }
                        case 69: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_version_mismatch");
                            break;
                        }
                        case 70: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_gyro_abnormal");
                            break;
                        }
                        case 71: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_pitch_no_data");
                            break;
                        }
                        case 72: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_roll_no_data");
                            break;
                        }
                        case 73: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_yaw_no_data");
                            break;
                        }
                        case 74: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_firm_is_updata");
                            break;
                        }
                        case 75: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_disorder");
                            break;
                        }
                        case 76: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_pitch_shock");
                            break;
                        }
                        case 77: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_roll_shock");
                            break;
                        }
                        case 78: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_gimbal_yaw_shock");
                            break;
                        }
                        case 0x4F: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_IMU_cali_success");
                            break;
                        }
                        case 80: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_rollover");
                            break;
                        }
                        case 81: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_motor_stuck");
                            break;
                        }
                        case 82: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_motor_unbalanced");
                            break;
                        }
                        case 83: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_motor_less_paddle");
                            break;
                        }
                        case 84: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_motor_start_error");
                            break;
                        }
                        case 85: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_motor_auto_takeoff_fail");
                            break;
                        }
                        case 86: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_battery_version_error");
                            break;
                        }
                        case 87: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_rtk_bad_signal");
                            break;
                        }
                        case 88: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_rtk_deviation");
                            break;
                        }
                        case 89: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_gimbal_is_calibrating");
                            break;
                        }
                        case 90: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_esc_calibrating_desc");
                            break;
                        }
                        case 91: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_gps_sign_invalid_desc");
                            break;
                        }
                        case 92: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_lock_by_app_desc");
                            break;
                        }
                        case 93: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_start_fly_height_error_desc");
                            break;
                        }
                        case 94: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_esc_version_not_match_desc");
                            break;
                        }
                        case 0x5F: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_imu_ori_not_match_desc");
                            break;
                        }
                        case 0x60: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_stop_by_app_desc");
                            break;
                        }
                        case 97: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_compass_imu_ori_not_match_desc");
                            break;
                        }
                        case 98: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_error_esc_echoing");
                            break;
                        }
                        case 99: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_install_error");
                            break;
                        }
                        case 100: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_aircraft_usb_connected");
                            break;
                        }
                        case 101: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_battery_embed_error");
                            break;
                        }
                        case 102: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_eagle_temp_too_high");
                            break;
                        }
                        case 103: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_throttle_rocker_not_middle");
                            break;
                        }
                        case 104: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_bsp_error");
                            break;
                        }
                        case 105: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_major_acc_gyro_change");
                            break;
                        }
                        case 106: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_rtk_yaw_not_fix");
                            break;
                        }
                        case 107: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_country_limit");
                            break;
                        }
                        default: {
                            v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_unknown_error");
                        }
                    }
                    if(v == SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_flight_restriction_strategy_error")) {
                        SalesStrategy salesStrategicLogic$SalesStrategy1 = (SalesStrategy)CacheHelper.AG("SalesStrategy");
                        String s = SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), v);
                        Locale locale0 = Locale.getDefault();
                        return new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_TAKEOFF_FAILED.value(), dataOsdGetPushCommon$MotorStartFailedCause0.relValue(), String.format(locale0, s, this.Wwwwwwwwwww(salesStrategicLogic$SalesStrategy1.getAreaCodes()), salesStrategicLogic$SalesStrategy1.getStrategy()), "");
                    }
                    String s1 = "";
                    if(dataOsdGetPushCommon$MotorStartFailedCause0 == MotorStartFailedCause.NS_ABNORMAL) {
                        int v1 = this.cZp();
                        if(v1 > 0) {
                            v = v1;
                        }
                        else {
                            NavigationSystemError navigationSystemError0 = (NavigationSystemError)CacheHelper.AG("NavigationSystemError");
                            if(navigationSystemError0 != null && navigationSystemError0.getComponent() != Component.UNKNOWN && navigationSystemError0.getComponent() != Component.NONE) {
                                s1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(navigationSystemError0);
                            }
                        }
                    }
                    if(v > 0) {
                        String s2 = SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), v);
                        String s3 = v == SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_fc_takeoff_failed_unknown_error") ? String.format(Locale.getDefault(), s2, dataOsdGetPushCommon$MotorStartFailedCause0.relValue()) : s2;
                        return z ? new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_MOTOR_START_ERROR.value(), dataOsdGetPushCommon$MotorStartFailedCause0.relValue(), s3, s1) : new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_TAKEOFF_FAILED.value(), dataOsdGetPushCommon$MotorStartFailedCause0.relValue(), s3, s1);
                    }
                }
            }
        }
        return null;
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationSystemError navigationSystemError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
    }

    private boolean aor() {
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        return dJIComponentManager$PlatformType0 == PlatformType.P4RTK || dJIComponentManager$PlatformType0 == PlatformType.P4M || dJIComponentManager$PlatformType0 == PlatformType.PM420PRO_RTK || dJIComponentManager$PlatformType0 == PlatformType.PM430PRO_RTK || dJIComponentManager$PlatformType0 == PlatformType.WM247;
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
        int v3;
        int v2;
        int v;
        if(Util.getResouce() == null) {
            return null;
        }
        List list0 = new ArrayList();
        if(this.juB) {
            String s = Util.getString("dji_check_fc_aircraft_warming_up_reason");
            String s1 = Util.getString("dji_check_fc_aircraft_warming_up_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_HEATING.value(), s, s1));
        }
        if((this.juz) && (this.juw == null || this.juw.cZh().size() <= 0)) {
            ((ArrayList)list0).add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMU_INITFAIL_REASON.find(this.juV)));
        }
        if(this.juA) {
            DJIDiagnostics dJIDiagnostics0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.juW, false);
            if(dJIDiagnostics0 != null) {
                ((ArrayList)list0).add(dJIDiagnostics0);
            }
        }
        if((this.juE) && !this.gDP) {
            DJIDiagnostics dJIDiagnostics1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.juY, true);
            if(dJIDiagnostics1 != null) {
                ((ArrayList)list0).add(dJIDiagnostics1);
            }
        }
        if(this.juC) {
            String s2 = Util.getString("dji_check_fc_compass_abnormal_reason");
            String s3 = Util.getString("dji_check_fc_compass_abnormal_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_COMPASS_ABNORMAL.value(), s2, s3));
        }
        switch(this.juT) {
            case 2: {
                String s4 = Util.getString("dji_check_fc_compass_abnormal_reason");
                String s5 = Util.getString("dji_check_fc_compass_abnormal_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_COMPASS_ABNORMAL.value(), s4, s5));
                break;
            }
            case 3: {
                BaseProduct baseProduct0 = DJISDKManager.getInstance().getProduct();
                if(baseProduct0 != null && (baseProduct0.isConnected())) {
                    if(baseProduct0.getModel() == Model.PHANTOM_4) {
                        String s6 = Util.getString("dji_check_fc_compass_install_direction_error_reason");
                        String s7 = Util.getString("dji_check_fc_compass_install_direction_error_solution");
                        ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_COMPASS_ABNORMAL.value(), s6, s7));
                    }
                    else {
                        String s8 = Util.getString("dji_check_fc_compass_interfered_reason");
                        String s9 = Util.getString("dji_check_fc_compass_interfered_solution");
                        ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_COMPASS_ABNORMAL.value(), s8, s9));
                    }
                }
                break;
            }
            case 4: {
                String s10 = Util.getString("dji_check_fc_compass_need_restart_reason");
                String s11 = Util.getString("dji_check_fc_compass_need_restart_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_COMPASS_NEED_RESTART.value(), s10, s11));
            }
        }
        if(this.juM) {
            if(this.jvc == 1) {
                String s12 = Util.getString("dji_check_fc_wrong_propeller_reason");
                String s13 = Util.getString("dji_check_fc_plateau_propeller_on_plain_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_USING_WRONG_PROPELLERS.value(), s12, s13));
            }
            else {
                String s14 = Util.getString("dji_check_fc_wrong_propeller_reason");
                String s15 = Util.getString("dji_check_fc_plain_propeller_on_plateau_solution");
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_USING_WRONG_PROPELLERS.value(), s14, s15));
            }
        }
        String s16 = "";
        if(this.juF) {
            String s17 = Util.getString("dji_check_fc_takeoff_flightaction_propeller_catapult");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.ON_SCREEN_DISPLAY, DJIDiagnosticsError.FLIGHT_CONTROLLER_NO_PROPELLER.value(), s17, ""));
        }
        if(this.jva != MotorFailReason.OTHER) {
            DJIDiagnostics dJIDiagnostics2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jva);
            if(dJIDiagnostics2 != null) {
                ((ArrayList)list0).add(dJIDiagnostics2);
            }
        }
        if((DataOnboardGetPushDualGimbals.getInstance().isGetted()) && (DataOnboardGetPushDualGimbals.getInstance().isGimbalLocateError())) {
            String s18 = Util.getString("fpv_tip_gimbal_locate_err");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.GIMBAL, DJIDiagnosticsError.GIMBAL_LOCATE_ERROR.value(), s18, ""));
        }
        DataFlyc2GetPushRtkAbnormalStatus dataFlyc2GetPushRtkAbnormalStatus0 = DataFlyc2GetPushRtkAbnormalStatus.getInstance();
        if(this.juG) {
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            if(dataFlyc2GetPushRtkAbnormalStatus0.isDisconnected()) {
                arrayList1.add("dji_check_rtk_disconnected");
            }
            else if((dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationSourceChanged()) || (dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationFell()) || (dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationMoving())) {
                if(dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationSourceChanged()) {
                    arrayList1.add("dji_check_rtk_base_station_source_changed");
                }
                if(dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationFell()) {
                    arrayList1.add("dji_check_rtk_base_station_fell");
                }
                if(dataFlyc2GetPushRtkAbnormalStatus0.isBaseStationMoving()) {
                    arrayList1.add("dji_check_rtk_base_station_moving");
                }
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isRTKVersionNotMatched()) {
                arrayList1.add("dji_check_rtk_version_error");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isResultExceedsLimitation()) {
                arrayList1.add("dji_check_rtk_result_exceeds_limitation");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isDataInvalid()) {
                arrayList1.add("dji_check_rtk_data_invalid");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isStuck()) {
                arrayList1.add("dji_check_rtk_stuck");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isPositionChangeRapidly()) {
                arrayList1.add("dji_check_rtk_position_change_rapidly");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isHeightDifferent()) {
                arrayList1.add("dji_check_rtk_height_different");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isRtkSpeedAndPositionNotMatched()) {
                arrayList1.add("dji_check_rtk_speed_and_position_not_matched");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isRtkHasBigDifferenceWithGps()) {
                arrayList1.add("dji_check_rtk_has_big_difference_with_gps");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isPositionChangedSlowlyWhenStill()) {
                arrayList1.add("dji_check_rtk_position_changed_slowly_when_still");
            }
            for(Object object0: arrayList1) {
                arrayList0.add(Integer.valueOf(SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), ((String)object0))));
            }
            switch(dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.8.jvj[dataFlyc2GetPushRtkAbnormalStatus0.getPositioningActionRequired().ordinal()]) {
                case 1: {
                    v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_solution_fly_with_cautious");
                    break;
                }
                case 2: {
                    v = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_solution_restart");
                    break;
                }
                default: {
                    v = 0;
                }
            }
            String s19 = v <= 0 ? "" : SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), v);
            for(Object object1: arrayList0) {
                String s20 = SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), ((Integer)object1).intValue());
                int v1 = dataFlyc2GetPushRtkAbnormalStatus0.getPositioningActionRequired().value();
                ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.RTK, DJIDiagnosticsError.RTK_POSITIONING_ERROR.value(), v1, s20, s19));
            }
        }
        if(this.juH) {
            if(dataFlyc2GetPushRtkAbnormalStatus0.isDisconnected()) {
                v2 = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_disconnected");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isRTKVersionNotMatched()) {
                v2 = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_version_error");
            }
            else if(dataFlyc2GetPushRtkAbnormalStatus0.isCourseNotMatched()) {
                v2 = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_course_not_matched");
            }
            else {
                v2 = DataFlyc2GetPushRtkAbnormalStatus.getInstance().isDataInvalid() ? SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_data_invalid") : 0;
            }
            if(v2 != 0) {
                switch(dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.8.jvj[dataFlyc2GetPushRtkAbnormalStatus0.getOrienteeringActionRequired().ordinal()]) {
                    case 1: {
                        v3 = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_solution_fly_with_cautious");
                        break;
                    }
                    case 2: {
                        v3 = SDKUtils.Illllllllllllllllllllllllll(DJISDKManager.getInstance().getContext(), "dji_check_rtk_solution_restart");
                        break;
                    }
                    default: {
                        v3 = 0;
                    }
                }
                String s21 = SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), v2);
                if(v3 > 0) {
                    s16 = SDKUtils.Illllllllllllllllll(DJISDKManager.getInstance().getContext(), v3);
                }
                if(!CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, -..Lambda.FlightControllerOsdDiagnosticsHandler.8zLu6Wplx5G3bISHIj3dCQbR-2s.INSTANCE).contains(s21)) {
                    int v4 = DataFlyc2GetPushRtkAbnormalStatus.getInstance().getOrienteeringActionRequired().value();
                    ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.RTK, DJIDiagnosticsError.RTK_ORIENTEERING_ERROR.value(), v4, s21, s16));
                }
            }
        }
        return list0;
    }

    private void cZn() {
        if(ServiceManager.getInstance().isConnected()) {
            new DataFlycGetParams().setInfos(FlightControllerOsdDiagnosticsHandler.jvh).start(new DJIDataCallBack() {
                final FlightControllerOsdDiagnosticsHandler jvi;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private void cZo() {
    }

    private int cZp() {

        class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.5 implements DJIDataCallBack {
            final FlightControllerOsdDiagnosticsHandler jvi;

            dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.5(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cZq() {

        class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.6 extends Handler {
            final FlightControllerOsdDiagnosticsHandler jvi;

            dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.6(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    private void cZr() {
    }

    private void cZs() {

        class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.7 implements DJIDataCallBack {
            final FlightControllerOsdDiagnosticsHandler jvi;

            dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.7() {
                FlightControllerOsdDiagnosticsHandler.this = flightControllerOsdDiagnosticsHandler0;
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

    private static Object eU(Object object0) {
    }

    public static Object lambda$8zLu6Wplx5G3bISHIj3dCQbR-2s(Object object0) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataFlyc2GetPushRtkAbnormalStatus dataFlyc2GetPushRtkAbnormalStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOnboardGetPushDualGimbals dataOnboardGetPushDualGimbals0) {
        if(!dataOnboardGetPushDualGimbals0.isGetted()) {
            return;
        }
        if(dataOnboardGetPushDualGimbals0.isGimbalLocateError() != this.juS) {
            this.juS = dataOnboardGetPushDualGimbals0.isGimbalLocateError();
            this.cZm();
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {

        class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.3 implements Runnable {
            final FlightControllerOsdDiagnosticsHandler jvi;

            dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.3(FlightControllerOsdDiagnosticsHandler flightControllerOsdDiagnosticsHandler0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {

        class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.4 implements Runnable {
            final FlightControllerOsdDiagnosticsHandler jvi;

            dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.4() {
                FlightControllerOsdDiagnosticsHandler.this = flightControllerOsdDiagnosticsHandler0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.1 implements Handler.Callback {
        final FlightControllerOsdDiagnosticsHandler jvi;

        dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.1() {
            FlightControllerOsdDiagnosticsHandler.this = flightControllerOsdDiagnosticsHandler0;
            super();
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler.8 {
        static final int[] jvj;
        static final int[] jvk;
        static final int[] jvl;
        static final int[] jvm;
        static final int[] jvn;
        static final int[] jvo;

        static {
        }
    }

}

