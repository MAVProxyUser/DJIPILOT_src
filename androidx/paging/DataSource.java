package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class DataSource {
    public static abstract class Factory {
        public Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
            return new Factory(function0) {
                final Function awP;
                final Factory awQ;

                {
                    Factory.this = dataSource$Factory0;
                    this.awP = function0;
                }

                @Override  // androidx.paging.DataSource$Factory
                public DataSource lG() {
                }
            };
        }

        public Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {
        }

        public abstract DataSource lG();
    }

    public interface InvalidatedCallback {
        void onInvalidated();
    }

    static class LoadCallbackHelper {
        final Receiver awK;
        final int awR;
        private final DataSource awS;
        private final Object awT;
        private Executor awU;
        private boolean awV;

        LoadCallbackHelper(DataSource dataSource0, int v, Executor executor0, Receiver pageResult$Receiver0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
            if(v >= 0) {
                if(list0.size() + v <= v1) {
                    if(list0.size() == 0 && v1 > 0) {
                        throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
                    }
                    return;
                }
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
            throw new IllegalArgumentException("Position must be non-negative");
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PageResult pageResult0, Throwable throwable0, boolean z) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PageResult pageResult0, Throwable throwable0, boolean z) {

            class androidx.paging.DataSource.LoadCallbackHelper.1 implements Runnable {
                final PageResult awW;
                final boolean awX;
                final LoadCallbackHelper awY;
                final Throwable val$error;

                androidx.paging.DataSource.LoadCallbackHelper.1(LoadCallbackHelper dataSource$LoadCallbackHelper0, PageResult pageResult0, Throwable throwable0, boolean z) {
                }

                @Override
                public void run() {
                }
            }

        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PageResult pageResult0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0) {
        }

        boolean lH() {
        }
    }

    private AtomicBoolean aqH;
    private CopyOnWriteArrayList awN;

    public abstract DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function arg1);

    public abstract DataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
    }

    static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0) {

        final class androidx.paging.DataSource.1 implements Function {
            final Function awO;

            androidx.paging.DataSource.1(Function function0) {
                this.awO = function0;
                super();
            }

            @Override  // androidx.arch.core.util.Function
            public Object apply(Object object0) {
                return this.apply(((List)object0));
            }

            public List apply(List list0) {
            }
        }

    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InvalidatedCallback dataSource$InvalidatedCallback0) {
        this.awN.add(dataSource$InvalidatedCallback0);
    }

    public void invalidate() {
    }

    public boolean isInvalid() {
    }

    abstract boolean ly();
}

