package dji.sdk.flightcontroller;

import dji.common.flightcontroller.imu.CalibrationState;
import dji.common.flightcontroller.imu.IMUState.Callback;
import dji.midware.data.model.P3.DataFlycGetPushParamsByHash;
import dji.midware.data.model.P3.DataOsdGetPushCommon;

public class P3FlightController extends FlightControllerBase {
    private boolean lFu;

    private CalibrationState Am(String s) {
    }

    @Override  // dji.sdk.flightcontroller.FlightControllerBase
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightControllerBase
    protected void dNE() {
        this.lEU = DataOsdGetPushCommon.getInstance().getFlycVersion() < 4 ? new String[]{"g_real.imu.wx_0", "g_real.imu.wy_0", "g_real.imu.wz_0", "g_real.imu.ax_0", "g_real.imu.ay_0", "g_real.imu.az_0", "g_real.imu.mx_0", "g_real.imu.my_0", "g_real.imu.mz_0", "imu_app_temp_cali.state_0", "IMU_Data.gyro_tempX_0", "imu_temp.real_ctl_out_per_0"} : new String[]{"g_real.imu.wx_0", "g_real.imu.wy_0", "g_real.imu.wz_0", "g_real.imu.ax_0", "g_real.imu.ay_0", "g_real.imu.az_0", "g_real.imu.mx_0", "g_real.imu.my_0", "g_real.imu.mz_0", "imu_app_temp_cali.state_0", "IMU_Data.gyro_tempX_0", "imu_temp.real_ctl_out_per_0", "imu_app_temp_cali.cali_cnt_0"};
        FlycPushHelper.dNI().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lEU, 10);
    }

    @Override  // dji.sdk.flightcontroller.FlightControllerBase
    public void setIMUStateCallback(Callback iMUState$Callback0) {
    }
}

