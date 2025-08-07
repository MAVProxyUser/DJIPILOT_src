package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.List;

class WrapperPositionalDataSource extends PositionalDataSource {
    private final PositionalDataSource ayM;
    final Function azc;

    WrapperPositionalDataSource(PositionalDataSource positionalDataSource0, Function function0) {
        this.ayM = positionalDataSource0;
        this.azc = function0;
    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.DataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    @Override  // androidx.paging.PositionalDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams positionalDataSource$LoadInitialParams0, LoadInitialCallback positionalDataSource$LoadInitialCallback0) {

        class androidx.paging.WrapperPositionalDataSource.1 extends LoadInitialCallback {
            final LoadInitialCallback azl;
            final WrapperPositionalDataSource azm;

            androidx.paging.WrapperPositionalDataSource.1(LoadInitialCallback positionalDataSource$LoadInitialCallback0) {
                WrapperPositionalDataSource.this = wrapperPositionalDataSource0;
                this.azl = positionalDataSource$LoadInitialCallback0;
            }

            @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
                List list1 = DataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WrapperPositionalDataSource.this.azc, list0);
                this.azl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, v, v1);
            }

            @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
                this.azl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0);
            }

            @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
                List list1 = DataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WrapperPositionalDataSource.this.azc, list0);
                this.azl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, v);
            }

            @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
            public void onError(Throwable throwable0) {
            }
        }

    }

    @Override  // androidx.paging.PositionalDataSource
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadRangeParams positionalDataSource$LoadRangeParams0, LoadRangeCallback positionalDataSource$LoadRangeCallback0) {

        class androidx.paging.WrapperPositionalDataSource.2 extends LoadRangeCallback {
            final WrapperPositionalDataSource azm;
            final LoadRangeCallback azn;

            androidx.paging.WrapperPositionalDataSource.2(WrapperPositionalDataSource wrapperPositionalDataSource0, LoadRangeCallback positionalDataSource$LoadRangeCallback0) {
            }

            @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
            public void onError(Throwable throwable0) {
            }

            @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
            public void onResult(List list0) {
                List list1 = DataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.azm.azc, list0);
                this.azn.onResult(list1);
            }
        }

    }

    @Override  // androidx.paging.DataSource
    public void invalidate() {
    }

    @Override  // androidx.paging.DataSource
    public boolean isInvalid() {
    }
}

