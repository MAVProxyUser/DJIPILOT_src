package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import java.util.List;

public class o {
    private long a;
    private Context b;
    private IAMapDelegate c;
    private List d;
    private List e;

    public o(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    public GL3DModel a(GL3DModelOptions gL3DModelOptions0) {
    }

    public void a() {
        for(Object object0: this.d) {
            cr cr0 = (cr)object0;
            if(!cr0.isVisible()) {
                continue;
            }
            cr0.a();
        }
    }

    public void a(int v) {
    }

    public void a(String s) {
    }

    public boolean a(cr cr0) {
    }

    public void b() {
    }

    public void c() {
        List list0 = this.d;
        if(list0 != null) {
            for(Object object0: list0) {
                ((cr)object0).destroy();
            }
            this.d.clear();
        }
    }

    public void d() {
    }
}

