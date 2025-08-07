package com.loc;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

public abstract class ax extends q {
    protected Context a;
    protected t b;

    public ax(Context context0, t t0) {
    }

    public abstract byte[] a_();

    @Override  // com.loc.az
    public Map b_() {
        String s = k.f(this.a);
        String s1 = m.a();
        Context context0 = this.a;
        Map map0 = new HashMap();
        map0.put("ts", s1);
        map0.put("key", s);
        map0.put("scode", m.a(context0, s1, "key=" + s));
        return map0;
    }

    @Override  // com.loc.az
    public final byte[] d() {
    }

    public abstract byte[] e();

    protected String f() {
        return "2.1";
    }

    public boolean i() {
    }

    public String j() {
    }

    protected boolean k() {
    }

    private static byte[] p() {
    }

    private byte[] q() {
    }

    private byte[] r() {
    }

    private byte[] s() {
        byte[] arr_b3;
        byte[] arr_b2;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            byte[] arr_b = this.e();
            if(arr_b == null || arr_b.length == 0) {
                goto label_14;
            }
            byteArrayOutputStream0.write(new byte[]{1});
            byte[] arr_b1 = o.a(arr_b);
            byteArrayOutputStream0.write(u.a(arr_b1.length));
            byteArrayOutputStream0.write(arr_b1);
            arr_b2 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
            byteArrayOutputStream0.close();
            return arr_b2;
        }
        catch(Throwable throwable1) {
        }
        y.a(throwable1, "bre", "gred");
        return arr_b2;
        try {
        label_14:
            byteArrayOutputStream0.write(new byte[]{0});
            arr_b3 = byteArrayOutputStream0.toByteArray();
            goto label_34;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_18:
            y.a(throwable0, "bre", "gred");
            goto label_28;
        }
        catch(Throwable throwable2) {
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(Throwable throwable3) {
            y.a(throwable3, "bre", "gred");
        }
        throw throwable2;
        try {
        label_28:
            byteArrayOutputStream0.close();
            return new byte[]{0};
        }
        catch(Throwable throwable4) {
        }
        y.a(throwable4, "bre", "gred");
        return new byte[]{0};
        try {
        label_34:
            byteArrayOutputStream0.close();
            return arr_b3;
        }
        catch(Throwable throwable5) {
        }
        y.a(throwable5, "bre", "gred");
        return arr_b3;
    }
}

