package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import java.util.List;

class ChildHelper {
    static class Bucket {
        static final int aAY;
        static final long aAZ;
        long aBa;
        Bucket aBb;

        void Wwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
            if(v >= 0x40) {
                this.mP();
                this.aBb.Wwwwwwwwwwwwwwwwwwwwww(v - 0x40, z);
                return;
            }
            boolean z1 = (this.aBa & 0x8000000000000000L) != 0L;
            long v1 = (1L << v) - 1L;
            this.aBa = (this.aBa & ~v1) << 1 | this.aBa & v1;
            if(z) {
                this.set(v);
            }
            else {
                this.clear(v);
            }
            if((z1) || this.aBb != null) {
                this.mP();
                this.aBb.Wwwwwwwwwwwwwwwwwwwwww(0, z1);
            }
        }

        boolean aP(int v) {
            if(v >= 0x40) {
                this.mP();
                return this.aBb.aP(v - 0x40);
            }
            boolean z = (this.aBa & 1L << v) != 0L;
            this.aBa &= ~(1L << v);
            long v1 = (1L << v) - 1L;
            this.aBa = Long.rotateRight(this.aBa & ~v1, 1) | this.aBa & v1;
            Bucket childHelper$Bucket0 = this.aBb;
            if(childHelper$Bucket0 != null) {
                if(childHelper$Bucket0.get(0)) {
                    this.set(0x3F);
                }
                this.aBb.aP(0);
            }
            return z;
        }

        int aQ(int v) {
        }

        void clear(int v) {
        }

        boolean get(int v) {
        }

        private void mP() {
        }

        void reset() {
        }

        void set(int v) {
        }

        @Override
        public String toString() {
        }
    }

    interface Callback {
        void Llllll(View arg1);

        void Lllllll(View arg1);

        void addView(View arg1, int arg2);

        void attachViewToParent(View arg1, int arg2, ViewGroup.LayoutParams arg3);

        void detachViewFromParent(int arg1);

        View getChildAt(int arg1);

        int getChildCount();

        ViewHolder getChildViewHolder(View arg1);

        int indexOfChild(View arg1);

        void removeAllViews();

        void removeViewAt(int arg1);
    }

    private static final boolean DEBUG;
    private static final String TAG;
    final Callback aAV;
    final Bucket aAW;
    final List aAX;

    ChildHelper(Callback childHelper$Callback0) {
    }

    boolean Llllllll(View view0) {
        int v = this.aAV.indexOfChild(view0);
        if(v == -1) {
            this.Llllllllllll(view0);
            return true;
        }
        if(this.aAW.get(v)) {
            this.aAW.aP(v);
            this.Llllllllllll(view0);
            this.aAV.removeViewAt(v);
            return true;
        }
        return false;
    }

    void Lllllllll(View view0) {
        int v = this.aAV.indexOfChild(view0);
        if(v >= 0) {
            if(this.aAW.get(v)) {
                this.aAW.clear(v);
                this.Llllllllllll(view0);
                return;
            }
            throw new RuntimeException("trying to unhide a view that was not hidden" + view0);
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view0);
    }

    void Llllllllll(View view0) {
    }

    boolean Lllllllllll(View view0) {
    }

    private boolean Llllllllllll(View view0) {
    }

    private void Ooo(View view0) {
    }

    void Wwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, boolean z) {
    }

    private int aM(int v) {
    }

    View aN(int v) {
        int v1 = this.aAX.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = (View)this.aAX.get(v2);
            ViewHolder recyclerView$ViewHolder0 = this.aAV.getChildViewHolder(view0);
            if(recyclerView$ViewHolder0.getLayoutPosition() == v && !recyclerView$ViewHolder0.isInvalid() && !recyclerView$ViewHolder0.isRemoved()) {
                return view0;
            }
        }
        return null;
    }

    View aO(int v) {
    }

    void detachViewFromParent(int v) {
    }

    View getChildAt(int v) {
    }

    int getChildCount() {
        return this.aAV.getChildCount() - this.aAX.size();
    }

    int indexOfChild(View view0) {
    }

    void mN() {
        this.aAW.reset();
        for(int v = this.aAX.size() - 1; v >= 0; --v) {
            View view0 = (View)this.aAX.get(v);
            this.aAV.Llllll(view0);
            this.aAX.remove(v);
        }
        this.aAV.removeAllViews();
    }

    int mO() {
    }

    void removeView(View view0) {
    }

    void removeViewAt(int v) {
        int v1 = this.aM(v);
        View view0 = this.aAV.getChildAt(v1);
        if(view0 == null) {
            return;
        }
        if(this.aAW.aP(v1)) {
            this.Llllllllllll(view0);
        }
        this.aAV.removeViewAt(v1);
    }

    @Override
    public String toString() {
    }
}

