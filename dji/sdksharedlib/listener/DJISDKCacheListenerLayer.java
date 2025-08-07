package dji.sdksharedlib.listener;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.util.DJISDKCacheThreadManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DJISDKCacheListenerLayer {
    public interface OnChangeListener {
        void onAdd(DJISDKCacheKey arg1);

        void onRemove(DJISDKCacheKey arg1);
    }

    class ValueChangeRunnable implements Runnable {
        public DJISDKCacheKey key;
        public DJIParamAccessListener listener;
        public DJISDKCacheParamValue newValue;
        public DJISDKCacheParamValue oldValue;

        public ValueChangeRunnable(DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
        }

        public void reset() {
        }

        @Override
        public void run() {
        }
    }

    private static final String TAG;
    private ConcurrentHashMap keyListenersMap;
    private Lock lock;
    private ArrayList onChangeListeners;
    private ReentrantLock recyleLock;
    private List recyleRunnable;

    static ReentrantLock access$000(DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
        return dJISDKCacheListenerLayer0.recyleLock;
    }

    static List access$100(DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
    }

    public void addOnChangeListener(OnChangeListener dJISDKCacheListenerLayer$OnChangeListener0) {
    }

    public boolean containsKey(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
    }

    public void destroy() {
    }

    private Runnable getRunnable(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void init() {
    }

    private void notifyAddEvent(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void notifyRemoveListenerEvent(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public int numberOfListenersOfKeyPath(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public boolean startListeningForUpdates(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
        return this.startListeningForUpdates(dJISDKCacheKey0, dJIParamAccessListener0, true);
    }

    public boolean startListeningForUpdates(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0, boolean z) {
    }

    public void stopListening(DJIParamAccessListener dJIParamAccessListener0) {
    }

    public void stopListeningOnKeyPath(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
    }

    public void valueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheKey0 != null && (dJISDKCacheKey0.isValid())) {
            this.lock.lock();
            try {
                if(this.keyListenersMap != null) {
                    Map map0 = (Map)this.keyListenersMap.get(dJISDKCacheKey0);
                    if(map0 != null) {
                        for(Object object0: map0.keySet()) {
                            DJISDKCacheThreadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getRunnable(((DJIParamAccessListener)object0), dJISDKCacheKey0, dJISDKCacheParamValue0, dJISDKCacheParamValue1), ((Boolean)map0.get(((DJIParamAccessListener)object0))).booleanValue());
                        }
                    }
                }
            }
            catch(Throwable throwable0) {
                this.lock.unlock();
                throw throwable0;
            }
            this.lock.unlock();
            return;
        }
    }
}

