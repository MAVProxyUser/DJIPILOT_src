package com.dji.industry.pilot.upgrade2.autotest.traceroute;

import io.reactivex.Scheduler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class TraceRouter {
    public interface Callback {
        void onResult(List arg1);
    }

    public static class TraceRecord {
        private String gxs;
        private float gxt;

        public TraceRecord(String s, float f) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TraceRecord traceRouter$TraceRecord0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TraceRecord traceRouter$TraceRecord0) {
            return traceRouter$TraceRecord0.gxs;
        }

        public float bJi() {
        }

        public String getIp() {
            return this.gxs;
        }
    }

    private static String TAG;
    private Scheduler gfD;
    private static final String gxj;
    private static final String gxk;
    private static final String gxl;
    private static final String gxm;
    private static final String gxn;
    private static final String gxo;
    private static final String gxp;
    private static final String gxq;
    private int gxr;

    static {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Callback traceRouter$Callback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, List list0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Callback traceRouter$Callback0) {
    }

    public static void lambda$5pnJfTEu3hCU2cUy0wFMO12uKPw(TraceRouter traceRouter0, String s, Callback traceRouter$Callback0) {
    }

    private float lp(String s) {
        float f = 3.402823E+38f;
        try {
            Process process0 = Runtime.getRuntime().exec(s);
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(process0.getInputStream()));
            while(true) {
            label_3:
                String s1 = bufferedReader0.readLine();
                if(s1 == null) {
                    break;
                }
                if(!s1.contains("time=")) {
                    goto label_3;
                }
                f = this.lq(s1.substring(s1.indexOf("time=") + 5));
            }
            process0.destroy();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        return f;
    }

    private float lq(String s) {
    }

    private String lr(String s) {
    }
}

