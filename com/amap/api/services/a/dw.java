package com.amap.api.services.a;

import java.io.File;

public class dw extends ea {
    private int b;
    private String c;

    public dw(int v, String s, ea ea0) {
    }

    public int a(String s) {
        try {
            File file0 = new File(s);
            return file0.exists() ? file0.list().length : 0;
        }
        catch(Throwable throwable0) {
            cf.c(throwable0, "fus", "gfn");
            return 0;
        }
    }

    @Override  // com.amap.api.services.a.ea
    protected boolean a() {
    }
}

