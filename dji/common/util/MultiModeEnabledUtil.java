package dji.common.util;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class MultiModeEnabledUtil {
    private static final String INTERNAL_FIRMWARE_VERSION;

    public static void setMultiModeEnabled(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.novice_cfg.novice_func_enabled_0", "g_config.control.multi_control_mode_enable_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{((int)0), ((int)1)});
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public static boolean verifyRCMode(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }
}

