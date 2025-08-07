package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Map.Entry;

public abstract class LiveData {
    class AlwaysActiveObserver extends ObserverWrapper {
        final LiveData ars;

        AlwaysActiveObserver(LiveData liveData0, Observer observer0) {
        }

        @Override  // androidx.lifecycle.LiveData$ObserverWrapper
        boolean kI() {
            return true;
        }
    }

    class LifecycleBoundObserver extends ObserverWrapper implements LifecycleEventObserver {
        final LiveData ars;
        final LifecycleOwner art;

        LifecycleBoundObserver(LiveData liveData0, LifecycleOwner lifecycleOwner0, Observer observer0) {
        }

        @Override  // androidx.lifecycle.LiveData$ObserverWrapper
        boolean Wwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
            return this.art == lifecycleOwner0;
        }

        @Override  // androidx.lifecycle.LifecycleEventObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Event lifecycle$Event0) {
        }

        @Override  // androidx.lifecycle.LiveData$ObserverWrapper
        boolean kI() {
        }

        @Override  // androidx.lifecycle.LiveData$ObserverWrapper
        void kJ() {
        }
    }

    abstract class ObserverWrapper {
        final LiveData ars;
        final Observer aru;
        int arv;
        boolean mActive;

        ObserverWrapper(LiveData liveData0, Observer observer0) {
        }

        void O000000000(boolean z) {
            if(z == this.mActive) {
                return;
            }
            this.mActive = z;
            int v = 1;
            int v1 = this.ars.arl == 0 ? 1 : 0;
            LiveData liveData0 = this.ars;
            int v2 = liveData0.arl;
            if(!this.mActive) {
                v = -1;
            }
            liveData0.arl = v2 + v;
            if(v1 != 0 && (this.mActive)) {
                this.ars.onActive();
            }
            if(this.ars.arl == 0 && !this.mActive) {
                this.ars.kG();
            }
            if(this.mActive) {
                this.ars.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
        }

        abstract boolean kI();

        void kJ() {
        }
    }

    final Object arh;
    static final int ari;
    static final Object arj;
    private SafeIterableMap ark;
    int arl;
    private volatile Object arm;
    volatile Object aro;
    private boolean arp;
    private boolean arq;
    private final Runnable arr;
    private int mVersion;

    static {
    }

    public LiveData() {
    }

    public LiveData(Object object0) {
        this.arh = new Object();
        this.ark = new SafeIterableMap();
        this.arl = 0;
        this.aro = LiveData.arj;
        this.arr = new Runnable() {
            final LiveData ars;

            @Override
            public void run() {
            }
        };
        this.arm = object0;
        this.mVersion = 0;
    }

    static void Illlllllllllllllllllllllll(String s) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkk(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObserverWrapper liveData$ObserverWrapper0) {
        if(this.arp) {
            this.arq = true;
            return;
        }
        this.arp = true;
        do {
            this.arq = false;
            if(liveData$ObserverWrapper0 == null) {
                IteratorWithAdditions safeIterableMap$IteratorWithAdditions0 = this.ark.aH();
                while(safeIterableMap$IteratorWithAdditions0.hasNext()) {
                    Object object0 = safeIterableMap$IteratorWithAdditions0.next();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ObserverWrapper)((Map.Entry)object0).getValue()));
                    if(this.arq) {
                        break;
                    }
                }
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveData$ObserverWrapper0);
                liveData$ObserverWrapper0 = null;
            }
        }
        while(this.arq);
        this.arp = false;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObserverWrapper liveData$ObserverWrapper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Observer observer0) {
        LiveData.Illlllllllllllllllllllllll("observe");
        if(lifecycleOwner0.getLifecycle().kB() == State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver liveData$LifecycleBoundObserver0 = new LifecycleBoundObserver(this, lifecycleOwner0, observer0);
        ObserverWrapper liveData$ObserverWrapper0 = (ObserverWrapper)this.ark.putIfAbsent(observer0, liveData$LifecycleBoundObserver0);
        if(liveData$ObserverWrapper0 != null && !liveData$ObserverWrapper0.Wwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if(liveData$ObserverWrapper0 != null) {
            return;
        }
        lifecycleOwner0.getLifecycle().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveData$LifecycleBoundObserver0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public Object getValue() {
    }

    int getVersion() {
    }

    public boolean hasObservers() {
    }

    protected void kG() {
    }

    public boolean kH() {
    }

    protected void onActive() {
    }

    protected void setValue(Object object0) {
        LiveData.Illlllllllllllllllllllllll("setValue");
        ++this.mVersion;
        this.arm = object0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }
}

