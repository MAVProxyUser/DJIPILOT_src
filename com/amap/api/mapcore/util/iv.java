package com.amap.api.mapcore.util;

import java.io.ByteArrayOutputStream;

public class iv extends jb {
    ByteArrayOutputStream a;

    public iv() {
        this.a = new ByteArrayOutputStream();
    }

    public iv(jb jb0) {
    }

    @Override  // com.amap.api.mapcore.util.jb
    protected byte[] a(byte[] arr_b) {
    }

    @Override  // com.amap.api.mapcore.util.jb
    public void b(byte[] arr_b) {
        try {
            this.a.write(arr_b);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }
}

