package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.IdentityHashMap;
import java.util.List;

class WrapperItemKeyedDataSource extends ItemKeyedDataSource {
    private final ItemKeyedDataSource azb;
    final Function azc;
    private final IdentityHashMap azd;

    WrapperItemKeyedDataSource(ItemKeyedDataSource itemKeyedDataSource0, Function function0) {
    }

    List Wwwwwwwwwwwwwwwwwww(List list0) {
    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.ItemKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams itemKeyedDataSource$LoadParams0, LoadCallback itemKeyedDataSource$LoadCallback0) {

        class androidx.paging.WrapperItemKeyedDataSource.3 extends LoadCallback {
            final WrapperItemKeyedDataSource azf;
            final LoadCallback azg;

            androidx.paging.WrapperItemKeyedDataSource.3(WrapperItemKeyedDataSource wrapperItemKeyedDataSource0, LoadCallback itemKeyedDataSource$LoadCallback0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onError(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onResult(List list0) {
            }
        }

    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.ItemKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams itemKeyedDataSource$LoadInitialParams0, LoadInitialCallback itemKeyedDataSource$LoadInitialCallback0) {

        class androidx.paging.WrapperItemKeyedDataSource.1 extends LoadInitialCallback {
            final LoadInitialCallback aze;
            final WrapperItemKeyedDataSource azf;

            androidx.paging.WrapperItemKeyedDataSource.1(WrapperItemKeyedDataSource wrapperItemKeyedDataSource0, LoadInitialCallback itemKeyedDataSource$LoadInitialCallback0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onError(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onResult(List list0) {
            }
        }

    }

    @Override  // androidx.paging.ItemKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams itemKeyedDataSource$LoadParams0, LoadCallback itemKeyedDataSource$LoadCallback0) {

        class androidx.paging.WrapperItemKeyedDataSource.2 extends LoadCallback {
            final WrapperItemKeyedDataSource azf;
            final LoadCallback azg;

            androidx.paging.WrapperItemKeyedDataSource.2(WrapperItemKeyedDataSource wrapperItemKeyedDataSource0, LoadCallback itemKeyedDataSource$LoadCallback0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onError(Throwable throwable0) {
            }

            @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
            public void onResult(List list0) {
            }
        }

    }

    @Override  // androidx.paging.ItemKeyedDataSource
    public Object getKey(Object object0) {
        IdentityHashMap identityHashMap0 = this.azd;
        synchronized(identityHashMap0) {
            return this.azd.get(object0);
        }
    }

    @Override  // androidx.paging.DataSource
    public void invalidate() {
    }

    @Override  // androidx.paging.DataSource
    public boolean isInvalid() {
        return this.azb.isInvalid();
    }
}

