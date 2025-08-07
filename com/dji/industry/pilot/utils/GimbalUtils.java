package com.dji.industry.pilot.utils;

import android.text.TextUtils;
import com.dji.industry.pilot.domain.model.PayloadDeviceType;

public class GimbalUtils {
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadDeviceType payloadDeviceType0) {
        switch(com.dji.industry.pilot.utils.GimbalUtils.1.gDK[payloadDeviceType0.ordinal()]) {
            case 1: {
                return "DJI SKYPORT 1.0";
            }
            case 2: {
                return "DJI SKYPORT 2.0";
            }
            case 3: {
                return "DJI X-Port";
            }
            default: {
                return "";
            }
        }
    }

    public static boolean lX(String s) {
        return !TextUtils.isEmpty(s) && (s.equals("Gimbal DJI_X_PORT"));
    }

    class com.dji.industry.pilot.utils.GimbalUtils.1 {
        static final int[] gDK;

        static {
        }
    }

}

