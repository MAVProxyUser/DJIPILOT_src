package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class PageKeyedDataSource extends ContiguousDataSource {
    public static abstract class LoadCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, Object arg2);

        public void onError(Throwable throwable0) {
        }
    }

    static class LoadCallbackImpl extends LoadCallback {
        final LoadCallbackHelper awZ;
        private final PageKeyedDataSource axw;

        LoadCallbackImpl(PageKeyedDataSource pageKeyedDataSource0, int v, Executor executor0, Receiver pageResult$Receiver0) {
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

    public static abstract class LoadInitialCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            throw new IllegalStateException("You must implement onRetryableError if implementing your own load callback");
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, int arg2, int arg3, Object arg4, Object arg5);

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, Object arg2, Object arg3);

        public void onError(Throwable throwable0) {
        }
    }

    static class LoadInitialCallbackImpl extends LoadInitialCallback {
        final LoadCallbackHelper awZ;
        private final boolean axa;
        private final PageKeyedDataSource axw;

        LoadInitialCallbackImpl(PageKeyedDataSource pageKeyedDataSource0, boolean z, Receiver pageResult$Receiver0) {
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
        }
    }

    public static class LoadInitialParams {
        public final int axc;
        public final boolean axd;

        public LoadInitialParams(int v, boolean z) {
        }
    }

    public static class LoadParams {
        public final int axc;
        public final Object key;

        public LoadParams(Object object0, int v) {
            this.key = object0;
            this.axc = v;
        }
    }

    private final Object axt;
    private Object axu;
    private Object axv;

    void Kkkkkkkkkkkkk(Object object0) {
    }

    void Kkkkkkkkkkkkkk(Object object0) {
    }

    public final PageKeyedDataSource Wwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(PageKeyedDataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0));
    }

    public final PageKeyedDataSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwww(function0);
    }

    @Override  // androidx.paging.ContiguousDataSource
    final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    @Override  // androidx.paging.DataSource
    public DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
    }

    @Override  // androidx.paging.ContiguousDataSource
    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, int v1, Executor executor0, Receiver pageResult$Receiver0) {
        Object object1 = this.lK();
        if(object1 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LoadParams(object1, v1), new LoadCallbackImpl(this, 2, executor0, pageResult$Receiver0));
            return;
        }
        pageResult$Receiver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, PageResult.lM());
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

    private Object lK() {
        Object object0 = this.axt;
        synchronized(object0) {
            return this.axv;
        }
    }

    private Object lL() {
    }

    @Override  // androidx.paging.ContiguousDataSource
    boolean lz() {
    }
}

