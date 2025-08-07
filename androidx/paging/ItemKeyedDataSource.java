package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class ItemKeyedDataSource extends ContiguousDataSource {
    public static abstract class LoadCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        public void onError(Throwable throwable0) {
        }

        public abstract void onResult(List arg1);
    }

    static class LoadCallbackImpl extends LoadCallback {
        final LoadCallbackHelper awZ;

        LoadCallbackImpl(ItemKeyedDataSource itemKeyedDataSource0, int v, Executor executor0, Receiver pageResult$Receiver0) {
            this.awZ = new LoadCallbackHelper(itemKeyedDataSource0, v, executor0, pageResult$Receiver0);
        }

        @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
        public void onError(Throwable throwable0) {
        }

        @Override  // androidx.paging.ItemKeyedDataSource$LoadCallback
        public void onResult(List list0) {
            if(!this.awZ.lH()) {
                PageResult pageResult0 = new PageResult(list0, 0, 0, 0);
                this.awZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pageResult0);
            }
        }
    }

    public static abstract class LoadInitialCallback extends LoadCallback {
        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, int arg2, int arg3);
    }

    static class LoadInitialCallbackImpl extends LoadInitialCallback {
        final LoadCallbackHelper awZ;
        private final boolean axa;

        LoadInitialCallbackImpl(ItemKeyedDataSource itemKeyedDataSource0, boolean z, Receiver pageResult$Receiver0) {
            this.awZ = new LoadCallbackHelper(itemKeyedDataSource0, 0, null, pageResult$Receiver0);
            this.axa = z;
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

    public static class LoadInitialParams {
        public final Object axb;
        public final int axc;
        public final boolean axd;

        public LoadInitialParams(Object object0, int v, boolean z) {
        }
    }

    public static class LoadParams {
        public final int axc;
        public final Object key;

        public LoadParams(Object object0, int v) {
        }
    }

    public final ItemKeyedDataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    public final ItemKeyedDataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    @Override  // androidx.paging.ContiguousDataSource
    final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0);
    }

    @Override  // androidx.paging.ContiguousDataSource
    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, int v1, Executor executor0, Receiver pageResult$Receiver0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams arg1, LoadCallback arg2);

    @Override  // androidx.paging.ContiguousDataSource
    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, int v1, Executor executor0, Receiver pageResult$Receiver0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams arg1, LoadInitialCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams arg1, LoadCallback arg2);

    @Override  // androidx.paging.ContiguousDataSource
    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, boolean z, Executor executor0, Receiver pageResult$Receiver0) {
    }

    public abstract Object getKey(Object arg1);
}

