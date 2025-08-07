package com.dji.industry.pilot.diagnostic.hms.helper;

import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;

public final class -..Lambda.0QD_bvz-n6C4nj2EF1sNcbmJ-nU implements Consumer {
    private final BehaviorSubject f$0;

    public -..Lambda.0QD_bvz-n6C4nj2EF1sNcbmJ-nU(BehaviorSubject behaviorSubject0) {
    }

    @Override  // io.reactivex.functions.Consumer
    public final void accept(Object object0) {
        this.f$0.onNext(((List)object0));
    }
}

