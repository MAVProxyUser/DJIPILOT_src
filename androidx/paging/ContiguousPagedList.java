package androidx.paging;

import java.util.concurrent.Executor;

class ContiguousPagedList extends PagedList implements Callback {
    final ContiguousDataSource awF;
    int awG;
    int awH;
    boolean awI;
    final boolean awJ;
    Receiver awK;
    static final int awL;

    ContiguousPagedList(ContiguousDataSource contiguousDataSource0, Executor executor0, Executor executor1, BoundaryCallback pagedList$BoundaryCallback0, Config pagedList$Config0, Object object0, int v) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illlllllllll(int v, int v1) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illllllllllll(int v, int v1) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illlllllllllll(int v, int v1) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Wwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Wwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
        this.awG = this.awG - v1 - v2;
        if(this.awG > 0) {
            this.lA();
        }
        else {
            this.awt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType.START, LoadState.IDLE, null);
        }
        this.Illlllllll(v, v1);
        this.Illllllllll(0, v2);
        this.au(v2);
    }

    static int Wwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    static int Wwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    @Override  // androidx.paging.PagedList
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, androidx.paging.PagedList.Callback pagedList$Callback0) {
    }

    @Override  // androidx.paging.PagedList
    protected void ap(int v) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void aq(int v) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void ar(int v) {
        throw new IllegalStateException("Tiled callback on ContiguousPagedList");
    }

    private void lA() {

        class androidx.paging.ContiguousPagedList.2 implements Runnable {
            final ContiguousPagedList awM;
            final Object val$item;
            final int val$position;

            androidx.paging.ContiguousPagedList.2(ContiguousPagedList contiguousPagedList0, int v, Object object0) {
            }

            @Override
            public void run() {
                if(this.awM.isDetached()) {
                    return;
                }
                if(this.awM.awF.isInvalid()) {
                    this.awM.detach();
                    return;
                }
                this.awM.awF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$position, this.val$item, this.awM.axg.ayd, this.awM.awo, this.awM.awK);
            }
        }

    }

    private void lB() {
        this.awt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType.END, LoadState.LOADING, null);
        int v = this.axG.lQ();
        int v1 = this.axG.mc() + this.axG.me() - 1 + v;
        Object object0 = this.axG.ml();
        this.axF.execute(new Runnable(v1, object0) {
            final ContiguousPagedList awM;
            final Object val$item;
            final int val$position;

            @Override
            public void run() {
            }
        });
    }

    @Override  // androidx.paging.PagedList
    public DataSource lC() {
    }

    @Override  // androidx.paging.PagedList
    public Object lD() {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void lE() {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void lF() {
    }

    @Override  // androidx.paging.PagedList
    boolean ly() {
    }

    @Override  // androidx.paging.PagedList
    public void retry() {
        super.retry();
        if(this.awt.lV() == LoadState.RETRYABLE_ERROR) {
            this.lA();
        }
        if(this.awt.lW() == LoadState.RETRYABLE_ERROR) {
            this.lB();
        }
    }

    class androidx.paging.ContiguousPagedList.1 extends Receiver {
        final ContiguousPagedList awM;

        androidx.paging.ContiguousPagedList.1(ContiguousPagedList contiguousPagedList0) {
        }

        @Override  // androidx.paging.PageResult$Receiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PageResult pageResult0) {
        }

        @Override  // androidx.paging.PageResult$Receiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0, boolean z) {
        }
    }

}

