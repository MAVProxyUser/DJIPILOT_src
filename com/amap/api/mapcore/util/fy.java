package com.amap.api.mapcore.util;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.LocationSource.OnLocationChangedListener;
import com.amap.api.trace.LBSTraceBase;
import com.amap.api.trace.TraceListener;
import com.amap.api.trace.TraceLocation;
import com.amap.api.trace.TraceStatusListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class fy implements OnLocationChangedListener, LBSTraceBase {
    class a implements Runnable {
        final fy a;
        private List b;
        private int c;
        private int d;
        private List e;
        private String f;
        private TraceListener g;

        public a(fy fy0, int v, List list0, int v1, TraceListener traceListener0) {
        }

        private int a() {
        }

        private int a(List list0) {
        }

        @Override
        public void run() {
        }
    }

    class b implements TraceListener {
        final fy a;
        private final List b;

        public b(fy fy0, List list0) {
        }

        private void a(int v, List list0) {
        }

        @Override  // com.amap.api.trace.TraceListener
        public void onFinished(int v, List list0, int v1, int v2) {
        }

        @Override  // com.amap.api.trace.TraceListener
        public void onRequestFailed(int v, String s) {
        }

        @Override  // com.amap.api.trace.TraceListener
        public void onTraceProcessing(int v, int v1, List list0) {
        }
    }

    static class c extends Handler {
        private TraceListener a;

        public c(Looper looper0) {
            super(looper0);
        }

        public void a(TraceListener traceListener0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    int a;
    private Context b;
    private CoordinateConverter c;
    private ExecutorService d;
    private ExecutorService e;
    private long f;
    private int g;
    private TraceStatusListener h;
    private as i;
    private List j;
    private int k;
    private int l;
    private long m;
    private c n;
    private TraceLocation o;
    private List p;
    private List q;
    private List r;
    private static final TimeUnit s;
    private BlockingQueue t;
    private BlockingQueue u;

    static {
    }

    public fy(Context context0) {
    }

    private double a(double f, double f1, double f2, double f3) {
    }

    static List a(fy fy0) {
    }

    private void a() {
        int v = this.j.size();
        int v1 = this.g;
        if(v < v1) {
            return;
        }
        if(v <= 50) {
            ArrayList arrayList0 = new ArrayList(this.j);
            this.queryProcessedTrace(0, arrayList0, 1, new b(this, arrayList0));
            return;
        }
        if(v - 50 < 0) {
            return;
        }
        this.a(new ArrayList(this.j.subList(v - 50 - v1, v - 50)));
        ArrayList arrayList1 = new ArrayList(this.j.subList(v - 50, v));
        this.queryProcessedTrace(v - 50, arrayList1, 1, new b(this, arrayList1));
    }

    private void a(List list0) {
    }

    private boolean a(TraceLocation traceLocation0, TraceLocation traceLocation1) {
        return traceLocation0 != null && traceLocation1 != null && traceLocation0.getLatitude() == traceLocation1.getLatitude() && traceLocation0.getLongitude() == traceLocation1.getLongitude();
    }

    static int b(fy fy0) {
        return fy0.g;
    }

    private void b() {
    }

    static List c(fy fy0) {
        return fy0.q;
    }

    private void c() {
    }

    static List d(fy fy0) {
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void destroy() {
        try {
            this.stopTrace();
            if(this.d != null && !this.d.isShutdown()) {
                this.d.shutdownNow();
                this.d = null;
            }
            if(this.e != null && !this.e.isShutdown()) {
                this.e.shutdownNow();
                this.e = null;
            }
            this.j = null;
            this.h = null;
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        this.b = null;
        this.c = null;
    }

    static List e(fy fy0) {
    }

    static TraceStatusListener f(fy fy0) {
    }

    static c g(fy fy0) {
    }

    static CoordinateConverter h(fy fy0) {
    }

    static Context i(fy fy0) {
    }

    static ExecutorService j(fy fy0) {
        return fy0.e;
    }

    @Override  // com.amap.api.maps.LocationSource$OnLocationChangedListener
    public void onLocationChanged(Location location0) {
        List list0;
        if(this.h != null) {
            try {
                if(System.currentTimeMillis() - this.m >= 30000L && this.h != null) {
                    this.h.onTraceStatus(null, null, "定位超时");
                }
                this.m = System.currentTimeMillis();
                Bundle bundle0 = location0.getExtras();
                int v = bundle0.getInt("errorCode");
                if(v != 0) {
                    Log.w("LBSTraceClient", "Locate failed [errorCode:\"" + v + "\"  errorInfo:" + bundle0.getString("errorInfo") + "\"]");
                    return;
                }
                list0 = this.j;
                __monitor_enter(list0);
            }
            catch(Throwable throwable0) {
                goto label_28;
            }
            try {
                TraceLocation traceLocation0 = new TraceLocation(location0.getLatitude(), location0.getLongitude(), location0.getSpeed(), location0.getBearing(), location0.getTime());
                if(this.a(this.o, traceLocation0)) {
                    __monitor_exit(list0);
                    return;
                }
                this.j.add(traceLocation0);
                this.o = traceLocation0;
                ++this.k;
                if(this.k == this.g) {
                    this.l += this.k;
                    this.a();
                    this.k = 0;
                }
                __monitor_exit(list0);
                return;
            label_25:
                __monitor_exit(list0);
            }
            catch(Throwable throwable1) {
                goto label_25;
            }
            try {
                throw throwable1;
            }
            catch(Throwable throwable0) {
            }
        label_28:
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void queryProcessedTrace(int v, List list0, int v1, TraceListener traceListener0) {
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void setLocationInterval(long v) {
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void setTraceStatusInterval(int v) {
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void startTrace(TraceStatusListener traceStatusListener0) {
    }

    @Override  // com.amap.api.trace.LBSTraceBase
    public void stopTrace() {
    }
}

