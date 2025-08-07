package com.loc;

import android.content.Context;
import android.text.TextUtils;

public final class br extends bu {
    private String b;
    private Context c;
    private boolean d;
    private int e;
    private int f;

    public br(Context context0, boolean z, int v, int v1, String s) {
    }

    @Override  // com.loc.bu
    public final void a(int v) {
    }

    @Override  // com.loc.bu
    protected final boolean a() {
        if(n.r(this.c) == 1) {
            return true;
        }
        if(!this.d) {
            return false;
        }
        String s = z.a(this.c, this.b);
        if(TextUtils.isEmpty(s)) {
            return true;
        }
        String[] arr_s = s.split("\\|");
        if(arr_s != null && arr_s.length >= 2) {
            String s1 = arr_s[0];
            return !u.a(System.currentTimeMillis(), "yyyyMMdd").equals(s1) || Integer.parseInt(arr_s[1]) < this.f;
        }
        z.b(this.c, this.b);
        return true;
    }

    @Override  // com.loc.bu
    public final int b() {
        int v;
        if(n.r(this.c) == 1) {
            v = 0x7FFFFFFF;
        }
        else {
            v = this.e;
            if(v <= 0) {
                return this.a == null ? 0x7FFFFFFF : Math.max(0x7FFFFFFF, this.a.b());
            }
        }
        return this.a == null ? v : Math.max(v, this.a.b());
    }
}

