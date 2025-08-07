package dji.thirdparty.io.reactivex.disposables;

import java.util.concurrent.Future;

final class FutureDisposable extends ReferenceDisposable {
    private final boolean allowInterrupt;
    private static final long serialVersionUID;

    FutureDisposable(Future future0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.ReferenceDisposable
    protected void onDisposed(Object object0) {
    }

    protected void onDisposed(Future future0) {
    }
}

