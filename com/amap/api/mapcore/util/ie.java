package com.amap.api.mapcore.util;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.Map;

public abstract class ie extends gj {
    protected Context d;
    protected gm e;

    public ie(Context context0, gm gm0) {
        if(context0 != null) {
            this.d = context0.getApplicationContext();
        }
        this.e = gm0;
    }

    private byte[] a() {
    }

    protected byte[] a(byte[] arr_b) {
    }

    public abstract byte[] e();

    public abstract byte[] f();

    protected String g() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public final byte[] getEntityBytes() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getParams() {
    }

    public boolean h() {
    }

    public byte[] i() {
    }

    public String j() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.e.c(), this.e.a());
    }

    protected boolean k() {
    }

    private byte[] l() {
        byte[] arr_b2;
        byte[] arr_b1;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            byte[] arr_b = this.e();
            if(arr_b == null || arr_b.length == 0) {
                goto label_13;
            }
            byteArrayOutputStream0.write(new byte[]{1});
            byteArrayOutputStream0.write(this.a(arr_b));
            byteArrayOutputStream0.write(arr_b);
            arr_b1 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            goto label_17;
        }
        try {
            byteArrayOutputStream0.close();
            return arr_b1;
        }
        catch(Throwable throwable1) {
        }
        ha.a(throwable1, "bre", "grrd");
        return arr_b1;
        try {
        label_13:
            byteArrayOutputStream0.write(new byte[]{0});
            arr_b2 = byteArrayOutputStream0.toByteArray();
            goto label_33;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_17:
            ha.a(throwable0, "bre", "grrd");
            goto label_27;
        }
        catch(Throwable throwable2) {
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(Throwable throwable3) {
            ha.a(throwable3, "bre", "grrd");
        }
        throw throwable2;
        try {
        label_27:
            byteArrayOutputStream0.close();
            return new byte[]{0};
        }
        catch(Throwable throwable4) {
        }
        ha.a(throwable4, "bre", "grrd");
        return new byte[]{0};
        try {
        label_33:
            byteArrayOutputStream0.close();
            return arr_b2;
        }
        catch(Throwable throwable5) {
        }
        ha.a(throwable5, "bre", "grrd");
        return arr_b2;
    }

    private byte[] m() {
        byte[] arr_b3;
        byte[] arr_b2;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            byte[] arr_b = this.f();
            if(arr_b == null || arr_b.length == 0) {
                goto label_14;
            }
            byteArrayOutputStream0.write(new byte[]{1});
            byte[] arr_b1 = gf.a(this.d, arr_b);
            byteArrayOutputStream0.write(this.a(arr_b1));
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
        ha.a(throwable1, "bre", "gred");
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
            ha.a(throwable0, "bre", "gred");
            goto label_28;
        }
        catch(Throwable throwable2) {
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(Throwable throwable3) {
            ha.a(throwable3, "bre", "gred");
        }
        throw throwable2;
        try {
        label_28:
            byteArrayOutputStream0.close();
            return new byte[]{0};
        }
        catch(Throwable throwable4) {
        }
        ha.a(throwable4, "bre", "gred");
        return new byte[]{0};
        try {
        label_34:
            byteArrayOutputStream0.close();
            return arr_b3;
        }
        catch(Throwable throwable5) {
        }
        ha.a(throwable5, "bre", "gred");
        return arr_b3;
    }

    private boolean n() {
    }
}

