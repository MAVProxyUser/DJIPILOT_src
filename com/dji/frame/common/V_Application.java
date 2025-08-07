package com.dji.frame.common;

import android.app.Application;
import dji.thirdparty.afinal.FinalBitmap;
import dji.thirdparty.afinal.FinalDb;
import dji.thirdparty.afinal.FinalHttp;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class V_Application extends Application {
    public interface OnLowMemoryListener {
        void Pr();
    }

    private FinalDb bGt;
    private FinalBitmap caP;
    private V_SoundPool caQ;
    private ArrayList caR;
    private FinalHttp finalHttp;

    public FinalHttp Po() {
    }

    public FinalDb Pp() {
    }

    public V_SoundPool Pq() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLowMemoryListener v_Application$OnLowMemoryListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLowMemoryListener v_Application$OnLowMemoryListener0) {
    }

    @Override  // android.app.Application
    public void onLowMemory() {
        super.onLowMemory();
        int v = 0;
        while(v < this.caR.size()) {
            OnLowMemoryListener v_Application$OnLowMemoryListener0 = (OnLowMemoryListener)((WeakReference)this.caR.get(v)).get();
            if(v_Application$OnLowMemoryListener0 == null) {
                this.caR.remove(v);
                continue;
            }
            v_Application$OnLowMemoryListener0.Pr();
            ++v;
        }
    }
}

