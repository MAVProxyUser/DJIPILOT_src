package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.retrofit2.Call;
import dji.thirdparty.retrofit2.Callback;
import dji.thirdparty.retrofit2.Response;

final class CallEnqueueObservable extends Observable {
    static final class CallCallback implements Disposable, Callback {
        private final Call call;
        private final Observer observer;
        boolean terminated;

        CallCallback(Call call0, Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.retrofit2.Callback
        public void onFailure(Call call0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.retrofit2.Callback
        public void onResponse(Call call0, Response response0) {
        }
    }

    private final Call originalCall;

    CallEnqueueObservable(Call call0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

