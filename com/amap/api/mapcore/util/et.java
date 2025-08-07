package com.amap.api.mapcore.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

public abstract class et {
    public class a extends dq {
        final et d;
        private final WeakReference e;

        public a(et et0, com.amap.api.mapcore.util.dc.a dc$a0) {
        }

        protected Bitmap a(Boolean[] arr_boolean) {
            Class class0;
            Bitmap bitmap0;
            Object object0;
            String s;
            com.amap.api.mapcore.util.dc.a dc$a0;
            try {
                boolean z = arr_boolean[0].booleanValue();
                dc$a0 = (com.amap.api.mapcore.util.dc.a)this.e.get();
                if(dc$a0 == null) {
                    return null;
                }
                s = dc$a0.a + "-" + dc$a0.b + "-" + dc$a0.c;
                object0 = et.a(this.d);
                __monitor_enter(object0);
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return null;
            }
            try {
                while((this.d.c) && !this.d()) {
                    et.a(this.d).wait();
                }
                __monitor_exit(object0);
                goto label_15;
            label_13:
                __monitor_exit(object0);
            }
            catch(Throwable throwable1) {
                goto label_13;
            }
            try {
                throw throwable1;
            label_15:
                bitmap0 = et.b(this.d) == null || (this.d()) || this.e() == null || (et.c(this.d)) ? null : et.b(this.d).b(s);
                if((z) && bitmap0 == null && !this.d() && this.e() != null && !et.c(this.d)) {
                    class0 = et.class;
                    __monitor_enter(class0);
                    goto label_19;
                }
                goto label_25;
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return null;
            }
            try {
            label_19:
                bitmap0 = this.d.a(dc$a0);
                __monitor_exit(class0);
                goto label_25;
            label_23:
                __monitor_exit(class0);
            }
            catch(Throwable throwable2) {
                goto label_23;
            }
            try {
                throw throwable2;
            label_25:
                if(bitmap0 != null && et.b(this.d) != null) {
                    et.b(this.d).a(s, bitmap0);
                    return bitmap0;
                }
                return bitmap0;
            }
            catch(Throwable throwable0) {
            }
            throwable0.printStackTrace();
            return null;
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected Object a(Object[] arr_object) {
        }

        protected void a(Bitmap bitmap0) {
            try {
                if((this.d()) || (et.c(this.d))) {
                    bitmap0 = null;
                }
                com.amap.api.mapcore.util.dc.a dc$a0 = this.e();
                if(bitmap0 != null && !bitmap0.isRecycled() && dc$a0 != null) {
                    dc$a0.a(bitmap0);
                    if(et.d(this.d) != null) {
                        et.d(this.d).a();
                        return;
                    }
                }
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return;
            }
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected void a(Object object0) {
        }

        protected void b(Bitmap bitmap0) {
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected void b(Object object0) {
        }

        private com.amap.api.mapcore.util.dc.a e() {
        }
    }

    public class b extends dq {
        final et d;

        protected b(et et0) {
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected Object a(Object[] arr_object) {
        }

        protected Void d(Object[] arr_object) {
        }
    }

    public interface c {
        void a();
    }

    private eu a;
    private com.amap.api.mapcore.util.eu.a b;
    protected boolean c;
    protected Resources d;
    private boolean e;
    private final Object f;
    private c g;

    protected et(Context context0) {
        this.e = false;
        this.c = false;
        this.f = new Object();
        this.g = null;
        this.d = context0.getResources();
    }

    static Object a(et et0) {
    }

    public static void a(com.amap.api.mapcore.util.dc.a dc$a0) {
    }

    protected abstract Bitmap a(Object arg1);

    protected eu a() {
    }

    public void a(c et$c0) {
    }

    public void a(com.amap.api.mapcore.util.eu.a eu$a0) {
    }

    public void a(String s) {
    }

    public void a(boolean z) {
    }

    public void a(boolean z, com.amap.api.mapcore.util.dc.a dc$a0) {
    }

    static a b(com.amap.api.mapcore.util.dc.a dc$a0) {
    }

    static eu b(et et0) {
    }

    protected void b() {
    }

    public void b(boolean z) {
    }

    private static a c(com.amap.api.mapcore.util.dc.a dc$a0) {
        return dc$a0 == null ? null : dc$a0.j;
    }

    static boolean c(et et0) {
    }

    protected void c() {
    }

    protected void c(boolean z) {
        eu eu0 = this.a;
        if(eu0 != null) {
            eu0.a(z);
            this.a = null;
        }
    }

    static c d(et et0) {
    }

    protected void d() {
    }

    public void d(boolean z) {
    }

    protected void e() {
    }

    public void f() {
    }
}

