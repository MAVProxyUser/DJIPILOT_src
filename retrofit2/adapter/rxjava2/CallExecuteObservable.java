package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import retrofit2.Call;

final class CallExecuteObservable extends Observable {
    static final class CallDisposable implements Disposable {
        private final Call call;

        CallDisposable(Call call0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.call.cancel();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    private final Call originalCall;

    CallExecuteObservable(Call call0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

