package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

public class LinearLayoutManager extends LayoutManager implements ViewDropHandler, ScrollVectorProvider {
    static class AnchorInfo {
        OrientationHelper aEK;
        int aEX;
        boolean aEY;
        int mPosition;
        boolean mValid;

        public void Wwww(View view0, int v) {
            this.aEX = this.aEY ? this.aEK.Uuuuuuuu(view0) + this.aEK.od() : this.aEK.Uuuuuuuuu(view0);
            this.mPosition = v;
        }

        public void Wwwww(View view0, int v) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, State recyclerView$State0) {
        }

        void nU() {
        }

        void reset() {
            this.mPosition = -1;
            this.aEX = 0x80000000;
            this.aEY = false;
            this.mValid = false;
        }

        @Override
        public String toString() {
        }
    }

    public static class LayoutChunkResult {
        public int aEZ;
        public boolean aFa;
        public boolean fG;
        public boolean mFinished;

        void resetInternal() {
        }
    }

    static class LayoutState {
        static final String TAG;
        boolean aEA;
        int aEB;
        int aEC;
        int aED;
        boolean aEH;
        static final int aEv;
        static final int aEw;
        static final int aEx;
        static final int aEy;
        static final int aEz;
        static final int aFb;
        int aFc;
        boolean aFd;
        int aFe;
        List aFf;
        int fa;
        int mScrollingOffset;
        int wb;

        public View Uuuuuuuuuu(View view0) {
        }

        public void Uuuuuuuuuuu(View view0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0) {
        }

        void log() {
        }

        private View nV() {
        }

        public void nW() {
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        int aFg;
        int aFh;
        boolean aFi;

        static {
        }

        public SavedState() {
        }

        SavedState(Parcel parcel0) {
        }

        public SavedState(SavedState linearLayoutManager$SavedState0) {
            this.aFg = linearLayoutManager$SavedState0.aFg;
            this.aFh = linearLayoutManager$SavedState0.aFh;
            this.aFi = linearLayoutManager$SavedState0.aFi;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        void eq() {
        }

        boolean nX() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.recyclerview.widget.LinearLayoutManager.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwwwwwwwwwwww(Parcel parcel0) {
                return new SavedState(parcel0);
            }

            public SavedState[] be(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwwwwwwwwwwwww(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    static final boolean DEBUG;
    public static final int HORIZONTAL;
    private static final String TAG;
    public static final int VERTICAL;
    public static final int aEI;
    private LayoutState aEJ;
    OrientationHelper aEK;
    private boolean aEL;
    private boolean aEM;
    boolean aEN;
    private boolean aEO;
    private boolean aEP;
    int aEQ;
    int aER;
    private boolean aES;
    SavedState aET;
    final AnchorInfo aEU;
    private final LayoutChunkResult aEV;
    private int aEW;
    private static final float acd;
    int mOrientation;

    public LinearLayoutManager(Context context0) {
    }

    public LinearLayoutManager(Context context0, int v, boolean z) {
    }

    public LinearLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void O0(int v, int v1) {
    }

    public void O0(boolean z) {
    }

    public void O00(boolean z) {
    }

    public void O000(boolean z) {
    }

    View OO0000000(int v, int v1) {
    }

    public void OO00000000(int v, int v1) {
        this.aEQ = v;
        this.aER = v1;
        SavedState linearLayoutManager$SavedState0 = this.aET;
        if(linearLayoutManager$SavedState0 != null) {
            linearLayoutManager$SavedState0.eq();
        }
        this.requestLayout();
    }

    private void OO000000000(int v, int v1) {
        LayoutState linearLayoutManager$LayoutState0 = this.aEJ;
        linearLayoutManager$LayoutState0.aEB = v1 - this.aEK.oe();
        this.aEJ.aEC = v;
        this.aEJ.aED = this.aEN ? 1 : -1;
        this.aEJ.fa = -1;
        this.aEJ.wb = v1;
        this.aEJ.mScrollingOffset = 0x80000000;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        this.nH();
        return ScrollbarHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0, this.aEK, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((boolean)(this.aEP ^ 1)), true), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((boolean)(this.aEP ^ 1)), true), this, this.aEP);
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        return this.aEN ? this.Wwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0) : this.Wwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0, this.getChildCount() - 1, -1, recyclerView$State0.getItemCount());
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        return this.aEN ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0);
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$State0);
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        if(this.getChildCount() != 0 && v != 0) {
            this.aEJ.aEA = true;
            this.nH();
            int v1 = v <= 0 ? -1 : 1;
            int v2 = Math.abs(v);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, v2, true, recyclerView$State0);
            int v3 = this.aEJ.mScrollingOffset + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.aEJ, recyclerView$State0, false);
            if(v3 < 0) {
                return 0;
            }
            if(v2 > v3) {
                v = v1 * v3;
            }
            this.aEK.bh(-v);
            this.aEJ.aFe = v;
            return v;
        }
        return 0;
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnchorInfo linearLayoutManager$AnchorInfo0) {
        this.OO000000000(linearLayoutManager$AnchorInfo0.mPosition, linearLayoutManager$AnchorInfo0.aEX);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, boolean z1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, State recyclerView$State0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnchorInfo linearLayoutManager$AnchorInfo0) {
        this.O0(linearLayoutManager$AnchorInfo0.mPosition, linearLayoutManager$AnchorInfo0.aEX);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v, int v1) {
        if(v == v1) {
            return;
        }
        if(v1 > v) {
            for(int v2 = v1 - 1; v2 >= v; --v2) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, recyclerView$Recycler0);
            }
        }
        else {
            while(v > v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView$Recycler0);
                --v;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, LayoutState linearLayoutManager$LayoutState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0) {
        boolean z = false;
        if(!recyclerView$State0.oU()) {
            int v = this.aEQ;
            if(v != -1) {
                if(v >= 0 && v < recyclerView$State0.getItemCount()) {
                    linearLayoutManager$AnchorInfo0.mPosition = this.aEQ;
                    if(this.aET != null && (this.aET.nX())) {
                        linearLayoutManager$AnchorInfo0.aEY = this.aET.aFi;
                        if(linearLayoutManager$AnchorInfo0.aEY) {
                            linearLayoutManager$AnchorInfo0.aEX = this.aEK.og() - this.aET.aFh;
                            return true;
                        }
                        linearLayoutManager$AnchorInfo0.aEX = this.aEK.oe() + this.aET.aFh;
                        return true;
                    }
                    if(this.aER == 0x80000000) {
                        View view0 = this.ba(this.aEQ);
                        if(view0 != null) {
                            if(this.aEK.Uuuuu(view0) > this.aEK.getTotalSpace()) {
                                linearLayoutManager$AnchorInfo0.nU();
                                return true;
                            }
                            if(this.aEK.Uuuuuuuuu(view0) - this.aEK.oe() < 0) {
                                linearLayoutManager$AnchorInfo0.aEX = this.aEK.oe();
                                linearLayoutManager$AnchorInfo0.aEY = false;
                                return true;
                            }
                            if(this.aEK.og() - this.aEK.Uuuuuuuu(view0) < 0) {
                                linearLayoutManager$AnchorInfo0.aEX = this.aEK.og();
                                linearLayoutManager$AnchorInfo0.aEY = true;
                                return true;
                            }
                            linearLayoutManager$AnchorInfo0.aEX = linearLayoutManager$AnchorInfo0.aEY ? this.aEK.Uuuuuuuu(view0) + this.aEK.od() : this.aEK.Uuuuuuuuu(view0);
                            return true;
                        }
                        if(this.getChildCount() > 0) {
                            int v1 = this.Xxxxxxxxxxx(this.getChildAt(0));
                            if(this.aEQ < v1 == this.aEN) {
                                z = true;
                            }
                            linearLayoutManager$AnchorInfo0.aEY = z;
                        }
                        linearLayoutManager$AnchorInfo0.nU();
                        return true;
                    }
                    linearLayoutManager$AnchorInfo0.aEY = this.aEN;
                    if(this.aEN) {
                        linearLayoutManager$AnchorInfo0.aEX = this.aEK.og() - this.aER;
                        return true;
                    }
                    linearLayoutManager$AnchorInfo0.aEX = this.aEK.oe() + this.aER;
                    return true;
                }
                this.aEQ = -1;
                this.aER = 0x80000000;
            }
        }
        return false;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, LayoutState linearLayoutManager$LayoutState0, State recyclerView$State0, boolean z) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
    }

    View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, int v1, int v2) {
        this.nH();
        int v3 = this.aEK.oe();
        int v4 = this.aEK.og();
        View view0 = null;
        View view1 = null;
        while(v != v1) {
            View view2 = this.getChildAt(v);
            int v5 = this.Xxxxxxxxxxx(view2);
            if(v5 >= 0 && v5 < v2) {
                if(!((LayoutParams)view2.getLayoutParams()).oC()) {
                    if(this.aEK.Uuuuuuuuu(view2) < v4 && this.aEK.Uuuuuuuu(view2) >= v3) {
                        return view2;
                    }
                    if(view0 == null) {
                        view0 = view2;
                    }
                }
                else if(view1 == null) {
                    view1 = view2;
                }
            }
            v += (v1 <= v ? -1 : 1);
        }
        return view0 == null ? view1 : view0;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, State recyclerView$State0, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
    }

    @Override  // androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, int v, int v1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AnchorInfo linearLayoutManager$AnchorInfo0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, LayoutState linearLayoutManager$LayoutState0, LayoutChunkResult linearLayoutManager$LayoutChunkResult0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, LayoutState linearLayoutManager$LayoutState0, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, Recycler recyclerView$Recycler0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, State recyclerView$State0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void assertNotInLayoutOrScroll(String s) {
        if(this.aET == null) {
            super.assertNotInLayoutOrScroll(s);
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public View ba(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider
    public PointF bb(int v) {
    }

    public void bc(int v) {
    }

    int bd(int v) {
    }

    public int getOrientation() {
    }

    protected boolean isLayoutRTL() {
    }

    public boolean isSmoothScrollbarEnabled() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nA() {
    }

    public boolean nB() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nC() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean nD() {
    }

    public boolean nE() {
    }

    private void nF() {
        if(this.mOrientation != 1 && (this.isLayoutRTL())) {
            this.aEN = this.aEM ^ 1;
            return;
        }
        this.aEN = this.aEM;
    }

    public boolean nG() {
    }

    void nH() {
    }

    LayoutState nI() {
        return new LayoutState();
    }

    boolean nJ() {
    }

    public int nK() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    boolean nL() {
    }

    private View nM() {
    }

    private View nN() {
    }

    public int nO() {
    }

    public int nP() {
    }

    public int nQ() {
        View view0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getChildCount() - 1, -1, false, true);
        return view0 == null ? -1 : this.Xxxxxxxxxxx(view0);
    }

    public int nR() {
    }

    private void nS() {
    }

    void nT() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public LayoutParams nl() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public boolean np() {
        return this.aET == null && this.aEL == this.aEO;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public Parcelable onSaveInstanceState() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$LayoutManager
    public void scrollToPosition(int v) {
    }

    public void setOrientation(int v) {
        switch(v) {
            case 0: 
            case 1: {
                break;
            }
            default: {
                throw new IllegalArgumentException("invalid orientation:" + v);
            }
        }
        this.assertNotInLayoutOrScroll(null);
        if(v != this.mOrientation || this.aEK == null) {
            this.aEK = OrientationHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v);
            this.aEU.aEK = this.aEK;
            this.mOrientation = v;
            this.requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z) {
    }
}

