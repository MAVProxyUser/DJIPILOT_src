package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

public final class SingleMaterialize extends Single {
    final Single nne;

    public SingleMaterialize(Single single0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        MaterializeSingleObserver materializeSingleObserver0 = new MaterializeSingleObserver(singleObserver0);
        this.nne.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(materializeSingleObserver0);
    }
}

