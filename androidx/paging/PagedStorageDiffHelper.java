package androidx.paging;

import androidx.recyclerview.widget.DiffUtil.Callback;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import androidx.recyclerview.widget.ListUpdateCallback;

class PagedStorageDiffHelper {
    static class OffsettingListUpdateCallback implements ListUpdateCallback {
        private final ListUpdateCallback ayL;
        private final int wb;

        OffsettingListUpdateCallback(int v, ListUpdateCallback listUpdateCallback0) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void IIlllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Illlllllllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Illllllllllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiffResult diffUtil$DiffResult0, PagedStorage pagedStorage0, PagedStorage pagedStorage1, int v) {
        int v1 = pagedStorage0.mi();
        int v2 = v - v1;
        if(v2 >= 0 && v2 < pagedStorage0.size() - v1 - pagedStorage0.mj()) {
            for(int v3 = 0; v3 < 30; ++v3) {
                int v4 = v3 / 2 * (v3 % 2 == 1 ? -1 : 1) + v2;
                if(v4 >= 0 && v4 < pagedStorage0.me()) {
                    int v5 = diffUtil$DiffResult0.aR(v4);
                    if(v5 != -1) {
                        return v5 + pagedStorage1.mc();
                    }
                }
            }
        }
        return Math.max(0, Math.min(v, pagedStorage1.size() - 1));
    }

    static DiffResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedStorage pagedStorage0, PagedStorage pagedStorage1, ItemCallback diffUtil$ItemCallback0) {

        final class androidx.paging.PagedStorageDiffHelper.1 extends Callback {
            final PagedStorage ayF;
            final int ayG;
            final PagedStorage ayH;
            final ItemCallback ayI;
            final int ayJ;
            final int ayK;

            androidx.paging.PagedStorageDiffHelper.1(PagedStorage pagedStorage0, int v, PagedStorage pagedStorage1, ItemCallback diffUtil$ItemCallback0, int v1, int v2) {
                this.ayF = pagedStorage0;
                this.ayG = v;
                this.ayH = pagedStorage1;
                this.ayI = diffUtil$ItemCallback0;
                this.ayJ = v1;
                this.ayK = v2;
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public boolean Il(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public boolean Ill(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public Object Illl(int v, int v1) {
                return this.ayF.get(v + this.ayG) == null || this.ayH.get(v1 + this.ayH.mc()) == null ? null : null;
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public int mm() {
            }

            @Override  // androidx.recyclerview.widget.DiffUtil$Callback
            public int mn() {
                return this.ayK;
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListUpdateCallback listUpdateCallback0, PagedStorage pagedStorage0, PagedStorage pagedStorage1, DiffResult diffUtil$DiffResult0) {
    }
}

