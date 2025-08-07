package dji.sdk.flightcontroller;

import dji.midware.data.manager.P3.DJIFlycParamInfoManager;

public class P4FlightController extends FlightControllerBase {
    public P4FlightController() {
        this.lEV = DJIFlycParamInfoManager.read("g_cfg_debug.imu_cali_state[0][1]_0");
        this.lEW = DJIFlycParamInfoManager.read("imu_app_temp_cali.cali_cnt_0");
    }
}

