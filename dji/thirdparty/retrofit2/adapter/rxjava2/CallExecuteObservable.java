package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.retrofit2.Call;

final class CallExecuteObservable extends Observable {
    static final class CallDisposable implements Disposable {
        private final Call call;

        CallDisposable(Call call0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.call.isCanceled();
        }
    }

    private final Call originalCall;

    CallExecuteObservable(Call call0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

