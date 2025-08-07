package dji.sdksharedlib.store;

import dji.log.DJILog;
import dji.log.GlobalConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;

public class DJISDKCacheStoreLayer {
    private static final String TAG;
    private Lock lock;
    protected final ConcurrentHashMap mqG;
    private DJISDKCacheListenerLayer mqH;

    public boolean Illlllllllllllll(String s, int v) {
        boolean z;
        this.lock.lock();
        try {
            Set set0 = this.mqG.keySet();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: set0) {
                DJISDKCacheKey dJISDKCacheKey0 = (DJISDKCacheKey)object0;
                if(!dJISDKCacheKey0.dXv().equals(s) || dJISDKCacheKey0.getIndex() != v) {
                    continue;
                }
                arrayList0.add(dJISDKCacheKey0);
            }
            z = false;
            Iterator iterator1 = arrayList0.iterator();
            while(true) {
            label_12:
                if(!iterator1.hasNext()) {
                    goto label_25;
                }
                Object object1 = iterator1.next();
                DJISDKCacheKey dJISDKCacheKey1 = (DJISDKCacheKey)object1;
                DJISDKCacheParamValue dJISDKCacheParamValue0 = (DJISDKCacheParamValue)this.mqG.get(dJISDKCacheKey1);
                this.mqG.remove(dJISDKCacheKey1);
                if(this.mqH != null) {
                    this.mqH.valueChange(dJISDKCacheKey1, dJISDKCacheParamValue0, null);
                }
                break;
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        z = true;
        goto label_12;
    label_25:
        this.lock.unlock();
        return z;
    }

    public void Illllllllllllllll(String s, int v) {
        if(GlobalConfig.LOG_DEBUGGABLE) {
            new Thread(s, v) {
                final String mqI;
                final DJISDKCacheStoreLayer mqJ;
                final int val$index;

                @Override
                public void run() {
                }
            }.start();
            return;
        }
        DJILog.e("DJISDKCacheStoreLayer", "not debuggable can\'t dump the keys", new Object[0]);
    }

    public boolean Wwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        boolean z;
        this.lock.lock();
        if(dJISDKCacheKey0 == null) {
        label_13:
            z = false;
        }
        else {
            try {
                if(this.mqG.containsKey(dJISDKCacheKey0)) {
                    DJISDKCacheParamValue dJISDKCacheParamValue0 = (DJISDKCacheParamValue)this.mqG.get(dJISDKCacheKey0);
                    this.mqG.remove(dJISDKCacheKey0);
                    if(this.mqH != null) {
                        this.mqH.valueChange(dJISDKCacheKey0, dJISDKCacheParamValue0, null);
                    }
                    goto label_11;
                }
                else {
                    goto label_13;
                }
                goto label_16;
            }
            catch(Throwable throwable0) {
                this.lock.unlock();
                throw throwable0;
            }
        label_11:
            z = true;
        }
    label_16:
        this.lock.unlock();
        return z;
    }

    public DJISDKCacheParamValue Wwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        if(arr_dJISDKCacheKey == null) {
            return null;
        }
        List list0 = new ArrayList();
        for(int v = 0; v < arr_dJISDKCacheKey.length; ++v) {
            DJISDKCacheParamValue dJISDKCacheParamValue0 = this.Wwwwwwwwwww(arr_dJISDKCacheKey[v]);
            if(dJISDKCacheParamValue0 == null) {
                return null;
            }
            list0.add(dJISDKCacheParamValue0);
        }
        return list0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1) {
        boolean z;
        this.lock.lock();
        try {
            Set set0 = this.mqG.keySet();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: set0) {
                DJISDKCacheKey dJISDKCacheKey0 = (DJISDKCacheKey)object0;
                if(dJISDKCacheKey0.dXv() == null || !dJISDKCacheKey0.dXv().equals(s) || dJISDKCacheKey0.getIndex() != v || dJISDKCacheKey0.dXw() == null || !dJISDKCacheKey0.dXw().equals(s1) || dJISDKCacheKey0.dXx() != v1) {
                    continue;
                }
                arrayList0.add(dJISDKCacheKey0);
            }
            z = false;
            Iterator iterator1 = arrayList0.iterator();
            while(true) {
            label_12:
                if(!iterator1.hasNext()) {
                    goto label_25;
                }
                Object object1 = iterator1.next();
                DJISDKCacheKey dJISDKCacheKey1 = (DJISDKCacheKey)object1;
                DJISDKCacheParamValue dJISDKCacheParamValue0 = (DJISDKCacheParamValue)this.mqG.get(dJISDKCacheKey1);
                this.mqG.remove(dJISDKCacheKey1);
                if(this.mqH != null) {
                    this.mqH.valueChange(dJISDKCacheKey1, dJISDKCacheParamValue0, null);
                }
                break;
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        z = true;
        goto label_12;
    label_25:
        this.lock.unlock();
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheKey dJISDKCacheKey0) {
        DJISDKCacheListenerLayer dJISDKCacheListenerLayer0 = this.mqH;
        if(dJISDKCacheListenerLayer0 != null) {
            dJISDKCacheListenerLayer0.valueChange(dJISDKCacheKey0, null, dJISDKCacheParamValue0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
        this.mqH = dJISDKCacheListenerLayer0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void destroy() {
    }

    public void onEvent3BackgroundThread(DumpKeys dumpKeys0) {
    }

    public void test() {
        dji.sdksharedlib.store.DJISDKCacheStoreLayer.2 dJISDKCacheStoreLayer$20 = new TimerTask() {
            final DJISDKCacheStoreLayer mqJ;

            @Override
            public void run() {
            }
        };
        new Timer(true).scheduleAtFixedRate(dJISDKCacheStoreLayer$20, 0L, 2000L);
    }
}

