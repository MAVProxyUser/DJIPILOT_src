package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.AMapException;
import java.io.File;
import java.io.IOException;

public class bu implements a {
    public interface com.amap.api.mapcore.util.bu.a {
        void c();
    }

    static class b extends dp {
        private final String d;

        public b(String s) {
            this.d = s;
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getIPV6URL() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getURL() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public boolean isSupportIPV6() {
        }
    }

    bv a;
    long b;
    long c;
    long d;
    boolean e;
    bp f;
    long g;
    com.amap.api.mapcore.util.bu.a h;
    private Context i;
    private ca j;
    private String k;
    private il l;
    private bq m;
    private boolean n;

    public bu(bv bv0, String s, Context context0, ca ca0) throws IOException {
    }

    private void a(long v) {
    }

    public void a() {
    }

    public void a(com.amap.api.mapcore.util.bu.a bu$a0) {
    }

    public void b() {
    }

    private void c() throws IOException {
    }

    private void d() {
    }

    private boolean e() {
        return new File(this.a.b() + File.separator + this.a.c()).length() >= 10L;
    }

    private void f() throws AMapException {
    }

    private long g() throws IOException {
    }

    private void h() {
    }

    private void i() {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onDownload(byte[] arr_b, long v) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onException(Throwable throwable0) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onFinish() {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onStop() {
    }
}

