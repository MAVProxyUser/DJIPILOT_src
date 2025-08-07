package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.Map;

public abstract class fv extends fu {
    public fv(Context context0, Object object0) {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected abstract String a();

    @Override  // com.amap.api.mapcore.util.fu
    protected abstract Object b(String arg1) throws ft;

    @Override  // com.amap.api.mapcore.util.fu
    protected Object f() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public byte[] getEntityBytes() {
        try {
            return this.a().getBytes("utf-8");
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getParams() {
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getRequestHead() {
    }
}

