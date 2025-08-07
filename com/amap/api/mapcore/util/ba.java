package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

public class ba {
    public interface a {
        void a();

        void a(az arg1);

        void b(az arg1);

        void c(az arg1);
    }

    class b extends Handler {
        final ba a;

        public b(ba ba0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public static String a;
    public static boolean b;
    List c;
    public static String d;
    b e;
    public be f;
    bg g;
    bd h;
    private Context i;
    private boolean j;
    private static volatile ba k;
    private a l;
    private bj m;
    private bp n;
    private ExecutorService o;
    private ExecutorService p;
    private ExecutorService q;
    private boolean r;

    static {
    }

    private ba(Context context0) {
        this.j = true;
        this.c = new Vector();
        this.o = null;
        this.p = null;
        this.q = null;
        this.e = null;
        this.h = null;
        this.r = true;
        this.i = context0;
    }

    static az a(ba ba0, String s) {
    }

    public static ba a(Context context0) {
    }

    static bp a(ba ba0) {
    }

    private void a(az az0, boolean z) {

        class com.amap.api.mapcore.util.ba.2 implements Runnable {
            final az a;
            final boolean b;
            final ba c;

            com.amap.api.mapcore.util.ba.2(ba ba0, az az0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    static boolean a(ba ba0, String s, String s1) {
    }

    static boolean a(ba ba0, boolean z) {
    }

    private boolean a(String s, String s1) {
    }

    public void a() {
    }

    public void a(az az0) {
    }

    public void a(a ba$a0) {
    }

    public void a(String s) {

        class com.amap.api.mapcore.util.ba.1 implements Runnable {
            final String a;
            final ba b;

            com.amap.api.mapcore.util.ba.1(ba ba0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a(ArrayList arrayList0) {
    }

    static void b(ba ba0) throws AMapException {
    }

    protected void b() throws AMapException {
        Iterator iterator2;
        OfflineMapCity offlineMapCity0;
        if(this.f == null) {
            return;
        }
        bh bh0 = new bh(this.i, "");
        bh0.a(this.i);
        List list0 = (List)bh0.c();
        if(this.c != null) {
            this.f.a(list0);
        }
        List list1 = this.c;
        if(list1 != null) {
            synchronized(list1) {
                Iterator iterator0 = this.f.a().iterator();
            label_11:
                while(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    Iterator iterator1 = ((OfflineMapProvince)object0).getCityList().iterator();
                alab1:
                    while(true) {
                        if(!iterator1.hasNext()) {
                            continue label_11;
                        }
                        Object object1 = iterator1.next();
                        offlineMapCity0 = (OfflineMapCity)object1;
                        iterator2 = this.c.iterator();
                    label_18:
                        while(iterator2.hasNext()) {
                            break alab1;
                        }
                    }
                    Object object2 = iterator2.next();
                    az az0 = (az)object2;
                    if(!offlineMapCity0.getPinyin().equals(az0.getPinyin())) {
                        goto label_18;
                    }
                    String s = az0.getVersion();
                    if(az0.getState() == 4 && ba.d.length() > 0 && (this.a(ba.d, s))) {
                        az0.j();
                        az0.setUrl(offlineMapCity0.getUrl());
                        az0.t();
                        goto label_18;
                    }
                    az0.setCity(offlineMapCity0.getCity());
                    az0.setUrl(offlineMapCity0.getUrl());
                    az0.t();
                    az0.setAdcode(offlineMapCity0.getAdcode());
                    az0.setVersion(offlineMapCity0.getVersion());
                    az0.setSize(offlineMapCity0.getSize());
                    az0.setCode(offlineMapCity0.getCode());
                    az0.setJianpin(offlineMapCity0.getJianpin());
                    az0.setPinyin(offlineMapCity0.getPinyin());
                    goto label_18;
                }
                return;
            }
        }
    }

    public void b(az az0) {
        try {
            if(this.m != null) {
                this.m.a(az0, this.i, null);
                return;
            }
        }
        catch(gb gb0) {
            gb0.printStackTrace();
            return;
        }
    }

    public boolean b(String s) {
    }

    static Context c(ba ba0) {
    }

    public void c() {
        List list0 = this.c;
        synchronized(list0) {
            for(Object object0: this.c) {
                az az0 = (az)object0;
                if(!az0.c().equals(az0.c) && !az0.c().equals(az0.b)) {
                    continue;
                }
                this.d(az0);
                az0.g();
            }
            return;
        }
    }

    public void c(az az0) {
    }

    public void c(String s) {
    }

    static a d(ba ba0) {
        return ba0.l;
    }

    public void d() {
        List list0 = this.c;
        synchronized(list0) {
            for(Object object0: this.c) {
                az az0 = (az)object0;
                if(!az0.c().equals(az0.c)) {
                    continue;
                }
                az0.g();
                return;
            }
            return;
        }
    }

    public void d(az az0) {
    }

    public void d(String s) throws AMapException {
    }

    static boolean e(ba ba0) {
    }

    public void e() {
    }

    public void e(az az0) {
        bj bj0 = this.m;
        if(bj0 != null) {
            bj0.b(az0);
        }
    }

    public void e(String s) throws AMapException {
        az az0 = this.j(s);
        if(az0 != null) {
            this.f(az0);
            return;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public static void f() {
    }

    private void f(az az0) throws AMapException {

        class com.amap.api.mapcore.util.ba.3 implements Runnable {
            final az a;
            final ba b;

            com.amap.api.mapcore.util.ba.3(ba ba0, az az0) {
            }

            @Override
            public void run() {
                try {
                    if(ba.e(this.b)) {
                        ba.b(this.b);
                        bb bb0 = (bb)new bc(ba.c(this.b), ba.d).c();
                        if(bb0 != null) {
                            ba.a(this.b, false);
                            if(bb0.a()) {
                                this.b.b();
                            }
                        }
                    }
                    this.a.setVersion(ba.d);
                    this.a.f();
                }
                catch(AMapException aMapException0) {
                    aMapException0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "OfflineDownloadManager", "startDownloadRunnable");
                }
            }
        }

    }

    public String f(String s) {
    }

    public static void g(String s) {
        ba.a = s;
    }

    public void g() {
    }

    private void h() {
    }

    private void h(String s) throws JSONException {
    }

    private az i(String s) {
        if(s != null && s.length() >= 1) {
            List list0 = this.c;
            synchronized(list0) {
                for(Object object0: this.c) {
                    az az0 = (az)object0;
                    if(!s.equals(az0.getCity()) && !s.equals(az0.getPinyin())) {
                        continue;
                    }
                    return az0;
                }
                return null;
            }
        }
        return null;
    }

    private void i() {
    }

    private az j(String s) {
    }

    private void j() {
    }

    private void k() throws AMapException {
    }
}

