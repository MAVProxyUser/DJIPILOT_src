package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

final class GapWorker implements Runnable {
    static class LayoutPrefetchRegistryImpl implements LayoutPrefetchRegistry {
        int aCW;
        int aCX;
        int[] aCY;
        int mCount;

        @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry
        public void O0000(int v, int v1) {
        }

        void O00000(int v, int v1) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, boolean z) {
            this.mCount = 0;
            int[] arr_v = this.aCY;
            if(arr_v != null) {
                Arrays.fill(arr_v, -1);
            }
            LayoutManager recyclerView$LayoutManager0 = recyclerView0.mLayout;
            if(recyclerView0.mAdapter != null && recyclerView$LayoutManager0 != null && (recyclerView$LayoutManager0.op())) {
                if(!z) {
                    if(!recyclerView0.hasPendingAdapterUpdates()) {
                        recyclerView$LayoutManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aCW, this.aCX, recyclerView0.mState, this);
                    }
                }
                else if(!recyclerView0.mAdapterHelper.mx()) {
                    recyclerView$LayoutManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView0.mAdapter.getItemCount(), this);
                }
                if(this.mCount > recyclerView$LayoutManager0.aGz) {
                    recyclerView$LayoutManager0.aGz = this.mCount;
                    recyclerView$LayoutManager0.aGA = z;
                    recyclerView0.mRecycler.oH();
                }
            }
        }

        boolean aV(int v) {
        }

        void ni() {
        }
    }

    static class Task {
        public boolean aCZ;
        public int aDa;
        public int aDb;
        public RecyclerView aDc;
        public int position;

        public void clear() {
        }
    }

    static final ThreadLocal aCQ;
    ArrayList aCR;
    long aCS;
    long aCT;
    private ArrayList aCU;
    static Comparator aCV;

    static {
    }

    void Wwwwwwwww(long v) {
    }

    private void Wwwwwwwwww(long v) {
        for(int v1 = 0; v1 < this.aCU.size(); ++v1) {
            Task gapWorker$Task0 = (Task)this.aCU.get(v1);
            if(gapWorker$Task0.aDc == null) {
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gapWorker$Task0, v);
            gapWorker$Task0.clear();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
    }

    private ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, long v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Task gapWorker$Task0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, long v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v) {
    }

    private void nh() {
    }

    @Override
    public void run() {
    }

    final class androidx.recyclerview.widget.GapWorker.1 implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Task gapWorker$Task0, Task gapWorker$Task1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Task)object0), ((Task)object1));
        }
    }

}

