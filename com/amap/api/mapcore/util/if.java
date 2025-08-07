package com.amap.api.mapcore.util;

public class if {
    public interface a {
        void onDownload(byte[] arg1, long arg2);

        void onException(Throwable arg1);

        void onFinish();

        void onStop();
    }

    private ig a;
    private ii b;

    public if(ii ii0) {
    }

    public if(ii ii0, long v, long v1) {
    }

    public if(ii ii0, long v, long v1, boolean z) {
    }

    public void a() {
        this.a.a();
    }

    public void a(a if$a0) {
        int v = ig.a(2, this.b);
        this.a.a(this.b.getURL(), this.b.c(), this.b.isIPRequest(), this.b.getIPDNSName(), this.b.getRequestHead(), this.b.getParams(), this.b.getEntityBytes(), if$a0, v);
    }
}

