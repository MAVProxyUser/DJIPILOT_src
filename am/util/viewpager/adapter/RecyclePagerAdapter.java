package am.util.viewpager.adapter;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

public abstract class RecyclePagerAdapter extends PagerAdapter {
    public static abstract class PagerViewHolder {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final View itemView;
        int mPosition;

        public PagerViewHolder(View view0) {
        }
    }

    private SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public final PagerViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public abstract PagerViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup arg1, int arg2);

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerViewHolder recyclePagerAdapter$PagerViewHolder0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        Object object0;
        ArrayList arrayList0 = (ArrayList)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.get(0);
        if(arrayList0 != null && arrayList0.size() > 0) {
            object0 = (PagerViewHolder)arrayList0.remove(0);
            object0.mPosition = -1;
        }
        else {
            object0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, 0);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PagerViewHolder)object0), v);
        viewGroup0.addView(object0.itemView, 0);
        return object0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerViewHolder recyclePagerAdapter$PagerViewHolder0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerViewHolder arg1, int arg2);

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
    }

    public abstract int getItemCount();

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object0) {
        if(object0 != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.contains(((PagerViewHolder)object0)))) {
            int v = ((PagerViewHolder)object0).mPosition;
            return v < this.getItemCount() ? v : -2;
        }
        return -1;
    }

    public int getItemViewType(int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
    }

    public final void notifyItemChanged(int v) {
    }
}

