package io.reactivex.disposables;

import io.reactivex.functions.Action;
import io.reactivex.internal.util.ExceptionHelper;

final class ActionDisposable extends ReferenceDisposable {
    private static final long serialVersionUID;

    ActionDisposable(Action action0) {
    }

    protected void Wwwwwwwwwwwwww(Action action0) {
        try {
            action0.run();
            return;
        }
        catch(Throwable throwable0) {
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    protected void onDisposed(Object object0) {
    }
}

