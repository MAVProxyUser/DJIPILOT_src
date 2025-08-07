package androidx.lifecycle;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class ComputableLiveData {
    final Executor aqF;
    final LiveData aqG;
    final AtomicBoolean aqH;
    final AtomicBoolean aqI;
    final Runnable aqJ;
    final Runnable aqK;

    public ComputableLiveData() {
    }

    public ComputableLiveData(Executor executor0) {

        class androidx.lifecycle.ComputableLiveData.1 extends LiveData {
            final ComputableLiveData aqL;

            androidx.lifecycle.ComputableLiveData.1(ComputableLiveData computableLiveData0) {
            }

            @Override  // androidx.lifecycle.LiveData
            protected void onActive() {
            }
        }

    }

    protected abstract Object compute();

    public void invalidate() {
    }

    public LiveData kA() {
        return this.aqG;
    }

    class androidx.lifecycle.ComputableLiveData.2 implements Runnable {
        final ComputableLiveData aqL;

        androidx.lifecycle.ComputableLiveData.2(ComputableLiveData computableLiveData0) {
        }

        @Override
        public void run() {
        }
    }


    class androidx.lifecycle.ComputableLiveData.3 implements Runnable {
        final ComputableLiveData aqL;

        androidx.lifecycle.ComputableLiveData.3(ComputableLiveData computableLiveData0) {
        }

        @Override
        public void run() {
        }
    }

}

