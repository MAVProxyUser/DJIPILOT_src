package dji.thirdparty.io.reactivex.flowables;

import dji.thirdparty.io.reactivex.Flowable;

public abstract class GroupedFlowable extends Flowable {
    final Object key;

    protected GroupedFlowable(Object object0) {
        this.key = object0;
    }

    public Object getKey() {
    }
}

