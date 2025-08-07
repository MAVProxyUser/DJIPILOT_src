package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.util.List;
import org.json.JSONObject;

public final class i {
    String a;
    static ee b;
    ee c;
    ee d;
    static af e;
    long f;
    static long g;
    boolean h;
    private Context i;

    static {
    }

    public i(Context context0) {
    }

    public final AMapLocation a(AMapLocation aMapLocation0, String s, long v) {
    }

    public final void a() {
    }

    public final boolean a(AMapLocation aMapLocation0, String s) {
    }

    public final AMapLocation b() {
    }

    public final void c() {
    }

    public final void d() {
        String s3;
        try {
            this.a();
            if(this.c != null && (et.a(this.c.a())) && i.e != null && this.c != this.d && this.c.d() == 0L) {
                String s = this.c.a().toStr();
                String s1 = this.c.b();
                this.d = this.c;
                String s2 = null;
                if(TextUtils.isEmpty(s)) {
                    s3 = null;
                }
                else {
                    s3 = o.b(ec.b(s.getBytes("UTF-8"), this.a));
                    if(!TextUtils.isEmpty(s1)) {
                        s2 = o.b(ec.b(s1.getBytes("UTF-8"), this.a));
                    }
                }
                if(!TextUtils.isEmpty(s3)) {
                    ee ee0 = new ee();
                    ee0.b(s3);
                    ee0.a(et.b());
                    ee0.a(s2);
                    i.e.a(ee0, "_id=1");
                    this.f = et.b();
                    if(i.b != null) {
                        i.b.a(et.b());
                        return;
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "LastLocationManager", "saveLastFix");
            return;
        }
    }

    private void e() {
        if(i.b == null || et.b() - i.g > 180000L) {
            ee ee0 = this.f();
            i.g = et.b();
            if(ee0 != null && (et.a(ee0.a()))) {
                i.b = ee0;
            }
        }
    }

    private ee f() {
        CharSequence charSequence1;
        Throwable throwable1;
        ee ee0;
        CharSequence charSequence0 = null;
        if(this.i == null) {
            return null;
        }
        this.a();
        try {
            if(i.e == null) {
                return null;
            }
            List list0 = i.e.a("_id=1", ee.class, false);
            if(list0.size() > 0) {
                ee0 = (ee)list0.get(0);
                goto label_14;
            }
            else {
                goto label_30;
            }
            goto label_31;
        }
        catch(Throwable throwable0) {
            throwable1 = throwable0;
            en.a(throwable1, "LastLocationManager", "readLastFix");
            return null;
        }
        try {
        label_14:
            byte[] arr_b = o.b(ee0.c());
            if(arr_b == null) {
            label_21:
                charSequence1 = null;
            }
            else {
                if(arr_b.length <= 0) {
                    goto label_21;
                }
                byte[] arr_b1 = ec.c(arr_b, this.a);
                if(arr_b1 == null || arr_b1.length <= 0) {
                    goto label_21;
                }
                charSequence1 = new String(arr_b1, "UTF-8");
            }
            byte[] arr_b2 = o.b(ee0.b());
            if(arr_b2 != null && arr_b2.length > 0) {
                byte[] arr_b3 = ec.c(arr_b2, this.a);
                if(arr_b3 != null && arr_b3.length > 0) {
                    charSequence0 = new String(arr_b3, "UTF-8");
                }
            }
            ee0.a(((String)charSequence0));
            charSequence0 = charSequence1;
            goto label_31;
        label_30:
            ee0 = null;
        label_31:
            if(!TextUtils.isEmpty(charSequence0)) {
                AMapLocation aMapLocation0 = new AMapLocation("");
                en.a(aMapLocation0, new JSONObject(((String)charSequence0)));
                if(et.b(aMapLocation0)) {
                    ee0.a(aMapLocation0);
                    return ee0;
                }
            }
            return ee0;
        }
        catch(Throwable throwable1) {
        }
        en.a(throwable1, "LastLocationManager", "readLastFix");
        return ee0;
    }
}

