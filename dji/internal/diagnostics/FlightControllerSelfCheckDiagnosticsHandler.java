package dji.internal.diagnostics;

import dji.internal.util.Util;
import dji.midware.data.model.P3.DataFlycGetPushCheckStatus;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;
import java.util.ArrayList;
import java.util.List;

public class FlightControllerSelfCheckDiagnosticsHandler extends DiagnosticsBaseHandler {
    private boolean juI;
    private boolean juz;
    private boolean jvA;
    private boolean jvB;
    private boolean jvC;
    private boolean jvD;
    private boolean jvE;
    private boolean jvF;
    private boolean jvG;
    private boolean jvH;
    private boolean jvI;
    private boolean jvp;
    private boolean jvq;
    private boolean jvr;
    private boolean jvs;
    private boolean jvt;
    private boolean jvu;
    private boolean jvv;
    private boolean jvw;
    private boolean jvx;
    private boolean jvy;
    private boolean jvz;

    public FlightControllerSelfCheckDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
        if(Util.getResouce() == null) {
            return null;
        }
        List list0 = new ArrayList();
        if(this.jvp) {
            String s = Util.getString("dji_check_fc_need_imu_calibrate_reason");
            String s1 = Util.getString("dji_check_fc_need_imu_calibrate_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_NEED_CALIBRATION.value(), s, s1));
        }
        if(this.jvq) {
            String s2 = Util.getString("dji_check_fc_horizontal_calibrate_reason");
            String s3 = Util.getString("dji_check_fc_horizontal_calibrate_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_ERROR.value(), s2, s3));
        }
        if(this.juz) {
            String s4 = Util.getString("dji_check_fc_imu_init_error_reason");
            String s5 = Util.getString("dji_check_fc_imu_init_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_INIT_FAILED.value(), s4, s5));
        }
        if(this.jvr) {
            String s6 = Util.getString("dji_check_fc_barometer_init_error_reason");
            String s7 = Util.getString("dji_check_fc_barometer_init_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_BAROMETER_INIT_FAILED.value(), s6, s7));
        }
        if(this.jvs) {
            String s8 = Util.getString("dji_check_fc_accelarate_data_error_reason");
            String s9 = Util.getString("dji_check_fc_accelarate_data_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_ACCELEROMETER_INIT_FAILED.value(), s8, s9));
        }
        if(this.jvt) {
            String s10 = Util.getString("dji_check_fc_gyroscope_data_error_reason");
            String s11 = Util.getString("dji_check_fc_gyroscope_data_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_GYROSCOPE_ERROR.value(), s10, s11));
        }
        if(this.jvu) {
            String s12 = Util.getString("dji_check_fc_barometer_data_error_reason");
            String s13 = Util.getString("dji_check_fc_barometer_data_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_BAROMETER_ERROR.value(), s12, s13));
        }
        if(this.jvv) {
            String s14 = Util.getString("dji_check_fc_atti_angle_error_reason");
            String s15 = Util.getString("dji_check_fc_atti_angle_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_ATTITUDE_ERROR.value(), s14, s15));
        }
        if(this.jvw) {
            String s16 = Util.getString("dji_check_fc_imu_data_error_reason");
            String s17 = Util.getString("dji_check_fc_imu_data_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_DATA_ERROR.value(), s16, s17));
        }
        if(this.jvx) {
            String s18 = Util.getString("dji_check_fc_data_record_error_reason");
            String s19 = Util.getString("dji_check_fc_data_record_error_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_DATA_RECORD_ERROR.value(), s18, s19));
        }
        if(this.jvy) {
            String s20 = Util.getString("dji_check_fc_imu_cali_not_finished_reason");
            String s21 = Util.getString("dji_check_fc_imu_cali_not_finished_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.FLIGHT_CONTROLLER, DJIDiagnosticsError.FLIGHT_CONTROLLER_IMU_CALIBRATION_INCOMPLETE.value(), s20, s21));
        }
        return list0;
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushCheckStatus dataFlycGetPushCheckStatus0) {
    }
}

