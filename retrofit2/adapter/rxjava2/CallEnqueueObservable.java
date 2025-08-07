package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

final class CallEnqueueObservable extends Observable {
    static final class CallCallback implements Disposable, Callback {
        private final Call call;
        private final Observer observer;
        boolean terminated;

        CallCallback(Call call0, Observer observer0) {
            this.terminated = false;
            this.call = call0;
            this.observer = observer0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // retrofit2.Callback
        public void onFailure(Call call0, Throwable throwable0) {
            if(call0.isCanceled()) {
                return;
            }
            try {
                this.observer.onError(throwable0);
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                RxJavaPlugins.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
            }
        }

        @Override  // retrofit2.Callback
        public void onResponse(Call call0, Response response0) {
        }
    }

    private final Call originalCall;

    CallEnqueueObservable(Call call0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

