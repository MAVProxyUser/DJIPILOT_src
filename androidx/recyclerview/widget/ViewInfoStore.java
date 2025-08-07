package androidx.recyclerview.widget;

import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.util.Pools.Pool;

class ViewInfoStore {
    static class InfoRecord {
        ItemHolderInfo aJA;
        static Pool aJB;
        static final int aJs;
        static final int aJt;
        static final int aJu;
        static final int aJv;
        static final int aJw;
        static final int aJx;
        static final int aJy;
        ItemHolderInfo aJz;
        int flags;

        static {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoRecord viewInfoStore$InfoRecord0) {
        }

        static InfoRecord pM() {
        }

        static void pN() {
        }
    }

    interface ProcessCallback {
        void Wwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);
    }

    private static final boolean DEBUG;
    final ArrayMap aJq;
    final LongSparseArray aJr;

    public void Kkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    void Kkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    void Kkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    void Kkkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        InfoRecord viewInfoStore$InfoRecord0 = (InfoRecord)this.aJq.get(recyclerView$ViewHolder0);
        if(viewInfoStore$InfoRecord0 == null) {
            viewInfoStore$InfoRecord0 = InfoRecord.pM();
            this.aJq.put(recyclerView$ViewHolder0, viewInfoStore$InfoRecord0);
        }
        viewInfoStore$InfoRecord0.flags |= 1;
    }

    boolean Kkkkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    ItemHolderInfo Kkkkkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    ItemHolderInfo Kkkkkkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    boolean Kkkkkkkkkkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    ViewHolder Wwww(long v) {
    }

    private ItemHolderInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {
        ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0;
        int v1 = this.aJq.indexOfKey(recyclerView$ViewHolder0);
        if(v1 < 0) {
            return null;
        }
        InfoRecord viewInfoStore$InfoRecord0 = (InfoRecord)this.aJq.valueAt(v1);
        if(viewInfoStore$InfoRecord0 != null && (viewInfoStore$InfoRecord0.flags & v) != 0) {
            viewInfoStore$InfoRecord0.flags &= ~v;
            if(v == 4) {
                recyclerView$ItemAnimator$ItemHolderInfo0 = viewInfoStore$InfoRecord0.aJz;
                goto label_11;
            }
            if(v == 8) {
                recyclerView$ItemAnimator$ItemHolderInfo0 = viewInfoStore$InfoRecord0.aJA;
            label_11:
                if((viewInfoStore$InfoRecord0.flags & 12) == 0) {
                    this.aJq.removeAt(v1);
                    InfoRecord.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewInfoStore$InfoRecord0);
                }
                return recyclerView$ItemAnimator$ItemHolderInfo0;
            }
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        return null;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ViewHolder recyclerView$ViewHolder0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessCallback viewInfoStore$ProcessCallback0) {
    }

    void clear() {
    }

    void onDetach() {
    }
}

