package com.amap.api.location;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.loc.en;
import com.loc.f;

public class APSService extends Service {
    f a;
    int b;
    boolean c;

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    public void onCreate(Context context0) {
        try {
            if(this.a == null) {
                this.a = new f(context0);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(this.a == null) {
                this.a = new f(context0);
            }
            this.a.a();
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "APSService", "onCreate");
        }
        super.onCreate();
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }
}

