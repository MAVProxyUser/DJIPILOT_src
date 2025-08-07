package com.dji.active.util;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class ActiveTimeManager {
    public interface Callback {
        void aD(String arg1);
    }

    static String Illlllllll(Object object0) {
    }

    private static String Illllllllll(Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback activeTimeManager$Callback0) {

        final class com.dji.active.util.ActiveTimeManager.1 implements DJIDataCallBack {
            final Callback bOI;

            com.dji.active.util.ActiveTimeManager.1(Callback activeTimeManager$Callback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = ActiveTimeManager.Illlllllll(object0);
                this.bOI.aD(s);
            }
        }

    }
}

