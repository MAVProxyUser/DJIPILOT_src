package com.dji.industry.pilot.active;

import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.util.RandomUtils;
import dji.pilot.flyunlimit.util.LatLngRangeHelper;
import java.security.SecureRandom;

public class DJIActiveFuzzyGPSUtils {
    private static final String KEY;
    private static final String LOG_TAG;

    public static boolean Ut() {
    }

    public static String Uv() {
    }

    private static String encrypt(String s) throws Exception {
    }

    private static DJILatLng handleGpsAnonymous(double f, double f1) {
        SecureRandom secureRandom0 = RandomUtils.dJt();
        double f2 = LatLngRangeHelper.Sssssss(secureRandom0.nextInt(10000) % 5001 + 5000);
        if(secureRandom0.nextInt(2) == 1) {
            f2 = -f2;
        }
        double f3 = LatLngRangeHelper.IIll(secureRandom0.nextInt(10000) % 5001 + 5000, f);
        if(secureRandom0.nextInt(2) == 1) {
            f3 = -f3;
        }
        double f4 = f + f2;
        if((f4 > 90.0)) {
            f4 = 90.0;
        }
        else if((f4 < -90.0)) {
            f4 = -90.0;
        }
        double f5 = f1 + f3;
        return new DJILatLng(f4, (f5 > 180.0 ? f5 - 180.0 - 180.0 : f1 + f3));
    }

    public static void log(String s) {
    }
}

