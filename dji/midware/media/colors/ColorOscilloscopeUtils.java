package dji.midware.media.colors;

import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;

public class ColorOscilloscopeUtils {
    public static final String kSX;
    public static final String kSY;

    public static boolean dBl() {
    }

    public static boolean dBm() {
        return DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceManager.getContext(), "oscilloscope_switch_exp_color_key", true);
    }

    public static void uH(boolean z) {
    }

    public static void uI(boolean z) {
    }

    public static void uJ(boolean z) {
        ColorOscilloscopeUtils.uH(z);
        DJIEventBusUtil.getDefault().post((z ? OscilloscopeDisplayEvent.Open : OscilloscopeDisplayEvent.Close));
    }
}

