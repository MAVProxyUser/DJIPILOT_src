package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        @Override  // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        public int getSpanIndex(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        public int getSpanSize(int v) {
        }
    }

    public static class LayoutParams extends androidx.recyclerview.widget.RecyclerView.LayoutParams {
        public static final int aDm;
        int aDn;
        int aDo;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            super(viewGroup$LayoutParams0);
            this.aDn = -1;
            this.aDo = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams recyclerView$LayoutParams0) {
        }

        public int nq() {
        }

        public int nr() {
        }
    }

    public static abstract class SpanSizeLookup {
        private boolean mCacheSpanIndices;
        final SparseIntArray mSpanIndexCache;

        int findReferenceIndexFromCache(int v) {
        }

        int getCachedSpanIndex(int v, int v1) {
        }

        public int getSpanGroupIndex(int v, int v1) {
        }

        public int getSpanIndex(int v, int v1) {
        }

        public abstract int getSpanSize(int arg1);

        public void invalidateSpanIndexCache() {
        }

        public boolean isSpanIndexCacheEnabled() {
        }

        public void setSpanIndexCacheEnabled(boolean z) {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    public static final int aDd;
    boolean aDe;
    int aDf;
    int[] aDg;
    View[] aDh;
    final SparseIntArray aDi;
    final SparseIntArray aDj;
    SpanSizeLookup aDk;
    final Rect aDl;

    public GridLayoutManager(Context context0, int v) {
    }

    public GridLayoutManager(Context context0, int v, int v1, boolean z) {
    }

    public GridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    int O000(int v, int v1) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void O000(boolean z) {
        if(!z) {
            super.O000(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        this.aDk.invalidateSpanIndexCache();
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v) {
        if(!recyclerView$State0.oU()) {
            return this.aDk.getSpanSize(v);
        }
        int v1 = this.aDi.get(v, -1);
        if(v1 != -1) {
            return v1;
        }
        int v2 = recyclerView$Recycler0.bn(v);
        if(v2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + v);
            return 1;
        }
        return this.aDk.getSpanSize(v2);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0, int v) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, int v1, boolean z) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        if(this.mOrientation == 0) {
            return this.aDf;
        }
        return recyclerView$State0.getItemCount() >= 1 ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, recyclerView$State0.getItemCount() - 1) + 1 : 0;
    }

    // This method was un-flattened
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        int v16;
        int v15;
        int v14;
        View view6;
        int v13;
        View view5;
        int v5;
        int v4;
        int v3;
        Recycler recyclerView$Recycler1 = recyclerView$Recycler0;
        State recyclerView$State1 = recyclerView$State0;
        View view1 = this.findContainingItemView(view0);
        View view2 = null;
        if(view1 == null) {
            return null;
        }
        LayoutParams gridLayoutManager$LayoutParams0 = (LayoutParams)view1.getLayoutParams();
        int v1 = gridLayoutManager$LayoutParams0.aDn;
        int v2 = gridLayoutManager$LayoutParams0.aDn + gridLayoutManager$LayoutParams0.aDo;
        if(super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v, recyclerView$Recycler0, recyclerView$State0) == null) {
            return null;
        }
        if(this.bd(v) == 1 == this.aEN) {
            v4 = this.getChildCount();
            v3 = 0;
            v5 = 1;
        }
        else {
            v3 = this.getChildCount() - 1;
            v4 = -1;
            v5 = -1;
        }
        int v6 = this.mOrientation != 1 || !this.isLayoutRTL() ? 0 : 1;
        int v7 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler1, recyclerView$State1, v3);
        View view3 = null;
        int v8 = -1;
        int v9 = 0;
        int v10 = 0;
        int v11 = -1;
        while(v3 != v4) {
            int v12 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler1, recyclerView$State1, v3);
            View view4 = this.getChildAt(v3);
            if(view4 == view1) {
                break;
            }
            if((view4.hasFocusable()) && v12 != v7) {
                if(view2 != null) {
                    break;
                }
                view5 = view1;
                v13 = v8;
                view6 = view3;
                v14 = v4;
                v15 = v10;
                v16 = v11;
                goto label_93;
            }
            LayoutParams gridLayoutManager$LayoutParams1 = (LayoutParams)view4.getLayoutParams();
            int v17 = gridLayoutManager$LayoutParams1.aDn;
            view5 = view1;
            v14 = v4;
            int v18 = gridLayoutManager$LayoutParams1.aDn + gridLayoutManager$LayoutParams1.aDo;
            if((view4.hasFocusable()) && v17 == v1 && v18 == v2) {
                return view4;
            }
            if((!view4.hasFocusable() || view2 != null) && ((view4.hasFocusable()) || view3 != null)) {
                int v19 = Math.min(v18, v2) - Math.max(v17, v1);
                if(!view4.hasFocusable()) {
                    goto label_57;
                }
                if(v19 <= v9 && (v19 != v9 || v6 != (v17 <= v8 ? 0 : 1))) {
                    goto label_88;
                }
            }
            v13 = v8;
            view6 = view3;
            v15 = v10;
            v16 = v11;
            goto label_73;
        label_57:
            if(view2 != null) {
                goto label_88;
            }
            v13 = v8;
            view6 = view3;
            v15 = v10;
            if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view4, false, true)) {
                goto label_91;
            }
            if(v19 > v15) {
                v16 = v11;
            }
            else {
                int v20 = 1;
                if(v19 != v15) {
                    goto label_91;
                }
                v16 = v11;
                if(v17 <= v16) {
                    v20 = 0;
                }
                if(v6 != v20) {
                    goto label_93;
                }
            }
        label_73:
            if(view4.hasFocusable()) {
                view3 = view6;
                v9 = Math.min(v18, v2) - Math.max(v17, v1);
                v10 = v15;
                v11 = v16;
                v8 = gridLayoutManager$LayoutParams1.aDn;
                view2 = view4;
            }
            else {
                view3 = view4;
                v10 = Math.min(v18, v2) - Math.max(v17, v1);
                v11 = gridLayoutManager$LayoutParams1.aDn;
                v8 = v13;
                goto label_97;
            label_88:
                v13 = v8;
                view6 = view3;
                v15 = v10;
            label_91:
                v16 = v11;
            label_93:
                view3 = view6;
                v10 = v15;
                v11 = v16;
                v8 = v13;
            }
        label_97:
            v3 += v5;
            recyclerView$Recycler1 = recyclerView$Recycler0;
            recyclerView$State1 = recyclerView$State0;
            view1 = view5;
            v4 = v14;
        }
        return view2 == null ? view3 : view2;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, int v1, int v2) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpanSizeLookup gridLayoutManager$SpanSizeLookup0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0, int v) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, linearLayoutManager$AnchorInfo0, v);
        this.nn();
        if(recyclerView$State0.getItemCount() > 0 && !recyclerView$State0.oU()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, linearLayoutManager$AnchorInfo0, v);
        }
        this.no();
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, LayoutState linearLayoutManager$LayoutState0, LayoutChunkResult linearLayoutManager$LayoutChunkResult0) {
        int v27;
        int v26;
        int v24;
        int v23;
        int v22;
        int v21;
        int v18;
        int v17;
        int v = this.aEK.oh();
        int v1 = v == 0x40000000 ? 0 : 1;
        int v2 = this.getChildCount() <= 0 ? 0 : this.aDg[this.aDf];
        if(v1 != 0) {
            this.nn();
        }
        boolean z = linearLayoutManager$LayoutState0.aED == 1;
        int v3 = z ? this.aDf : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, linearLayoutManager$LayoutState0.aEC) + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, linearLayoutManager$LayoutState0.aEC);
        int v4 = 0;
        int v5 = 0;
        while(v5 < this.aDf && (linearLayoutManager$LayoutState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0)) && v3 > 0) {
            int v6 = linearLayoutManager$LayoutState0.aEC;
            int v7 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, v6);
            if(v7 <= this.aDf) {
                v3 -= v7;
                if(v3 < 0) {
                    break;
                }
                View view0 = linearLayoutManager$LayoutState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0);
                if(view0 == null) {
                    break;
                }
                v4 += v7;
                this.aDh[v5] = view0;
                ++v5;
                continue;
            }
            throw new IllegalArgumentException("Item at position " + v6 + " requires " + v7 + " spans but GridLayoutManager has only " + this.aDf + " spans.");
        }
        if(v5 == 0) {
            linearLayoutManager$LayoutChunkResult0.mFinished = true;
            return;
        }
        float f = 0.0f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, v5, v4, z);
        int v9 = 0;
        for(int v8 = 0; v8 < v5; ++v8) {
            View view1 = this.aDh[v8];
            if(linearLayoutManager$LayoutState0.aFf != null) {
                if(z) {
                    this.Uu(view1);
                }
                else {
                    this.Kkkkkkkkkkkkkkkkkkkkkkkk(view1, 0);
                }
            }
            else if(z) {
                this.addView(view1);
            }
            else {
                this.addView(view1, 0);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, this.aDl);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, v, false);
            int v10 = this.aEK.Uuuuu(view1);
            if(v10 > v9) {
                v9 = v10;
            }
            LayoutParams gridLayoutManager$LayoutParams0 = (LayoutParams)view1.getLayoutParams();
            float f1 = ((float)this.aEK.Uuuu(view1)) * 1.0f / ((float)gridLayoutManager$LayoutParams0.aDo);
            if((f1 > f)) {
                f = f1;
            }
        }
        if(v1 != 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, v2);
            v9 = 0;
            for(int v11 = 0; v11 < v5; ++v11) {
                View view2 = this.aDh[v11];
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view2, 0x40000000, true);
                int v12 = this.aEK.Uuuuu(view2);
                if(v12 > v9) {
                    v9 = v12;
                }
            }
        }
        for(int v13 = 0; v13 < v5; ++v13) {
            View view3 = this.aDh[v13];
            if(this.aEK.Uuuuu(view3) != v9) {
                LayoutParams gridLayoutManager$LayoutParams1 = (LayoutParams)view3.getLayoutParams();
                int v14 = gridLayoutManager$LayoutParams1.aDl.top + gridLayoutManager$LayoutParams1.aDl.bottom + gridLayoutManager$LayoutParams1.topMargin + gridLayoutManager$LayoutParams1.bottomMargin;
                int v15 = gridLayoutManager$LayoutParams1.aDl.left + gridLayoutManager$LayoutParams1.aDl.right + gridLayoutManager$LayoutParams1.leftMargin + gridLayoutManager$LayoutParams1.rightMargin;
                int v16 = this.O000(gridLayoutManager$LayoutParams1.aDn, gridLayoutManager$LayoutParams1.aDo);
                if(this.mOrientation == 1) {
                    v17 = GridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v16, 0x40000000, v15, gridLayoutManager$LayoutParams1.width, false);
                    v18 = View.MeasureSpec.makeMeasureSpec(v9 - v14, 0x40000000);
                }
                else {
                    int v19 = View.MeasureSpec.makeMeasureSpec(v9 - v15, 0x40000000);
                    v18 = GridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v16, 0x40000000, v14, gridLayoutManager$LayoutParams1.height, false);
                    v17 = v19;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view3, v17, v18, true);
            }
        }
        int v20 = 0;
        linearLayoutManager$LayoutChunkResult0.aEZ = v9;
        if(this.mOrientation == 1) {
            if(linearLayoutManager$LayoutState0.fa == -1) {
                v21 = linearLayoutManager$LayoutState0.wb;
                v22 = linearLayoutManager$LayoutState0.wb - v9;
            }
            else {
                v22 = linearLayoutManager$LayoutState0.wb;
                v21 = v9 + linearLayoutManager$LayoutState0.wb;
            }
            v23 = 0;
            v24 = 0;
        }
        else if(linearLayoutManager$LayoutState0.fa == -1) {
            v22 = 0;
            v21 = 0;
            v24 = linearLayoutManager$LayoutState0.wb;
            v23 = linearLayoutManager$LayoutState0.wb - v9;
        }
        else {
            v23 = linearLayoutManager$LayoutState0.wb;
            v24 = v9 + v23;
            v22 = 0;
            v21 = 0;
        }
        while(v20 < v5) {
            View view4 = this.aDh[v20];
            LayoutParams gridLayoutManager$LayoutParams2 = (LayoutParams)view4.getLayoutParams();
            if(this.mOrientation == 1) {
                if(this.isLayoutRTL()) {
                    int v25 = this.getPaddingLeft() + this.aDg[this.aDf - gridLayoutManager$LayoutParams2.aDn];
                    v26 = v25;
                    v27 = v25 - this.aEK.Uuuu(view4);
                    goto label_120;
                }
                v23 = this.getPaddingLeft() + this.aDg[gridLayoutManager$LayoutParams2.aDn];
                v24 = this.aEK.Uuuu(view4) + v23;
                goto label_118;
            }
            else {
                v22 = this.getPaddingTop() + this.aDg[gridLayoutManager$LayoutParams2.aDn];
                v21 = this.aEK.Uuuu(view4) + v22;
            label_118:
                v27 = v23;
                v26 = v24;
            }
        label_120:
            this.Wwwwwwwwwwwwwwwwwwwwwwww(view4, v27, v22, v26, v21);
            if((gridLayoutManager$LayoutParams2.oC()) || (gridLayoutManager$LayoutParams2.oD())) {
                linearLayoutManager$LayoutChunkResult0.aFa = true;
            }
            linearLayoutManager$LayoutChunkResult0.fG |= view4.hasFocusable();
            ++v20;
            v23 = v27;
            v22 = v22;
            v24 = v26;
            v21 = v21;
        }
        Arrays.fill(this.aDh, null);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, LayoutState linearLayoutManager$LayoutState0, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
        int v = this.aDf;
        for(int v1 = 0; v1 < this.aDf && (linearLayoutManager$LayoutState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0)) && v > 0; ++v1) {
            int v2 = linearLayoutManager$LayoutState0.aEC;
            recyclerView$LayoutManager$LayoutPrefetchRegistry0.O0000(v2, Math.max(0, linearLayoutManager$LayoutState0.mScrollingOffset));
            v -= this.aDk.getSpanSize(v2);
            linearLayoutManager$LayoutState0.aEC += linearLayoutManager$LayoutState0.aED;
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, int v2) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, Object object0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.recyclerview.widget.RecyclerView.LayoutParams recyclerView$LayoutParams0) {
    }

    private void aW(int v) {
    }

    public void aX(int v) {
    }

    public int getSpanCount() {
    }

    private void nj() {
    }

    private void nk() {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams nl() {
    }

    public SpanSizeLookup nm() {
    }

    private void nn() {
    }

    private void no() {
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean np() {
        return this.aET == null && !this.aDe;
    }
}

