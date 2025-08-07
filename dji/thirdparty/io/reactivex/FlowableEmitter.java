package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Cancellable;

public interface FlowableEmitter extends Emitter {
    boolean isCancelled();

    long requested();

    FlowableEmitter serialize();

    void setCancellable(Cancellable arg1);

    void setDisposable(Disposable arg1);
}

