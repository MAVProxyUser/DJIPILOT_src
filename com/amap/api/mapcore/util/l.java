package com.amap.api.mapcore.util;

import android.content.Context;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;

public class l implements a {
    static class com.amap.api.mapcore.util.l.a {
        protected String a;
        protected String b;
        protected String c;
        protected String d;
        protected String e;
        protected c f;

        public com.amap.api.mapcore.util.l.a(String s, String s1, String s2, String s3) {
            this.a = s;
            this.b = s1;
            this.c = s2;
            this.d = s3 + ".tmp";
            this.e = s3;
        }

        public String a() {
        }

        public void a(c l$c0) {
        }

        public String b() {
        }

        public String c() {
        }

        public String d() {
            return this.e;
        }

        public c e() {
        }
    }

    static class b extends dp {
        private final com.amap.api.mapcore.util.l.a d;

        b(com.amap.api.mapcore.util.l.a l$a0) {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getIPV6URL() {
            return this.getURL();
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getParams() {
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getRequestHead() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getURL() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public boolean isSupportIPV6() {
        }
    }

    static class c {
        protected String a;
        protected String b;

        public c(String s, String s1) {
        }

        public String a() {
        }

        public String b() {
            return this.b;
        }

        public boolean c() {
        }
    }

    static class d extends com.amap.api.mapcore.util.l.a {
        public d(String s, String s1, String s2, String s3) {
            super(s, s1, s2, s3);
        }

        public void a(String s, String s1) {
            this.a(new c(s, s1));
        }
    }

    com.amap.api.mapcore.util.l.a a;
    private final Context b;
    private RandomAccessFile c;
    private il d;
    private String e;

    public l(Context context0, com.amap.api.mapcore.util.l.a l$a0, gm gm0) {
    }

    public void a() {
        try {
            if((this.b()) && this.d != null) {
                this.d.a(this);
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "AuthTaskDownload", "startDownload()");
            return;
        }
    }

    private boolean b() {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onDownload(byte[] arr_b, long v) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onException(Throwable throwable0) {
        try {
            if(this.c == null) {
                return;
            }
            this.c.close();
        }
        catch(Throwable throwable1) {
            hd.c(throwable1, "AuthTaskDownload", "onException()");
        }
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onFinish() {
        String s2;
        String s1;
        if(this.c == null) {
            return;
        }
        try {
            this.c.close();
            goto label_8;
        }
        catch(Throwable throwable0) {
            try {
                hd.c(throwable0, "AuthTaskDownload", "onFinish3");
            label_8:
                String s = this.a.b();
                s1 = gk.a(this.e);
                if(s1 == null || !s.equalsIgnoreCase(s1)) {
                    goto label_25;
                }
                s2 = this.a.d();
            }
            catch(Throwable throwable1) {
                goto label_31;
            }
        }
        try {
            br br0 = new br();
            File file0 = new File(this.e);
            long v = bx.a(file0);
            br0.a(file0, new File(s2), -1L, v, null);
            c l$c0 = this.a.e();
            if(l$c0 != null && (l$c0.c())) {
                eg.a(this.b, l$c0.a(), l$c0.b(), s1);
            }
            new File(this.e).delete();
            return;
        }
        catch(Throwable throwable2) {
        }
        try {
            hd.c(throwable2, "AuthTaskDownload", "onFinish1");
        }
        catch(Throwable throwable1) {
            goto label_31;
        }
        return;
        try {
        label_25:
            new File(this.e).delete();
            return;
        }
        catch(Throwable throwable3) {
        }
        try {
            hd.c(throwable3, "AuthTaskDownload", "onFinish");
        }
        catch(Throwable throwable1) {
        label_31:
            hd.c(throwable1, "AuthTaskDownload", "onFinish()");
        }
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onStop() {
    }
}

