package androidx.paging;

import java.util.concurrent.Executor;

class TiledPagedList extends PagedList implements Callback {
    Receiver awK;
    final PositionalDataSource ayY;

    TiledPagedList(PositionalDataSource positionalDataSource0, Executor executor0, Executor executor1, BoundaryCallback pagedList$BoundaryCallback0, Config pagedList$Config0, int v) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illlllllllll(int v, int v1) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illllllllllll(int v, int v1) {
        this.Illllllll(v, v1);
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Illlllllllllll(int v, int v1) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Wwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void Wwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    @Override  // androidx.paging.PagedList
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, androidx.paging.PagedList.Callback pagedList$Callback0) {
    }

    @Override  // androidx.paging.PagedList
    protected void ap(int v) {
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void aq(int v) {
        this.Illllllllll(0, v);
    }

    @Override  // androidx.paging.PagedStorage$Callback
    public void ar(int v) {

        class androidx.paging.TiledPagedList.2 implements Runnable {
            final TiledPagedList ayZ;
            final int aza;

            androidx.paging.TiledPagedList.2(TiledPagedList tiledPagedList0, int v) {
            }

            @Override
            public void run() {
                if(this.ayZ.isDetached()) {
                    return;
                }
                int v = this.ayZ.axg.ayd;
                if(this.ayZ.ayY.isInvalid()) {
                    this.ayZ.detach();
                    return;
                }
                int v1 = this.aza * v;
                this.ayZ.ayY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, v1, Math.min(v, this.ayZ.axG.size() - v1), this.ayZ.awo, this.ayZ.awK);
            }
        }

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
        return false;
    }

    class androidx.paging.TiledPagedList.1 extends Receiver {
        final TiledPagedList ayZ;

        androidx.paging.TiledPagedList.1(TiledPagedList tiledPagedList0) {
        }

        @Override  // androidx.paging.PageResult$Receiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PageResult pageResult0) {
        }

        @Override  // androidx.paging.PageResult$Receiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0, boolean z) {
            throw new IllegalStateException("Tiled error handling not yet implemented");
        }
    }

}

