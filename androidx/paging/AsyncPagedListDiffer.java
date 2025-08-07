package androidx.paging;

import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import java.util.List;
import java.util.concurrent.Executor;

public class AsyncPagedListDiffer {
    public interface PagedListListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList arg1, PagedList arg2);
    }

    final ListUpdateCallback awm;
    final AsyncDifferConfig awn;
    Executor awo;
    private boolean awp;
    private PagedList awq;
    private PagedList awr;
    int aws;
    final LoadStateManager awt;
    LoadStateListener awu;
    final List awv;
    private Callback aww;
    private final List mListeners;

    public AsyncPagedListDiffer(ListUpdateCallback listUpdateCallback0, AsyncDifferConfig asyncDifferConfig0) {
    }

    public AsyncPagedListDiffer(Adapter recyclerView$Adapter0, ItemCallback diffUtil$ItemCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedListListener asyncPagedListDiffer$PagedListListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, PagedList pagedList1, Runnable runnable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedListListener asyncPagedListDiffer$PagedListListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, PagedList pagedList1, DiffResult diffUtil$DiffResult0, int v, Runnable runnable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, Runnable runnable0) {

        class androidx.paging.AsyncPagedListDiffer.4 implements Runnable {
            final int awA;
            final PagedList awB;
            final Runnable awC;
            final AsyncPagedListDiffer awx;
            final PagedList awy;
            final PagedList awz;

            androidx.paging.AsyncPagedListDiffer.4(PagedList pagedList0, PagedList pagedList1, int v, PagedList pagedList2, Runnable runnable0) {
                AsyncPagedListDiffer.this = asyncPagedListDiffer0;
                this.awy = pagedList0;
                this.awz = pagedList1;
                this.awA = v;
                this.awB = pagedList2;
                this.awC = runnable0;
                super();
            }

            @Override
            public void run() {
                ItemCallback diffUtil$ItemCallback0 = AsyncPagedListDiffer.this.awn.mB();
                DiffResult diffUtil$DiffResult0 = PagedStorageDiffHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.awy.axG, this.awz.axG, diffUtil$ItemCallback0);
                AsyncPagedListDiffer.this.awo.execute(new Runnable(diffUtil$DiffResult0) {
                    final DiffResult awD;
                    final androidx.paging.AsyncPagedListDiffer.4 awE;

                    @Override
                    public void run() {
                    }
                });
            }
        }

    }

    public Object getItem(int v) {
    }

    public int getItemCount() {
        PagedList pagedList0 = this.awq;
        if(pagedList0 != null) {
            return pagedList0.size();
        }
        return this.awr == null ? 0 : this.awr.size();
    }

    public PagedList lx() {
    }

    class androidx.paging.AsyncPagedListDiffer.1 extends LoadStateManager {
        final AsyncPagedListDiffer awx;

        androidx.paging.AsyncPagedListDiffer.1(AsyncPagedListDiffer asyncPagedListDiffer0) {
        }

        @Override  // androidx.paging.PagedList$LoadStateManager
        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
        }
    }


    class androidx.paging.AsyncPagedListDiffer.2 implements LoadStateListener {
        final AsyncPagedListDiffer awx;

        androidx.paging.AsyncPagedListDiffer.2(AsyncPagedListDiffer asyncPagedListDiffer0) {
        }

        @Override  // androidx.paging.PagedList$LoadStateListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
        }
    }


    class androidx.paging.AsyncPagedListDiffer.3 extends Callback {
        final AsyncPagedListDiffer awx;

        androidx.paging.AsyncPagedListDiffer.3() {
            AsyncPagedListDiffer.this = asyncPagedListDiffer0;
        }

        @Override  // androidx.paging.PagedList$Callback
        public void Illllllllllllll(int v, int v1) {
        }

        @Override  // androidx.paging.PagedList$Callback
        public void Illlllllllllllll(int v, int v1) {
        }

        @Override  // androidx.paging.PagedList$Callback
        public void Illllllllllllllll(int v, int v1) {
        }
    }

}

