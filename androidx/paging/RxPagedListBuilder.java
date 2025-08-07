package androidx.paging;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.functions.Cancellable;
import java.util.concurrent.Executor;

public final class RxPagedListBuilder {
    static class PagingObservableOnSubscribe implements InvalidatedCallback, ObservableOnSubscribe, Cancellable, Runnable {
        private DataSource awS;
        private final Object axf;
        private final Config axg;
        private final Factory axh;
        private final BoundaryCallback axi;
        private final Executor axj;
        private PagedList axk;
        private ObservableEmitter ayV;
        private final Executor aya;

        PagingObservableOnSubscribe(Object object0, Config pagedList$Config0, BoundaryCallback pagedList$BoundaryCallback0, Factory dataSource$Factory0, Executor executor0, Executor executor1) {
            this.axf = object0;
            this.axg = pagedList$Config0;
            this.axi = pagedList$BoundaryCallback0;
            this.axh = dataSource$Factory0;
            this.aya = executor0;
            this.axj = executor1;
        }

        @Override  // io.reactivex.functions.Cancellable
        public void cancel() throws Exception {
        }

        private PagedList mq() {
        }

        @Override  // androidx.paging.DataSource$InvalidatedCallback
        public void onInvalidated() {
        }

        @Override
        public void run() {
        }

        @Override  // io.reactivex.ObservableOnSubscribe
        public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
        }
    }

    private Object axf;
    private Config axg;
    private Factory axh;
    private BoundaryCallback axi;
    private Executor axj;
    private Scheduler ayQ;
    private Scheduler ayR;
    private Executor aya;

    public RxPagedListBuilder(Factory dataSource$Factory0, int v) {
    }

    public RxPagedListBuilder(Factory dataSource$Factory0, Config pagedList$Config0) {
    }

    public RxPagedListBuilder Kkkkkkkkk(Object object0) {
    }

    public RxPagedListBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryCallback pagedList$BoundaryCallback0) {
    }

    public RxPagedListBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {

        class androidx.paging.RxPagedListBuilder.2 implements Executor {
            final RxPagedListBuilder ayT;
            final Scheduler ayU;

            androidx.paging.RxPagedListBuilder.2(RxPagedListBuilder rxPagedListBuilder0, Scheduler scheduler0) {
            }

            @Override
            public void execute(Runnable runnable0) {
                this.ayU.Wwwwwwwwwwwwww(runnable0);
            }
        }

    }

    public RxPagedListBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
        this.ayR = scheduler0;
        this.aya = new Executor(scheduler0.eil()) {
            final Worker ayS;
            final RxPagedListBuilder ayT;

            @Override
            public void execute(Runnable runnable0) {
            }
        };
        return this;
    }

    public Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackpressureStrategy backpressureStrategy0) {
    }

    public Observable mp() {
    }
}

