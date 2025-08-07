package com.amap.api.mapcore.util;

import com.amap.api.maps.model.MultiPointItem;
import java.util.Collection;
import java.util.List;

public class ay {
    private final au a;
    private final int b;
    private int c;
    private List d;
    private List e;

    private ay(int v, int v1, int v2, int v3, int v4) {
    }

    protected ay(au au0) {
        this(au0, 0);
    }

    private ay(au au0, int v) {
    }

    private int a(int v) {
    }

    private void a(int v, int v1, MultiPointItem multiPointItem0) {
    }

    private void a(au au0, Collection collection0, float f, double f1) {
        if(!this.a.a(au0)) {
            return;
        }
        List list0 = this.d;
        if(list0 != null) {
            int v = (int)(((float)list0.size()) * f);
            for(int v1 = 0; v1 < v; ++v1) {
                MultiPointItem multiPointItem0 = (MultiPointItem)this.d.get(v1);
                if(au0.a(multiPointItem0.getIPoint())) {
                    collection0.add(multiPointItem0);
                }
            }
        }
        if((f1 > 0.0)) {
            double f2 = (((double)this.a.d) - ((double)this.a.b)) * (((double)this.a.c) - ((double)this.a.a)) / f1;
            if((f2 < 0.7)) {
                return;
            }
            f = f2 > 1.0 ? 1.0f : ((float)(4.8188 * f2 * f2 - f2 * 4.9339 + 1.1093));
        }
        List list1 = this.e;
        if(list1 != null) {
            for(Object object0: list1) {
                ((ay)object0).a(au0, collection0, f, f1);
            }
        }
    }

    protected void a() {
    }

    protected void a(au au0, Collection collection0, double f) {
    }

    protected void a(MultiPointItem multiPointItem0) {
    }

    private void b() {
    }
}

