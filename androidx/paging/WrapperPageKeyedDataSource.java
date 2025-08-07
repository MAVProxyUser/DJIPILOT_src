package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.List;

class WrapperPageKeyedDataSource extends PageKeyedDataSource {
    final Function azc;
    private final PageKeyedDataSource azh;

    WrapperPageKeyedDataSource(PageKeyedDataSource pageKeyedDataSource0, Function function0) {
    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.PageKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams pageKeyedDataSource$LoadParams0, LoadCallback pageKeyedDataSource$LoadCallback0) {

        class androidx.paging.WrapperPageKeyedDataSource.3 extends LoadCallback {
            final WrapperPageKeyedDataSource azj;
            final LoadCallback azk;

            androidx.paging.WrapperPageKeyedDataSource.3(LoadCallback pageKeyedDataSource$LoadCallback0) {
                WrapperPageKeyedDataSource.this = wrapperPageKeyedDataSource0;
                this.azk = pageKeyedDataSource$LoadCallback0;
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void onError(Throwable throwable0) {
            }
        }

    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.PageKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams pageKeyedDataSource$LoadInitialParams0, LoadInitialCallback pageKeyedDataSource$LoadInitialCallback0) {

        class androidx.paging.WrapperPageKeyedDataSource.1 extends LoadInitialCallback {
            final LoadInitialCallback azi;
            final WrapperPageKeyedDataSource azj;

            androidx.paging.WrapperPageKeyedDataSource.1(WrapperPageKeyedDataSource wrapperPageKeyedDataSource0, LoadInitialCallback pageKeyedDataSource$LoadInitialCallback0) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1, Object object0, Object object1) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0, Object object1) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadInitialCallback
            public void onError(Throwable throwable0) {
                this.azi.onError(throwable0);
            }
        }

    }

    @Override  // androidx.paging.PageKeyedDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams pageKeyedDataSource$LoadParams0, LoadCallback pageKeyedDataSource$LoadCallback0) {
        androidx.paging.WrapperPageKeyedDataSource.2 wrapperPageKeyedDataSource$20 = new LoadCallback(pageKeyedDataSource$LoadCallback0) {
            final WrapperPageKeyedDataSource azj;
            final LoadCallback azk;

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0) {
                List list1 = DataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.azj.azc, list0);
                this.azk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, object0);
            }

            @Override  // androidx.paging.PageKeyedDataSource$LoadCallback
            public void onError(Throwable throwable0) {
            }
        };
        this.azh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pageKeyedDataSource$LoadParams0, wrapperPageKeyedDataSource$20);
    }

    @Override  // androidx.paging.DataSource
    public void invalidate() {
        this.azh.invalidate();
    }

    @Override  // androidx.paging.DataSource
    public boolean isInvalid() {
    }
}

