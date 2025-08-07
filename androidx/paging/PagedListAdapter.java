package androidx.paging;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public abstract class PagedListAdapter extends Adapter {
    private final LoadStateListener awu;
    final AsyncPagedListDiffer ayu;
    private final PagedListListener ayv;

    protected PagedListAdapter(AsyncDifferConfig asyncDifferConfig0) {
        this.ayv = new PagedListListener() {
            final PagedListAdapter ayw;

            @Override  // androidx.paging.AsyncPagedListDiffer$PagedListListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, PagedList pagedList1) {
            }
        };
        this.awu = new LoadStateListener() {
            final PagedListAdapter ayw;

            @Override  // androidx.paging.PagedList$LoadStateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
            }
        };
        this.ayu = new AsyncPagedListDiffer(new AdapterListUpdateCallback(this), asyncDifferConfig0);
        this.ayu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ayv);
        this.ayu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.awu);
    }

    protected PagedListAdapter(ItemCallback diffUtil$ItemCallback0) {
        this.ayv = new PagedListListener() {
            final PagedListAdapter ayw;

            @Override  // androidx.paging.AsyncPagedListDiffer$PagedListListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, PagedList pagedList1) {
            }
        };
        this.awu = new LoadStateListener() {
            final PagedListAdapter ayw;

            @Override  // androidx.paging.PagedList$LoadStateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
            }
        };
        this.ayu = new AsyncPagedListDiffer(this, diffUtil$ItemCallback0);
        this.ayu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ayv);
        this.ayu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.awu);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
        this.ayu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pagedList$LoadStateListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, PagedList pagedList1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0, Runnable runnable0) {
    }

    protected Object getItem(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    public PagedList lx() {
    }
}

