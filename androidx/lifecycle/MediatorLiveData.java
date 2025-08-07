package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;

public class MediatorLiveData extends MutableLiveData {
    static class Source implements Observer {
        final LiveData aqG;
        final Observer aru;
        int mVersion;

        Source(LiveData liveData0, Observer observer0) {
        }

        void kK() {
            this.aqG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }

        void kL() {
        }

        @Override  // androidx.lifecycle.Observer
        public void onChanged(Object object0) {
        }
    }

    private SafeIterableMap arw;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveData liveData0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveData liveData0, Observer observer0) {
    }

    @Override  // androidx.lifecycle.LiveData
    protected void kG() {
    }

    @Override  // androidx.lifecycle.LiveData
    protected void onActive() {
    }
}

