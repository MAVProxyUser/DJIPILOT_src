package dji.sdk.flightcontroller;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.HashMap;
import java.util.HashSet;

public class FlycPushHelper {
    static class SingletonHodler {
        private static FlycPushHelper lFt;

        static {
        }

        static FlycPushHelper dNL() {
        }
    }

    private Handler handler;
    private static final int jpr;
    private HashMap lFo;
    private HashSet lFp;
    private static final int lFq;
    private static final int lFr;

    private String[] SE(int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
        if(this.lFo.containsKey(Integer.valueOf(v))) {
            HashMap hashMap0 = (HashMap)this.lFo.get(Integer.valueOf(v));
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                String s = arr_s[v1];
                if(hashMap0.containsKey(s)) {
                    int v2 = ((int)(((Integer)hashMap0.get(s)))) - 1;
                    if(v2 == 0) {
                        hashMap0.remove(s);
                    }
                    else {
                        hashMap0.put(s, Integer.valueOf(v2));
                    }
                }
            }
            if(hashMap0.size() == 0) {
                this.lFo.remove(Integer.valueOf(v));
            }
        }
        if(this.handler.hasMessages(2)) {
            this.handler.removeMessages(2);
        }
        this.handler.sendMessageDelayed(this.handler.obtainMessage(2), 200L);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPushHelper flycPushHelper0, String[] arr_s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, String[] arr_s) {

        class dji.sdk.flightcontroller.FlycPushHelper.2 implements DJIDataCallBack {
            final FlycPushHelper lFs;

            dji.sdk.flightcontroller.FlycPushHelper.2(FlycPushHelper flycPushHelper0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPushHelper flycPushHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPushHelper flycPushHelper0, String[] arr_s, int v) {
    }

    public static FlycPushHelper dNI() {
    }

    private String[] dNJ() {
    }

    private void dNK() {
    }

    class dji.sdk.flightcontroller.FlycPushHelper.1 extends Handler {
        final FlycPushHelper lFs;

        dji.sdk.flightcontroller.FlycPushHelper.1(Looper looper0) {
            FlycPushHelper.this = flycPushHelper0;
            super(looper0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

