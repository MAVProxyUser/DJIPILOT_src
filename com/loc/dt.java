package com.loc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class dt {
    public boolean a;
    private String b;
    private Context c;
    private boolean d;
    private ServiceConnection e;
    private Intent f;
    private String g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private List o;
    private boolean p;

    public dt(Context context0) {
    }

    public final void a() {
    }

    public final void b() {

        final class com.loc.dt.1 implements ServiceConnection {
            final dt a;

            com.loc.dt.1(dt dt0) {
            }

            @Override  // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
            }

            @Override  // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName0) {
            }
        }

    }

    public final void c() {
        if(this.p) {
            return;
        }
        try {
            if(em.b(this.c)) {
                this.f.putExtra("appkey", this.b);
                this.f.setComponent(new ComponentName(this.g, this.h));
                goto label_5;
            }
        }
        catch(Throwable unused_ex) {
        }
        goto label_18;
        try {
        label_5:
            this.i = this.c.bindService(this.f, this.e, 1);
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(!this.i) {
                ArrayList arrayList0 = em.f();
                if(arrayList0 != null) {
                    Iterator iterator0 = arrayList0.iterator();
                    while(true) {
                    label_10:
                        if(!iterator0.hasNext()) {
                            break;
                        }
                        Object object0 = iterator0.next();
                        String s = (String)object0;
                        if(s.equals(this.h)) {
                            goto label_10;
                        }
                        this.f.setComponent(new ComponentName(this.g, s));
                        goto label_15;
                    }
                }
            }
            goto label_17;
        }
        catch(Throwable unused_ex) {
            goto label_18;
        }
        try {
        label_15:
            this.i = this.c.bindService(this.f, this.e, 1);
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(!this.i) {
                goto label_10;
            }
        label_17:
            this.l = true;
        }
        catch(Throwable unused_ex) {
        }
    label_18:
        this.p = true;
    }
}

