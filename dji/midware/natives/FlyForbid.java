package dji.midware.natives;

import android.util.Log;

public class FlyForbid {
    public static class FlyForbidParam {
        public double[] ForbidCountry;
        public double[] ForbidLat;
        public double[] ForbidLon;
        public double[] ForbidRadius;
        public double[] ForbidType;
        public int count;

        public void SetForbidPoint(double[] arr_f, double[] arr_f1, double[] arr_f2, double[] arr_f3, double[] arr_f4, int v) {
        }
    }

    static {
        try {
            System.loadLibrary("FlyForbid");
            Log.d("FlyForbid", "load lib success");
        }
        catch(UnsatisfiedLinkError unsatisfiedLinkError0) {
            unsatisfiedLinkError0.printStackTrace();
            Log.d("FlyForbid", "Couldn\'t load lib");
        }
    }

    public static native FlyForbidParam native_CheckNearForbidPoints(double arg0, double arg1, Object arg2) {
    }

    public static native String native_getFlyfrbDbAc() {
    }

    public static native boolean native_intersectSegCircle(double arg0, double arg1, double arg2, int arg3) {
    }
}

