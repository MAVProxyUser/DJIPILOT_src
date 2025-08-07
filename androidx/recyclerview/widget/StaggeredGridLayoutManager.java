package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public class StaggeredGridLayoutManager extends LayoutManager implements ScrollVectorProvider {
    class AnchorInfo {
        boolean aEY;
        final StaggeredGridLayoutManager aIr;
        boolean aIs;
        int[] aIt;
        int mPosition;
        boolean mValid;
        int wb;

        AnchorInfo(StaggeredGridLayoutManager staggeredGridLayoutManager0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Span[] arr_staggeredGridLayoutManager$Span) {
            if(this.aIt == null || this.aIt.length < arr_staggeredGridLayoutManager$Span.length) {
                this.aIt = new int[this.aIr.aIa.length];
            }
            for(int v = 0; v < arr_staggeredGridLayoutManager$Span.length; ++v) {
                int[] arr_v = this.aIt;
                arr_v[v] = arr_staggeredGridLayoutManager$Span[v].bX(0x80000000);
            }
        }

        void bN(int v) {
        }

        void nU() {
        }

        void reset() {
        }
    }

    public static class LayoutParams extends androidx.recyclerview.widget.RecyclerView.LayoutParams {
        public static final int aDm;
        Span aIu;
        boolean aIv;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams recyclerView$LayoutParams0) {
        }

        public void OO000(boolean z) {
        }

        public final int nq() {
        }

        public boolean py() {
            return this.aIv;
        }
    }

    static class LazySpanLookup {
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator CREATOR;
            boolean aIA;
            int aIy;
            int[] aIz;
            int mPosition;

            static {
            }

            FullSpanItem() {
            }

            FullSpanItem(Parcel parcel0) {
            }

            int bU(int v) {
            }

            @Override  // android.os.Parcelable
            public int describeContents() {
            }

            @Override
            public String toString() {
            }

            @Override  // android.os.Parcelable
            public void writeToParcel(Parcel parcel0, int v) {
            }

            final class androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1 implements Parcelable.Creator {
                public FullSpanItem Wwwwwwwwwwwwwww(Parcel parcel0) {
                }

                public FullSpanItem[] bV(int v) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            }

        }

        private static final int aIw;
        List aIx;
        int[] mData;

        void QQO(int v, int v1) {
        }

        private void Sssssssss(int v, int v1) {
        }

        void Ssssssssss(int v, int v1) {
        }

        private void Sssssssssss(int v, int v1) {
        }

        public FullSpanItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Span staggeredGridLayoutManager$Span0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0) {
        }

        int bO(int v) {
        }

        int bP(int v) {
        }

        int bQ(int v) {
            int v1;
            for(v1 = this.mData.length; v1 <= v; v1 *= 2) {
            }
            return v1;
        }

        void bR(int v) {
            int[] arr_v = this.mData;
            if(arr_v == null) {
                this.mData = new int[Math.max(v, 10) + 1];
                Arrays.fill(this.mData, -1);
                return;
            }
            if(v >= arr_v.length) {
                this.mData = new int[this.bQ(v)];
                System.arraycopy(arr_v, 0, this.mData, 0, arr_v.length);
                Arrays.fill(this.mData, arr_v.length, this.mData.length, -1);
            }
        }

        private int bS(int v) {
            if(this.aIx == null) {
                return -1;
            }
            FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0 = this.bT(v);
            if(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0 != null) {
                this.aIx.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0);
            }
            int v1 = this.aIx.size();
            int v2 = 0;
            while(v2 < v1) {
                if(((FullSpanItem)this.aIx.get(v2)).mPosition >= v) {
                    goto label_12;
                }
                ++v2;
            }
            v2 = -1;
        label_12:
            if(v2 != -1) {
                FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1 = (FullSpanItem)this.aIx.get(v2);
                this.aIx.remove(v2);
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.mPosition;
            }
            return -1;
        }

        public FullSpanItem bT(int v) {
        }

        void clear() {
            int[] arr_v = this.mData;
            if(arr_v != null) {
                Arrays.fill(arr_v, -1);
            }
            this.aIx = null;
        }

        int getSpan(int v) {
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        boolean aEM;
        int aFg;
        boolean aFi;
        int aIB;
        int aIC;
        int[] aID;
        int aIE;
        int[] aIF;
        boolean aIj;
        List aIx;

        static {
        }

        public SavedState() {
        }

        SavedState(Parcel parcel0) {
        }

        public SavedState(SavedState staggeredGridLayoutManager$SavedState0) {
            this.aIC = staggeredGridLayoutManager$SavedState0.aIC;
            this.aFg = staggeredGridLayoutManager$SavedState0.aFg;
            this.aIB = staggeredGridLayoutManager$SavedState0.aIB;
            this.aID = staggeredGridLayoutManager$SavedState0.aID;
            this.aIE = staggeredGridLayoutManager$SavedState0.aIE;
            this.aIF = staggeredGridLayoutManager$SavedState0.aIF;
            this.aEM = staggeredGridLayoutManager$SavedState0.aEM;
            this.aFi = staggeredGridLayoutManager$SavedState0.aFi;
            this.aIj = staggeredGridLayoutManager$SavedState0.aIj;
            this.aIx = staggeredGridLayoutManager$SavedState0.aIx;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        void pA() {
        }

        void pz() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeInt(this.aFg);
            parcel0.writeInt(this.aIB);
            parcel0.writeInt(this.aIC);
            if(this.aIC > 0) {
                parcel0.writeIntArray(this.aID);
            }
            parcel0.writeInt(this.aIE);
            if(this.aIE > 0) {
                parcel0.writeIntArray(this.aIF);
            }
            parcel0.writeInt(((int)this.aEM));
            parcel0.writeInt(((int)this.aFi));
            parcel0.writeInt(((int)this.aIj));
            parcel0.writeList(this.aIx);
        }

        final class androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState[] bW(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    class Span {
        static final int aIG;
        ArrayList aIH;
        int aII;
        int aIJ;
        int aIK;
        final StaggeredGridLayoutManager aIr;
        final int mIndex;

        Span(int v) {
            this.aIH = new ArrayList();
            this.aII = 0x80000000;
            this.aIJ = 0x80000000;
            this.aIK = 0;
            this.mIndex = v;
        }

        LayoutParams Cccc(View view0) {
            return (LayoutParams)view0.getLayoutParams();
        }

        void Ccccc(View view0) {
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = this.Cccc(view0);
            staggeredGridLayoutManager$LayoutParams0.aIu = this;
            this.aIH.add(view0);
            this.aIJ = 0x80000000;
            if(this.aIH.size() == 1) {
                this.aII = 0x80000000;
            }
            if((staggeredGridLayoutManager$LayoutParams0.oC()) || (staggeredGridLayoutManager$LayoutParams0.oD())) {
                this.aIK += StaggeredGridLayoutManager.this.aIb.Uuuuu(view0);
            }
        }

        void Cccccc(View view0) {
        }

        void IIlllll() {
        }

        public View Ssssssss(int v, int v1) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, false, false, z);
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, z, true, false);
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, boolean z1, boolean z2) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
        }

        int bX(int v) {
        }

        int bY(int v) {
        }

        void bZ(int v) {
            this.aII = v;
            this.aIJ = v;
        }

        void ca(int v) {
        }

        void clear() {
        }

        public int nO() {
        }

        public int nP() {
        }

        public int nQ() {
        }

        public int nR() {
        }

        void pB() {
        }

        int pC() {
        }

        void pD() {
        }

        int pE() {
        }

        void pF() {
            int v = this.aIH.size();
            View view0 = (View)this.aIH.remove(v - 1);
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = this.Cccc(view0);
            staggeredGridLayoutManager$LayoutParams0.aIu = null;
            if((staggeredGridLayoutManager$LayoutParams0.oC()) || (staggeredGridLayoutManager$LayoutParams0.oD())) {
                this.aIK -= StaggeredGridLayoutManager.this.aIb.Uuuuu(view0);
            }
            if(v == 1) {
                this.aII = 0x80000000;
            }
            this.aIJ = 0x80000000;
        }

        void pG() {
            View view0 = (View)this.aIH.remove(0);
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = this.Cccc(view0);
            staggeredGridLayoutManager$LayoutParams0.aIu = null;
            if(this.aIH.size() == 0) {
                this.aIJ = 0x80000000;
            }
            if((staggeredGridLayoutManager$LayoutParams0.oC()) || (staggeredGridLayoutManager$LayoutParams0.oD())) {
                this.aIK -= StaggeredGridLayoutManager.this.aIb.Uuuuu(view0);
            }
            this.aII = 0x80000000;
        }

        public int pH() {
        }

        public int pI() {
        }

        public int pJ() {
            return StaggeredGridLayoutManager.this.aEM ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, this.aIH.size(), true) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aIH.size() - 1, -1, true);
        }
    }

    static final boolean DEBUG;
    public static final int HORIZONTAL;
    private static final String TAG;
    public static final int VERTICAL;
    private int aDf;
    static final int aEI;
    boolean aEM;
    boolean aEN;
    private boolean aEP;
    int aEQ;
    int aER;
    public static final int aHX;
    public static final int aHY;
    public static final int aHZ;
    Span[] aIa;
    OrientationHelper aIb;
    OrientationHelper aIc;
    private int aId;
    private final LayoutState aIe;
    private BitSet aIf;
    LazySpanLookup aIg;
    private int aIh;
    private boolean aIi;
    private boolean aIj;
    private SavedState aIk;
    private int aIl;
    private final AnchorInfo aIm;
    private boolean aIo;
    private int[] aIp;
    private final Runnable aIq;
    private static final float acd;
    private final Rect aeW;
    private int mOrientation;

    public StaggeredGridLayoutManager(int v, int v1) {
    }

    public StaggeredGridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Ccccccc(View view0) {
    }

    private void Cccccccc(View view0) {
    }

    public void O0(boolean z) {
        this.assertNotInLayoutOrScroll(null);
        if(this.aIk != null && this.aIk.aEM != z) {
            this.aIk.aEM = z;
        }
        this.aEM = z;
        this.requestLayout();
    }

    View OO0000(boolean z) {
    }

    View OO00000(boolean z) {
    }

    public void OO00000000(int v, int v1) {
    }

    private void QQOO(int v, int v1) {
    }

    private void Wwwwww(int v, int v1, int v2) {
        int v6;
        int v5;
        int v4;
        int v3 = this.aEN ? this.pw() : this.px();
        if(v2 == 8) {
            if(v < v1) {
                v4 = v1 + 1;
                goto label_9;
            }
            v5 = v + 1;
            v6 = v1;
        }
        else {
            v4 = v + v1;
        label_9:
            v5 = v4;
            v6 = v;
        }
        this.aIg.bP(v6);
        if(v2 == 1) {
            this.aIg.Ssssssssss(v, v1);
        }
        else {
            switch(v2) {
                case 2: {
                    this.aIg.QQO(v, v1);
                    break;
                }
                case 8: {
                    this.aIg.QQO(v, 1);
                    this.aIg.Ssssssssss(v1, 1);
                }
            }
        }
        if(v5 <= v3) {
            return;
        }
        if(v6 <= (this.aEN ? this.px() : this.pw())) {
            this.requestLayout();
        }
    }

    private int Wwwwwww(int v, int v1, int v2) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        if(arr_v == null) {
            arr_v = new int[this.aDf];
            goto label_4;
        }
        if(arr_v.length >= this.aDf) {
        label_4:
            for(int v = 0; v < this.aDf; ++v) {
                arr_v[v] = this.aIa[v].nQ();
            }
            return arr_v;
        }
        throw new IllegalArgumentException("Provided int[]\'s size must be more than or equal to span count. Expected:" + this.aDf + ", array size:" + arr_v.length);
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v) {
        for(int v1 = this.getChildCount() - 1; v1 >= 0; --v1) {
            View view0 = this.getChildAt(v1);
            if(this.aIb.Uuuuuuuuu(view0) < v || this.aIb.Uuuuuu(view0) < v) {
                return;
            }
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
            if(staggeredGridLayoutManager$LayoutParams0.aIv) {
                for(int v3 = 0; v3 < this.aDf; ++v3) {
                    if(this.aIa[v3].aIH.size() == 1) {
                        return;
                    }
                }
                for(int v2 = 0; v2 < this.aDf; ++v2) {
                    this.aIa[v2].pF();
                }
            }
            else {
                if(staggeredGridLayoutManager$LayoutParams0.aIu.aIH.size() == 1) {
                    return;
                }
                staggeredGridLayoutManager$LayoutParams0.aIu.pF();
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, recyclerView$Recycler0);
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v) {
        while(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            if(this.aIb.Uuuuuuuu(view0) > v || this.aIb.Uuuuuuu(view0) > v) {
                return;
            }
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
            if(staggeredGridLayoutManager$LayoutParams0.aIv) {
                for(int v2 = 0; v2 < this.aDf; ++v2) {
                    if(this.aIa[v2].aIH.size() == 1) {
                        return;
                    }
                }
                for(int v1 = 0; v1 < this.aDf; ++v1) {
                    this.aIa[v1].pG();
                }
            }
            else {
                if(staggeredGridLayoutManager$LayoutParams0.aIu.aIH.size() == 1) {
                    return;
                }
                staggeredGridLayoutManager$LayoutParams0.aIu.pG();
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, recyclerView$Recycler0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, boolean z) {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        if(this.getChildCount() != 0 && v != 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView$State0);
            int v1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aIe, recyclerView$State0);
            if(this.aIe.aEB >= v1) {
                v = v >= 0 ? v1 : -v1;
            }
            this.aIb.bh(-v);
            this.aIi = this.aEN;
            this.aIe.aEB = 0;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aIe);
            return v;
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, AnchorInfo staggeredGridLayoutManager$AnchorInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, AnchorInfo staggeredGridLayoutManager$AnchorInfo0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return (viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) ? new LayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new LayoutParams(viewGroup$LayoutParams0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, State recyclerView$State0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, LayoutState layoutState0, State recyclerView$State0) {
    }

    private Span Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutState layoutState0) {
        int v2;
        int v1;
        int v = -1;
        if(this.bJ(layoutState0.fa)) {
            v1 = this.aDf - 1;
            v2 = -1;
        }
        else {
            v1 = 0;
            v = this.aDf;
            v2 = 1;
        }
        Span staggeredGridLayoutManager$Span0 = null;
        if(layoutState0.fa == 1) {
            int v3 = 0x7FFFFFFF;
            int v4 = this.aIb.oe();
            while(v1 != v) {
                Span staggeredGridLayoutManager$Span1 = this.aIa[v1];
                int v5 = staggeredGridLayoutManager$Span1.bY(v4);
                if(v5 < v3) {
                    staggeredGridLayoutManager$Span0 = staggeredGridLayoutManager$Span1;
                    v3 = v5;
                }
                v1 += v2;
            }
            return staggeredGridLayoutManager$Span0;
        }
        int v6 = 0x80000000;
        int v7 = this.aIb.og();
        while(v1 != v) {
            Span staggeredGridLayoutManager$Span2 = this.aIa[v1];
            int v8 = staggeredGridLayoutManager$Span2.bX(v7);
            if(v8 > v6) {
                staggeredGridLayoutManager$Span0 = staggeredGridLayoutManager$Span2;
                v6 = v8;
            }
            v1 += v2;
        }
        return staggeredGridLayoutManager$Span0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, State recyclerView$State0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams staggeredGridLayoutManager$LayoutParams0, LayoutState layoutState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams staggeredGridLayoutManager$LayoutParams0, boolean z) {
        if(staggeredGridLayoutManager$LayoutParams0.aIv) {
            if(this.mOrientation == 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, this.aIl, StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getHeight(), this.os(), this.getPaddingTop() + this.getPaddingBottom(), staggeredGridLayoutManager$LayoutParams0.height, true), z);
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getWidth(), this.or(), this.getPaddingLeft() + this.getPaddingRight(), staggeredGridLayoutManager$LayoutParams0.width, true), this.aIl, z);
            return;
        }
        if(this.mOrientation == 1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aId, this.or(), 0, staggeredGridLayoutManager$LayoutParams0.width, false), StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getHeight(), this.os(), this.getPaddingTop() + this.getPaddingBottom(), staggeredGridLayoutManager$LayoutParams0.height, true), z);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getWidth(), this.or(), this.getPaddingLeft() + this.getPaddingRight(), staggeredGridLayoutManager$LayoutParams0.width, true), StaggeredGridLayoutManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aId, this.os(), 0, staggeredGridLayoutManager$LayoutParams0.height, false), z);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, LayoutState layoutState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, boolean z) {
        AnchorInfo staggeredGridLayoutManager$AnchorInfo0 = this.aIm;
        if((this.aIk != null || this.aEQ != -1) && recyclerView$State0.getItemCount() == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0);
            staggeredGridLayoutManager$AnchorInfo0.reset();
            return;
        }
        int v = 1;
        int v1 = !staggeredGridLayoutManager$AnchorInfo0.mValid || this.aEQ != -1 || this.aIk != null ? 1 : 0;
        if(v1 != 0) {
            staggeredGridLayoutManager$AnchorInfo0.reset();
            if(this.aIk == null) {
                this.nF();
                staggeredGridLayoutManager$AnchorInfo0.aEY = this.aEN;
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(staggeredGridLayoutManager$AnchorInfo0);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0, staggeredGridLayoutManager$AnchorInfo0);
            staggeredGridLayoutManager$AnchorInfo0.mValid = true;
        }
        if(this.aIk == null && this.aEQ == -1 && (staggeredGridLayoutManager$AnchorInfo0.aEY != this.aIi || this.isLayoutRTL() != this.aIj)) {
            this.aIg.clear();
            staggeredGridLayoutManager$AnchorInfo0.aIs = true;
        }
        if(this.getChildCount() > 0 && (this.aIk == null || this.aIk.aIC < 1)) {
            if(staggeredGridLayoutManager$AnchorInfo0.aIs) {
                for(int v2 = 0; v2 < this.aDf; ++v2) {
                    this.aIa[v2].clear();
                    if(staggeredGridLayoutManager$AnchorInfo0.wb != 0x80000000) {
                        this.aIa[v2].bZ(staggeredGridLayoutManager$AnchorInfo0.wb);
                    }
                }
            }
            else if(v1 == 0 && this.aIm.aIt != null) {
                for(int v3 = 0; v3 < this.aDf; ++v3) {
                    Span staggeredGridLayoutManager$Span0 = this.aIa[v3];
                    staggeredGridLayoutManager$Span0.clear();
                    staggeredGridLayoutManager$Span0.bZ(this.aIm.aIt[v3]);
                }
            }
            else {
                for(int v4 = 0; v4 < this.aDf; ++v4) {
                    this.aIa[v4].Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aEN, staggeredGridLayoutManager$AnchorInfo0.wb);
                }
                this.aIm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aIa);
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0);
        this.aIe.aEA = false;
        this.aIo = false;
        this.bB(this.aIc.getTotalSpace());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(staggeredGridLayoutManager$AnchorInfo0.mPosition, recyclerView$State0);
        if(staggeredGridLayoutManager$AnchorInfo0.aEY) {
            this.bC(-1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aIe, recyclerView$State0);
            this.bC(1);
        }
        else {
            this.bC(1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aIe, recyclerView$State0);
            this.bC(-1);
        }
        this.aIe.aEC = staggeredGridLayoutManager$AnchorInfo0.mPosition + this.aIe.aED;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aIe, recyclerView$State0);
        this.ps();
        if(this.getChildCount() > 0) {
            if(this.aEN) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, true);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, false);
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, true);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, false);
            }
        }
        if((z) && !recyclerView$State0.oU() && (this.aIh != 0 && this.getChildCount() > 0 && ((this.aIo) || this.pp() != null))) {
            this.removeCallbacks(this.aIq);
            if(!this.po()) {
                v = 0;
            }
        }
        else {
            v = 0;
        }
        if(recyclerView$State0.oU()) {
            this.aIm.reset();
        }
        this.aIi = staggeredGridLayoutManager$AnchorInfo0.aEY;
        this.aIj = this.isLayoutRTL();
        if(v != 0) {
            this.aIm.reset();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, false);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnchorInfo staggeredGridLayoutManager$AnchorInfo0) {
        if(this.aIk.aIC > 0) {
            if(this.aIk.aIC == this.aDf) {
                for(int v = 0; v < this.aDf; ++v) {
                    this.aIa[v].clear();
                    int v1 = this.aIk.aID[v];
                    if(v1 != 0x80000000) {
                        v1 += (this.aIk.aFi ? this.aIb.og() : this.aIb.oe());
                    }
                    this.aIa[v].bZ(v1);
                }
            }
            else {
                this.aIk.pz();
                this.aIk.aFg = this.aIk.aIB;
            }
        }
        this.aIj = this.aIk.aIj;
        this.O0(this.aIk.aEM);
        this.nF();
        if(this.aIk.aFg == -1) {
            staggeredGridLayoutManager$AnchorInfo0.aEY = this.aEN;
        }
        else {
            this.aEQ = this.aIk.aFg;
            staggeredGridLayoutManager$AnchorInfo0.aEY = this.aIk.aFi;
        }
        if(this.aIk.aIE > 1) {
            this.aIg.mData = this.aIk.aIF;
            this.aIg.aIx = this.aIk.aIx;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Span staggeredGridLayoutManager$Span0, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Span staggeredGridLayoutManager$Span0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView$Recycler0, recyclerView$State0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, State recyclerView$State0, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v, int v1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, AnchorInfo staggeredGridLayoutManager$AnchorInfo0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, int v2) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, Object object0) {
        this.Wwwwww(v, v1, 4);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, Recycler recyclerView$Recycler0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, State recyclerView$State0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.recyclerview.widget.RecyclerView.LayoutParams recyclerView$LayoutParams0) {
    }

    public void aX(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void assertNotInLayoutOrScroll(String s) {
    }

    public void bA(int v) {
    }

    void bB(int v) {
    }

    private void bC(int v) {
        this.aIe.fa = v;
        this.aIe.aED = this.aEN == (v == -1) ? 1 : -1;
    }

    private FullSpanItem bD(int v) {
    }

    private FullSpanItem bE(int v) {
    }

    private int bF(int v) {
        int v1 = this.aIa[0].bX(v);
        for(int v2 = 1; v2 < this.aDf; ++v2) {
            int v3 = this.aIa[v2].bX(v);
            if(v3 > v1) {
                v1 = v3;
            }
        }
        return v1;
    }

    private int bG(int v) {
    }

    private int bH(int v) {
        int v1 = this.aIa[0].bY(v);
        for(int v2 = 1; v2 < this.aDf; ++v2) {
            int v3 = this.aIa[v2].bY(v);
            if(v3 > v1) {
                v1 = v3;
            }
        }
        return v1;
    }

    private int bI(int v) {
    }

    private boolean bJ(int v) {
    }

    private int bK(int v) {
    }

    private int bL(int v) {
    }

    private int bM(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider
    public PointF bb(int v) {
    }

    private int bd(int v) {
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getSpanCount() {
    }

    boolean isLayoutRTL() {
        return this.getLayoutDirection() == 1;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nA() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nC() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nD() {
    }

    private void nF() {
    }

    public boolean nG() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams nl() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean np() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void offsetChildrenHorizontal(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void offsetChildrenVertical(int v) {
        super.offsetChildrenVertical(v);
        for(int v1 = 0; v1 < this.aDf; ++v1) {
            this.aIa[v1].ca(v);
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if((parcelable0 instanceof SavedState)) {
            this.aIk = (SavedState)parcelable0;
            this.requestLayout();
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public Parcelable onSaveInstanceState() {
        int v1;
        SavedState staggeredGridLayoutManager$SavedState0 = this.aIk;
        if(staggeredGridLayoutManager$SavedState0 != null) {
            return new SavedState(staggeredGridLayoutManager$SavedState0);
        }
        Parcelable parcelable0 = new SavedState();
        parcelable0.aEM = this.aEM;
        parcelable0.aFi = this.aIi;
        parcelable0.aIj = this.aIj;
        if(this.aIg != null && this.aIg.mData != null) {
            parcelable0.aIF = this.aIg.mData;
            parcelable0.aIE = parcelable0.aIF.length;
            parcelable0.aIx = this.aIg.aIx;
        }
        else {
            parcelable0.aIE = 0;
        }
        if(this.getChildCount() > 0) {
            parcelable0.aFg = this.aIi ? this.pw() : this.px();
            parcelable0.aIB = this.pt();
            parcelable0.aIC = this.aDf;
            parcelable0.aID = new int[this.aDf];
            for(int v = 0; v < this.aDf; ++v) {
                if(this.aIi) {
                    v1 = this.aIa[v].bY(0x80000000);
                    if(v1 != 0x80000000) {
                        v1 -= this.aIb.og();
                    }
                }
                else {
                    v1 = this.aIa[v].bX(0x80000000);
                    if(v1 != 0x80000000) {
                        v1 -= this.aIb.oe();
                    }
                }
                parcelable0.aID[v] = v1;
            }
        }
        else {
            parcelable0.aFg = -1;
            parcelable0.aIB = -1;
            parcelable0.aIC = 0;
        }
        return parcelable0;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void onScrollStateChanged(int v) {
    }

    private void pm() {
    }

    boolean po() {
    }

    View pp() {
    }

    public int pq() {
    }

    public void pr() {
        this.aIg.clear();
        this.requestLayout();
    }

    private void ps() {
        if(this.aIc.getMode() == 0x40000000) {
            return;
        }
        int v = this.getChildCount();
        float f = 0.0f;
        for(int v2 = 0; v2 < v; ++v2) {
            View view0 = this.getChildAt(v2);
            float f1 = (float)this.aIc.Uuuuu(view0);
            if(f1 >= f) {
                if(((LayoutParams)view0.getLayoutParams()).py()) {
                    f1 = f1 * 1.0f / ((float)this.aDf);
                }
                f = Math.max(f, f1);
            }
        }
        int v3 = this.aId;
        int v4 = Math.round(f * ((float)this.aDf));
        this.bB((this.aIc.getMode() == 0x80000000 ? Math.min(v4, this.aIc.getTotalSpace()) : Math.round(f * ((float)this.aDf))));
        if(this.aId == v3) {
            return;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            View view1 = this.getChildAt(v1);
            LayoutParams staggeredGridLayoutManager$LayoutParams0 = (LayoutParams)view1.getLayoutParams();
            if(!staggeredGridLayoutManager$LayoutParams0.aIv) {
                if((this.isLayoutRTL()) && this.mOrientation == 1) {
                    view1.offsetLeftAndRight(-(this.aDf - 1 - staggeredGridLayoutManager$LayoutParams0.aIu.mIndex) * this.aId - -(this.aDf - 1 - staggeredGridLayoutManager$LayoutParams0.aIu.mIndex) * v3);
                }
                else {
                    int v5 = staggeredGridLayoutManager$LayoutParams0.aIu.mIndex * this.aId;
                    int v6 = staggeredGridLayoutManager$LayoutParams0.aIu.mIndex * v3;
                    if(this.mOrientation == 1) {
                        view1.offsetLeftAndRight(v5 - v6);
                    }
                    else {
                        view1.offsetTopAndBottom(v5 - v6);
                    }
                }
            }
        }
    }

    int pt() {
    }

    boolean pu() {
        int v = this.aIa[0].bY(0x80000000);
        for(int v1 = 1; v1 < this.aDf; ++v1) {
            if(this.aIa[v1].bY(0x80000000) != v) {
                return false;
            }
        }
        return true;
    }

    boolean pv() {
    }

    int pw() {
    }

    int px() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void scrollToPosition(int v) {
    }

    public void setOrientation(int v) {
    }

    class androidx.recyclerview.widget.StaggeredGridLayoutManager.1 implements Runnable {
        final StaggeredGridLayoutManager aIr;

        androidx.recyclerview.widget.StaggeredGridLayoutManager.1() {
            StaggeredGridLayoutManager.this = staggeredGridLayoutManager0;
            super();
        }

        @Override
        public void run() {
        }
    }

}

