package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.List;

public class hl {
    private hg a;
    private Context b;

    public hl(Context context0, boolean z) {
        this.b = context0;
        this.a = this.a(this.b, z);
    }

    private hg a(Context context0, boolean z) {
        try {
            return new hg(context0, hg.a(hk.class));
        }
        catch(Throwable throwable0) {
            if(!z) {
                hd.c(throwable0, "sd", "gdb");
            }
            return null;
        }
    }

    private boolean a(List list0, gm gm0) {
        for(Object object0: list0) {
            if(!((gm)object0).equals(gm0)) {
                continue;
            }
            return false;
        }
        return true;
    }

    public List a() {
    }

    public void a(gm gm0) {
    }
}

