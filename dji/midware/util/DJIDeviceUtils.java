package dji.midware.util;

import android.os.Build;
import dji.midware.data.config.P3.RCMode;
import java.util.Calendar;
import java.util.Date;

public class DJIDeviceUtils {
    public static Date Si(int v) {
        Calendar calendar0 = Calendar.getInstance();
        calendar0.set((v >> 9 & 0x7F) + 1980, v >> 5 & 15, v & 0x1F);
        return calendar0.getTime();
    }

    public static boolean dIZ() {
        return Build.DEVICE != null && (Build.DEVICE.startsWith("zs600"));
    }

    public static int dJa() {
    }

    class dji.midware.util.DJIDeviceUtils.1 {
        static final int[] kfP;

        static {
            dji.midware.util.DJIDeviceUtils.1.kfP = new int[RCMode.values().length];
            try {
                dji.midware.util.DJIDeviceUtils.1.kfP[RCMode.CHANNEL_A.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.util.DJIDeviceUtils.1.kfP[RCMode.CHANNEL_B.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

