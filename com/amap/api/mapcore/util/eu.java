package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class eu {
    public static class a {
        public int a;
        public long b;
        public File c;
        public Bitmap.CompressFormat d;
        public int e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public String j;

        public a(Context context0, String s) {
        }

        public a(Context context0, String s, String s1) {
        }

        public void a(int v) {
            this.a = v;
        }

        public void a(long v) {
            if(v <= 0L) {
                this.g = false;
            }
            this.b = v;
        }

        public void a(String s) {
        }

        public void a(boolean z) {
            this.f = z;
        }

        public void b(String s) {
            this.c = eu.a(t.a, this.j, s);
        }

        public void b(boolean z) {
        }
    }

    private static final Bitmap.CompressFormat a;
    private hy b;
    private ec c;
    private a d;
    private final Object e;
    private boolean f;
    private HashMap g;

    static {
    }

    private eu(a eu$a0) {
    }

    public static int a(Bitmap bitmap0) {
        return bitmap0.getByteCount();
    }

    public static long a(File file0) {
    }

    public static eu a(a eu$a0) {
    }

    public static File a(Context context0) {
    }

    public static File a(Context context0, String s, String s1) {
        File file0 = eu.a(context0);
        String s2 = !"mounted".equals(Environment.getExternalStorageState()) && (eu.d()) || file0 == null ? context0.getCacheDir().getPath() : file0.getPath();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s2);
        stringBuilder0.append("/");
        stringBuilder0.append(s);
        if(!TextUtils.isEmpty(s1)) {
            stringBuilder0.append("/");
            stringBuilder0.append(s1);
        }
        return new File(stringBuilder0.toString());
    }

    private static String a(byte[] arr_b) {
    }

    static HashMap a(eu eu0) {
    }

    public Bitmap a(String s) {
    }

    public void a() {
        File file0;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            if(this.b == null || (this.b.d())) {
                file0 = this.d.c;
                goto label_4;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            goto label_23;
        }
    label_4:
        if((this.d.g) && file0 != null) {
            try {
                if(!file0.exists()) {
                    file0.mkdirs();
                }
                else if(this.d.i) {
                    this.b(file0);
                    file0.mkdir();
                }
            }
            catch(Throwable unused_ex) {
            }
            try {
                long v = eu.a(file0);
            }
            catch(Throwable throwable0) {
                goto label_23;
            }
            if(v > this.d.b) {
                try {
                    this.b = hy.a(file0, 1, 1, this.d.b);
                    goto label_18;
                }
                catch(Throwable unused_ex) {
                }
                try {
                    this.d.c = null;
                label_18:
                    this.f = false;
                    this.e.notifyAll();
                    __monitor_exit(object0);
                    return;
                label_23:
                    __monitor_exit(object0);
                    throw throwable0;
                }
                catch(Throwable throwable0) {
                    goto label_23;
                }
            }
        }
        goto label_18;
    }

    public void a(String s, Bitmap bitmap0) {
    }

    public void a(boolean z) {
    }

    private void b(a eu$a0) {

        class com.amap.api.mapcore.util.eu.1 extends ec {
            final eu a;

            com.amap.api.mapcore.util.eu.1(int v) {
                eu.this = eu0;
                super(v);
            }

            protected int a(String s, Bitmap bitmap0) {
            }

            @Override  // com.amap.api.mapcore.util.ec
            protected void a(boolean z, Object object0, Object object1, Object object2) {
                this.a(z, ((String)object0), ((Bitmap)object1), ((Bitmap)object2));
            }

            protected void a(boolean z, String s, Bitmap bitmap0, Bitmap bitmap1) {
            }

            @Override  // com.amap.api.mapcore.util.ec
            protected int b(Object object0, Object object1) {
            }
        }

    }

    private void b(File file0) throws IOException {
    }

    public Bitmap b(String s) {
    }

    public void b() {
        if(eq.c()) {
            HashMap hashMap0 = this.g;
            if(hashMap0 != null) {
                hashMap0.clear();
            }
        }
        ec ec0 = this.c;
        if(ec0 != null) {
            ec0.a();
        }
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.f = true;
            if(this.b != null) {
                boolean z = this.b.d();
                goto label_12;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
    label_12:
        if(!z) {
            try {
                this.b.close();
                this.b(eu.a(t.a, this.d.j, null));
            }
            catch(Throwable unused_ex) {
            }
            try {
                this.b = null;
                this.a();
            label_17:
                __monitor_exit(object0);
                return;
            label_20:
                __monitor_exit(object0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_20;
            }
        }
        goto label_17;
    }

    public static String c(String s) {
    }

    public void c() {
    }

    public static boolean d() {
    }

    static Bitmap.CompressFormat e() {
    }
}

