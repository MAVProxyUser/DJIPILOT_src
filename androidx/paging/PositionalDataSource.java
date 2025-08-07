package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class PositionalDataSource extends DataSource {
    static class ContiguousWithoutPlaceholdersWrapper extends ContiguousDataSource {
        final PositionalDataSource ayM;

        ContiguousWithoutPlaceholdersWrapper(PositionalDataSource positionalDataSource0) {
            this.ayM = positionalDataSource0;
        }

        Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
        }

        @Override  // androidx.paging.DataSource
        public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        }

        @Override  // androidx.paging.ContiguousDataSource
        Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
        }

        @Override  // androidx.paging.DataSource
        public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        }

        @Override  // androidx.paging.ContiguousDataSource
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, int v1, Executor executor0, Receiver pageResult$Receiver0) {
            if(v - 1 < 0) {
                this.ayM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, v - 1, 0, executor0, pageResult$Receiver0);
                return;
            }
            int v2 = Math.min(v1, v);
            this.ayM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, v - 1 - v2 + 1, v2, executor0, pageResult$Receiver0);
        }

        @Override  // androidx.paging.DataSource
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
        }

        @Override  // androidx.paging.ContiguousDataSource
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, int v1, Executor executor0, Receiver pageResult$Receiver0) {
        }

        @Override  // androidx.paging.DataSource
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
            this.ayM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSource$InvalidatedCallback0);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, int v, int v1, boolean z, Executor executor0, Receiver pageResult$Receiver0) {
        }

        @Override  // androidx.paging.ContiguousDataSource
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, boolean z, Executor executor0, Receiver pageResult$Receiver0) {
        }

        @Override  // androidx.paging.DataSource
        public void invalidate() {
            this.ayM.invalidate();
        }

        @Override  // androidx.paging.DataSource
        public boolean isInvalid() {
        }
    }

    public static abstract class LoadInitialCallback {
        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, int arg2, int arg3);

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, int arg2);

        public void onError(Throwable throwable0) {
        }
    }

    static class LoadInitialCallbackImpl extends LoadInitialCallback {
        final LoadCallbackHelper awZ;
        private final boolean axa;
        private final int ayi;

        LoadInitialCallbackImpl(PositionalDataSource positionalDataSource0, boolean z, int v, Receiver pageResult$Receiver0) {
            this.awZ = new LoadCallbackHelper(positionalDataSource0, 0, null, pageResult$Receiver0);
            this.axa = z;
            this.ayi = v;
            if(this.ayi >= 1) {
                return;
            }
            throw new IllegalArgumentException("Page size must be non-negative");
        }

        @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
        }

        @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
        }

        @Override  // androidx.paging.PositionalDataSource$LoadInitialCallback
        public void onError(Throwable throwable0) {
        }
    }

    public static class LoadInitialParams {
        public final int axc;
        public final boolean axd;
        public final int ayN;
        public final int ayd;

        public LoadInitialParams(int v, int v1, int v2, boolean z) {
        }
    }

    public static abstract class LoadRangeCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        public void onError(Throwable throwable0) {
        }

        public abstract void onResult(List arg1);
    }

    static class LoadRangeCallbackImpl extends LoadRangeCallback {
        private LoadCallbackHelper awZ;
        private final int ayA;

        LoadRangeCallbackImpl(PositionalDataSource positionalDataSource0, int v, int v1, Executor executor0, Receiver pageResult$Receiver0) {
            this.awZ = new LoadCallbackHelper(positionalDataSource0, v, executor0, pageResult$Receiver0);
            this.ayA = v1;
        }

        @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
        public void onError(Throwable throwable0) {
        }

        @Override  // androidx.paging.PositionalDataSource$LoadRangeCallback
        public void onResult(List list0) {
        }
    }

    public static class LoadRangeParams {
        public final int ayO;
        public final int ayP;

        public LoadRangeParams(int v, int v1) {
        }
    }

    public final PositionalDataSource Wwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww(PositionalDataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0));
    }

    public final PositionalDataSource Wwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams positionalDataSource$LoadInitialParams0, int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams positionalDataSource$LoadInitialParams0, int v, int v1) {
    }

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Executor executor0, Receiver pageResult$Receiver0) {
        LoadRangeCallbackImpl positionalDataSource$LoadRangeCallbackImpl0 = new LoadRangeCallbackImpl(this, v, v1, executor0, pageResult$Receiver0);
        if(v2 == 0) {
            positionalDataSource$LoadRangeCallbackImpl0.onResult(Collections.emptyList());
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LoadRangeParams(v1, v2), positionalDataSource$LoadRangeCallbackImpl0);
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams arg1, LoadInitialCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadRangeParams arg1, LoadRangeCallback arg2);

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1, int v2, Executor executor0, Receiver pageResult$Receiver0) {
    }

    @Override  // androidx.paging.DataSource
    boolean ly() {
    }

    ContiguousDataSource mo() {
    }
}

