package dji.sdksharedlib.hardware.extension;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DJISDKCacheCenterTimer {
    class TimerHandler extends Handler {
        final DJISDKCacheCenterTimer meU;

        public TimerHandler(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final int bzr;
    private static final int meK;
    private static final int meL;
    private static final int meO;
    private static final int meP;
    private int meQ;
    private TimerHandler meR;
    private Map meS;
    private static final int meT;

    public int TI(int v) {
    }

    private void Wwwwwwwwwww(List list0, int v) {
        if(list0 != null) {
            Map map0 = this.meS;
            if(map0 != null) {
                if(v >= 100 && v < 10000 && v % 100 == 0) {
                    if(!map0.containsKey(Integer.valueOf(v))) {
                        this.meS.put(Integer.valueOf(v), new ArrayList());
                    }
                    ((List)this.meS.get(Integer.valueOf(v))).addAll(list0);
                    return;
                }
                throw new RuntimeException("interval is range is 100~10000, need divisible by 100, current is " + v);
            }
        }
    }

    private void Wwwwwwwwwwww(List list0, int v) {
    }

    public void Wwwwwwwwwwwww(List list0, int v) {
    }

    public void Wwwwwwwwwwwwww(List list0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0) {
    }

    static TimerHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0, List list0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Looper looper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheCenterTimer dJISDKCacheCenterTimer0, List list0, int v) {
        dJISDKCacheCenterTimer0.Wwwwwwwwwww(list0, v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, int v) {
    }

    public int dWd() {
    }

    public void dWe() {
    }

    private void dWf() {
    }

    private void dWg() {
    }

    public void destroy() {
    }
}

