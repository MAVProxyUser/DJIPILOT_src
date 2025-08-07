package androidx.paging;

import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;

public final class LivePagedListBuilder {
    private Object axf;
    private Config axg;
    private Factory axh;
    private BoundaryCallback axi;
    private Executor axj;

    public LivePagedListBuilder(Factory dataSource$Factory0, int v) {
    }

    public LivePagedListBuilder(Factory dataSource$Factory0, Config pagedList$Config0) {
    }

    public LivePagedListBuilder Kkkkkkkkkkkkkkk(Object object0) {
    }

    public LivePagedListBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0) {
    }

    private static LiveData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Config pagedList$Config0, BoundaryCallback pagedList$BoundaryCallback0, Factory dataSource$Factory0, Executor executor0, Executor executor1) {

        final class androidx.paging.LivePagedListBuilder.1 extends ComputableLiveData {
            private DataSource awS;
            private PagedList axk;
            private final InvalidatedCallback axl;
            final Object axm;
            final Factory axn;
            final Config axo;
            final Executor axp;
            final Executor axq;
            final BoundaryCallback axr;

            androidx.paging.LivePagedListBuilder.1(Executor executor0, Object object0, Factory dataSource$Factory0, Config pagedList$Config0, Executor executor1, Executor executor2, BoundaryCallback pagedList$BoundaryCallback0) {
            }

            @Override  // androidx.lifecycle.ComputableLiveData
            public Object compute() {
            }

            protected PagedList lJ() {
            }

            class androidx.paging.LivePagedListBuilder.1.1 implements InvalidatedCallback {
                final androidx.paging.LivePagedListBuilder.1 axs;

                androidx.paging.LivePagedListBuilder.1.1(androidx.paging.LivePagedListBuilder.1 livePagedListBuilder$10) {
                }

                @Override  // androidx.paging.DataSource$InvalidatedCallback
                public void onInvalidated() {
                }
            }

        }

    }

    public LivePagedListBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryCallback pagedList$BoundaryCallback0) {
    }

    public LiveData lI() {
    }
}

