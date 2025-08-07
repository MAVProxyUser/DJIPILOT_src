package androidx.recyclerview.widget;

import android.content.Context;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecyclerView extends ViewGroup implements NestedScrollingChild2, ScrollingView {
    public static abstract class Adapter {
        private boolean mHasStableIds;
        private final AdapterDataObservable mObservable;

        public final void bindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        }

        public final ViewHolder createViewHolder(ViewGroup viewGroup0, int v) {
        }

        public abstract int getItemCount();

        public long getItemId(int v) {
        }

        public int getItemViewType(int v) {
        }

        public final boolean hasObservers() {
        }

        public final boolean hasStableIds() {
        }

        public final void notifyDataSetChanged() {
        }

        public final void notifyItemChanged(int v) {
        }

        public final void notifyItemChanged(int v, Object object0) {
            this.mObservable.notifyItemRangeChanged(v, 1, object0);
        }

        public final void notifyItemInserted(int v) {
        }

        public final void notifyItemMoved(int v, int v1) {
            this.mObservable.notifyItemMoved(v, v1);
        }

        public final void notifyItemRangeChanged(int v, int v1) {
        }

        public final void notifyItemRangeChanged(int v, int v1, Object object0) {
        }

        public final void notifyItemRangeInserted(int v, int v1) {
        }

        public final void notifyItemRangeRemoved(int v, int v1) {
        }

        public final void notifyItemRemoved(int v) {
            this.mObservable.notifyItemRangeRemoved(v, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        }

        public abstract void onBindViewHolder(ViewHolder arg1, int arg2);

        public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v, List list0) {
        }

        public abstract ViewHolder onCreateViewHolder(ViewGroup arg1, int arg2);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
        }

        public boolean onFailedToRecycleView(ViewHolder recyclerView$ViewHolder0) {
        }

        public void onViewAttachedToWindow(ViewHolder recyclerView$ViewHolder0) {
        }

        public void onViewDetachedFromWindow(ViewHolder recyclerView$ViewHolder0) {
        }

        public void onViewRecycled(ViewHolder recyclerView$ViewHolder0) {
        }

        public void registerAdapterDataObserver(AdapterDataObserver recyclerView$AdapterDataObserver0) {
        }

        public void setHasStableIds(boolean z) {
        }

        public void unregisterAdapterDataObserver(AdapterDataObserver recyclerView$AdapterDataObserver0) {
        }
    }

    static class AdapterDataObservable extends Observable {
        public boolean hasObservers() {
        }

        public void notifyChanged() {
            for(int v = this.mObservers.size() - 1; v >= 0; --v) {
                ((AdapterDataObserver)this.mObservers.get(v)).onChanged();
            }
        }

        public void notifyItemMoved(int v, int v1) {
            for(int v2 = this.mObservers.size() - 1; v2 >= 0; --v2) {
                ((AdapterDataObserver)this.mObservers.get(v2)).Wwwwwwwwww(v, v1, 1);
            }
        }

        public void notifyItemRangeChanged(int v, int v1) {
        }

        public void notifyItemRangeChanged(int v, int v1, Object object0) {
        }

        public void notifyItemRangeInserted(int v, int v1) {
        }

        public void notifyItemRangeRemoved(int v, int v1) {
        }
    }

    public static abstract class AdapterDataObserver {
        public void OO000(int v, int v1) {
        }

        public void OO0000(int v, int v1) {
        }

        public void OO00000(int v, int v1) {
        }

        public void Wwwwwwwwww(int v, int v1, int v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }

        public void onChanged() {
        }
    }

    public interface ChildDrawingOrderCallback {
        int O00(int arg1, int arg2);
    }

    public static class EdgeEffectFactory {
        public @interface EdgeDirection {
        }

        public static final int aGe;
        public static final int aGf;
        public static final int aGg;
        public static final int aGh;

        protected EdgeEffect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v) {
            return new EdgeEffect(recyclerView0.getContext());
        }
    }

    public static abstract class ItemAnimator {
        public @interface AdapterChanges {
        }

        public interface ItemAnimatorFinishedListener {
            void oo();
        }

        interface ItemAnimatorListener {
            void Wwwwwwwwwwwwwwwwwwww(ViewHolder arg1);
        }

        public static class ItemHolderInfo {
            public int aGp;
            public int bottom;
            public int left;
            public int right;
            public int top;

            public ItemHolderInfo Wwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            }

            public ItemHolderInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {
            }
        }

        public static final int FLAG_APPEARED_IN_PRE_LAYOUT;
        public static final int FLAG_MOVED;
        public static final int FLAG_REMOVED;
        public static final int aBJ;
        public static final int aGi;
        private ItemAnimatorListener aGj;
        private ArrayList aGk;
        private long aGl;
        private long aGm;
        private long aGn;
        private long aGo;

        public void Wwwww(long v) {
        }

        public void Wwwwww(long v) {
        }

        public void Wwwwwww(long v) {
        }

        public void Wwwwwwww(long v) {
            this.aGn = v;
        }

        public void Wwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        public final void Wwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        public void Wwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        public final void Wwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1);

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ItemHolderInfo arg2, ItemHolderInfo arg3);

        public ItemHolderInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, ViewHolder recyclerView$ViewHolder0) {
        }

        public ItemHolderInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0, ViewHolder recyclerView$ViewHolder0, int v, List list0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemAnimatorListener recyclerView$ItemAnimator$ItemAnimatorListener0) {
        }

        public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemAnimatorFinishedListener recyclerView$ItemAnimator$ItemAnimatorFinishedListener0) {
        }

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1, ViewHolder arg2, ItemHolderInfo arg3, ItemHolderInfo arg4);

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, List list0) {
            return this.canReuseUpdatedViewHolder(recyclerView$ViewHolder0);
        }

        public boolean canReuseUpdatedViewHolder(ViewHolder recyclerView$ViewHolder0) {
        }

        public abstract boolean isRunning();

        public abstract void mQ();

        public abstract void mS();

        public long oi() {
        }

        public long oj() {
            return this.aGl;
        }

        public long ok() {
        }

        public long ol() {
        }

        public final void om() {
        }

        public ItemHolderInfo on() {
        }
    }

    class ItemAnimatorRestoreListener implements ItemAnimatorListener {
        final RecyclerView aGd;

        ItemAnimatorRestoreListener(RecyclerView recyclerView0) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }
    }

    public static abstract class ItemDecoration {
        @Deprecated
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
        }

        @Deprecated
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v, RecyclerView recyclerView0) {
            rect0.set(0, 0, 0, 0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0, RecyclerView recyclerView0, State recyclerView$State0) {
        }
    }

    public static abstract class LayoutManager {
        public interface LayoutPrefetchRegistry {
            void O0000(int arg1, int arg2);
        }

        public static class Properties {
            public boolean aGE;
            public boolean aGF;
            public int orientation;
            public int spanCount;

        }

        boolean aGA;
        private int aGB;
        private int aGC;
        private final Callback aGq;
        private final Callback aGr;
        ViewBoundsCheck aGs;
        ViewBoundsCheck aGt;
        SmoothScroller aGu;
        boolean aGv;
        boolean aGw;
        private boolean aGx;
        private boolean aGy;
        int aGz;
        ChildHelper mChildHelper;
        private int mHeight;
        boolean mIsAttachedToWindow;
        RecyclerView mRecyclerView;
        private int mWidth;

        public View Kkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v, ((LayoutParams)view0.getLayoutParams()));
        }

        public void Kkkkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
        }

        void OO0(int v, int v1) {
        }

        void OO00(int v, int v1) {
        }

        public void OO0000000(boolean z) {
        }

        public final void OO00000000(boolean z) {
        }

        @Deprecated
        public void OO000000000(boolean z) {
            this.aGw = z;
        }

        public void QQOOOOOOOOO(int v, int v1) {
        }

        public void Uu(View view0) {
            this.Kkkkkkkkkkkkkkkkkkkkkkkk(view0, -1);
        }

        public void Uuu(View view0) {
            if(this.mRecyclerView.mItemAnimator != null) {
                this.mRecyclerView.mItemAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView.getChildViewHolderInt(view0));
            }
        }

        private static boolean Wwwwwwww(int v, int v1, int v2) {
            int v3 = View.MeasureSpec.getMode(v1);
            int v4 = View.MeasureSpec.getSize(v1);
            if(v2 > 0 && v != v2) {
                return false;
            }
            switch(v3) {
                case 0x80000000: {
                    return v4 >= v;
                }
                case 0: {
                    return true;
                }
                default: {
                    return v3 != 0x40000000 ? false : v4 == v;
                }
            }
        }

        public static int Wwwwwwwww(int v, int v1, int v2) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
            return 0;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
            this.OO00(View.MeasureSpec.makeMeasureSpec(recyclerView0.getWidth(), 0x40000000), View.MeasureSpec.makeMeasureSpec(recyclerView0.getHeight(), 0x40000000));
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }

        public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, boolean z) {
        }

        public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }

        public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, boolean z) {
        }

        public static Properties Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v, int v1) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            if((viewGroup$LayoutParams0 instanceof LayoutParams)) {
                return new LayoutParams(((LayoutParams)viewGroup$LayoutParams0));
            }
            return (viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) ? new LayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new LayoutParams(viewGroup$LayoutParams0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0) {
            View view0 = this.getChildAt(v);
            this.removeViewAt(v);
            recyclerView$Recycler0.Zz(view0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Recycler recyclerView$Recycler0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, int v1) {
            this.mRecyclerView.defaultOnMeasure(v, v1);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothScroller recyclerView$SmoothScroller0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, Recycler recyclerView$Recycler0) {
            this.mIsAttachedToWindow = false;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView0, recyclerView$Recycler0);
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, LayoutParams recyclerView$LayoutParams0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, View view0, Rect rect0, boolean z) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView0, view0, rect0, z, false);
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, int v, View view0) {
        }

        private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, View view0, Rect rect0, boolean z) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Recycler recyclerView$Recycler0, State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, State recyclerView$State0, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LayoutPrefetchRegistry recyclerView$LayoutManager$LayoutPrefetchRegistry0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Recycler recyclerView$Recycler0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, v, this.getChildAt(v));
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v, int v1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, LayoutParams recyclerView$LayoutParams0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Recycler recyclerView$Recycler0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, this.mChildHelper.indexOfChild(view0), view0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, Rect rect0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, Adapter recyclerView$Adapter1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AccessibilityEvent accessibilityEvent0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
            if((this.mRecyclerView.canScrollVertically(-1)) || (this.mRecyclerView.canScrollHorizontally(-1))) {
                accessibilityNodeInfoCompat0.addAction(0x2000);
                accessibilityNodeInfoCompat0.setScrollable(true);
            }
            if((this.mRecyclerView.canScrollVertically(1)) || (this.mRecyclerView.canScrollHorizontally(1))) {
                accessibilityNodeInfoCompat0.addAction(0x1000);
                accessibilityNodeInfoCompat0.setScrollable(true);
            }
            accessibilityNodeInfoCompat0.Wwwwwwwww(CollectionInfoCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Recycler0, recyclerView$State0), false, 0));
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothScroller recyclerView$SmoothScroller0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State recyclerView$State0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, int v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, Recycler recyclerView$Recycler0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, State recyclerView$State0, int v) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, LayoutParams recyclerView$LayoutParams0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Bundle bundle0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, boolean z1) {
            int v = !this.aGs.Kkkkkkkkkkkkkkkkkkkk(view0, 0x6003) || !this.aGt.Kkkkkkkkkkkkkkkkkkkk(view0, 0x6003) ? 0 : 1;
            return z ? v != 0 : v ^ 1;
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutParams recyclerView$LayoutParams0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, int v, Bundle bundle0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler recyclerView$Recycler0, State recyclerView$State0, View view0, int v, Bundle bundle0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, View view0, Rect rect0, boolean z, boolean z1) {
        }

        @Deprecated
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, View view0, View view1) {
            return (this.oq()) || (recyclerView0.isComputingLayout());
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, State recyclerView$State0, View view0, View view1) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, ArrayList arrayList0, int v, int v1) {
        }

        public int Xx(View view0) {
        }

        public int Xxx(View view0) {
        }

        public int Xxxx(View view0) {
        }

        public void Xxxxx(View view0) {
        }

        public void Xxxxxx(View view0) {
        }

        public void Xxxxxxx(View view0) {
        }

        public void Xxxxxxxx(View view0) {
        }

        public void Xxxxxxxxx(View view0) {
        }

        public int Xxxxxxxxxx(View view0) {
        }

        public int Xxxxxxxxxxx(View view0) {
            return ((LayoutParams)view0.getLayoutParams()).oF();
        }

        public int Zzzzz(View view0) {
        }

        public int Zzzzzz(View view0) {
        }

        public int Zzzzzzz(View view0) {
        }

        public int Zzzzzzzz(View view0) {
        }

        public int Zzzzzzzzz(View view0) {
            return view0.getBottom() + this.Zzzzzzz(view0);
        }

        public int Zzzzzzzzzz(View view0) {
        }

        public int Zzzzzzzzzzz(View view0) {
        }

        public void addView(View view0) {
        }

        public void addView(View view0, int v) {
        }

        public void assertInLayoutOrScroll(String s) {
        }

        public void assertNotInLayoutOrScroll(String s) {
        }

        public View ba(int v) {
        }

        public void bi(int v) {
        }

        public View findContainingItemView(View view0) {
        }

        public int getBaseline() {
        }

        public View getChildAt(int v) {
            return this.mChildHelper == null ? null : this.mChildHelper.getChildAt(v);
        }

        public int getChildCount() {
        }

        public boolean getClipToPadding() {
        }

        public void getDecoratedBoundsWithMargins(View view0, Rect rect0) {
        }

        public View getFocusedChild() {
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getItemCount() {
        }

        public int getLayoutDirection() {
            return ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this.mRecyclerView);
        }

        public int getMinimumHeight() {
        }

        public int getMinimumWidth() {
        }

        public int getPaddingBottom() {
            return this.mRecyclerView == null ? 0 : this.mRecyclerView.getPaddingBottom();
        }

        public int getPaddingEnd() {
        }

        public int getPaddingLeft() {
        }

        public int getPaddingRight() {
        }

        public int getPaddingStart() {
        }

        public int getPaddingTop() {
        }

        public int getWidth() {
        }

        public boolean hasFocus() {
        }

        public boolean isAttachedToWindow() {
        }

        public boolean isFocused() {
        }

        public void measureChild(View view0, int v, int v1) {
        }

        public boolean nA() {
        }

        public boolean nC() {
        }

        public boolean nD() {
        }

        boolean nL() {
        }

        public abstract LayoutParams nl();

        public boolean np() {
        }

        public void offsetChildrenHorizontal(int v) {
        }

        public void offsetChildrenVertical(int v) {
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        }

        public void onRestoreInstanceState(Parcelable parcelable0) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int v) {
        }

        public final boolean op() {
        }

        public boolean oq() {
            return this.aGu != null && (this.aGu.isRunning());
        }

        public int or() {
        }

        public int os() {
        }

        public boolean ot() {
        }

        void ou() {
        }

        public void ov() {
        }

        boolean ow() {
        }

        boolean performAccessibilityAction(int v, Bundle bundle0) {
        }

        public void postOnAnimation(Runnable runnable0) {
        }

        public void removeAllViews() {
        }

        public boolean removeCallbacks(Runnable runnable0) {
        }

        public void removeView(View view0) {
        }

        public void removeViewAt(int v) {
        }

        public void requestLayout() {
        }

        public void scrollToPosition(int v) {
        }

        public void setMeasuredDimension(int v, int v1) {
        }

        void setRecyclerView(RecyclerView recyclerView0) {
        }

        class androidx.recyclerview.widget.RecyclerView.LayoutManager.1 implements Callback {
            final LayoutManager aGD;

            androidx.recyclerview.widget.RecyclerView.LayoutManager.1(LayoutManager recyclerView$LayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int Zzz(View view0) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int Zzzz(View view0) {
                LayoutParams recyclerView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                return this.aGD.Xx(view0) - recyclerView$LayoutParams0.leftMargin;
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public View getChildAt(int v) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int getChildCount() {
                return this.aGD.getChildCount();
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public View ox() {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int oy() {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int oz() {
            }
        }


        class androidx.recyclerview.widget.RecyclerView.LayoutManager.2 implements Callback {
            final LayoutManager aGD;

            androidx.recyclerview.widget.RecyclerView.LayoutManager.2(LayoutManager recyclerView$LayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int Zzz(View view0) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int Zzzz(View view0) {
                LayoutParams recyclerView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                return this.aGD.Zzzzzzzzzzz(view0) - recyclerView$LayoutParams0.topMargin;
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public View getChildAt(int v) {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int getChildCount() {
                return this.aGD.getChildCount();
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public View ox() {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int oy() {
            }

            @Override  // androidx.recyclerview.widget.ViewBoundsCheck$Callback
            public int oz() {
            }
        }

    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final Rect aDl;
        ViewHolder aEj;
        boolean aGG;
        boolean aGH;

        public LayoutParams(int v, int v1) {
            super(v, v1);
            this.aDl = new Rect();
            this.aGG = true;
            this.aGH = false;
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams recyclerView$LayoutParams0) {
        }

        public boolean oA() {
        }

        public boolean oB() {
            return this.aEj.isInvalid();
        }

        public boolean oC() {
        }

        public boolean oD() {
            return this.aEj.isUpdated();
        }

        @Deprecated
        public int oE() {
            return this.aEj.getPosition();
        }

        public int oF() {
        }

        public int oG() {
        }
    }

    public interface OnChildAttachStateChangeListener {
        void Llll(View arg1);

        void Lllll(View arg1);
    }

    public static abstract class OnFlingListener {
        public abstract boolean QQOOOOOOOO(int arg1, int arg2);
    }

    public interface OnItemTouchListener {
        boolean onInterceptTouchEvent(RecyclerView arg1, MotionEvent arg2);

        void onRequestDisallowInterceptTouchEvent(boolean arg1);

        void onTouchEvent(RecyclerView arg1, MotionEvent arg2);
    }

    public static abstract class OnScrollListener {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }
    }

    public @interface Orientation {
    }

    public static class RecycledViewPool {
        static class ScrapData {
            final ArrayList aGL;
            int aGM;
            long aGN;
            long aGO;

        }

        private static final int aGI;
        SparseArray aGJ;
        private int aGK;

        public void QQOOOOOOO(int v, int v1) {
        }

        public void Wwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, long v2) {
        }

        long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, Adapter recyclerView$Adapter1, boolean z) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, long v2) {
        }

        public int bj(int v) {
            return this.bl(v).aGL.size();
        }

        public ViewHolder bk(int v) {
        }

        private ScrapData bl(int v) {
        }

        public void clear() {
            for(int v = 0; v < this.aGJ.size(); ++v) {
                ((ScrapData)this.aGJ.valueAt(v)).aGL.clear();
            }
        }

        void detach() {
        }

        void hj() {
        }

        int size() {
            int v1 = 0;
            for(int v = 0; v < this.aGJ.size(); ++v) {
                ArrayList arrayList0 = ((ScrapData)this.aGJ.valueAt(v)).aGL;
                if(arrayList0 != null) {
                    v1 += arrayList0.size();
                }
            }
            return v1;
        }
    }

    public final class Recycler {
        final ArrayList aGP;
        ArrayList aGQ;
        final ArrayList aGR;
        private final List aGS;
        private int aGT;
        int aGU;
        RecycledViewPool aGV;
        private ViewCacheExtension aGW;
        static final int aGX;
        final RecyclerView aGd;

        public Recycler() {
            this.aGP = new ArrayList();
            this.aGQ = null;
            this.aGR = new ArrayList();
            this.aGS = Collections.unmodifiableList(this.aGP);
            this.aGT = 2;
            this.aGU = 2;
        }

        void Ccccccccc(View view0) {
        }

        void Cccccccccc(View view0) {
        }

        void Ccccccccccc(View view0) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
        }

        void QQOOOOOO(int v, int v1) {
        }

        void Wwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            if(RecyclerView.this.mRecyclerListener != null) {
                RecyclerView.this.mRecyclerListener.onViewRecycled(recyclerView$ViewHolder0);
            }
            if(RecyclerView.this.mAdapter != null) {
                RecyclerView.this.mAdapter.onViewRecycled(recyclerView$ViewHolder0);
            }
            if(RecyclerView.this.mState != null) {
                RecyclerView.this.mViewInfoStore.Kkkkkkkkkkkkkkk(recyclerView$ViewHolder0);
            }
        }

        void Wwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            if(recyclerView$ViewHolder0.mInChangeScrap) {
                this.aGQ.remove(recyclerView$ViewHolder0);
            }
            else {
                this.aGP.remove(recyclerView$ViewHolder0);
            }
            recyclerView$ViewHolder0.mScrapContainer = null;
            recyclerView$ViewHolder0.mInChangeScrap = false;
            recyclerView$ViewHolder0.clearReturnedFromScrapFlag();
        }

        void Wwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            int v;
            boolean z = false;
            if(!recyclerView$ViewHolder0.isScrap() && recyclerView$ViewHolder0.itemView.getParent() == null) {
                if(!recyclerView$ViewHolder0.isTmpDetached()) {
                    if(!recyclerView$ViewHolder0.shouldIgnore()) {
                        boolean z1 = recyclerView$ViewHolder0.doesTransientStatePreventRecycling();
                        if(recyclerView$ViewHolder0.isRecyclable()) {
                            if(this.aGU > 0 && !recyclerView$ViewHolder0.hasAnyOfTheFlags(0x20E)) {
                                int v1 = this.aGR.size();
                                if(v1 >= this.aGU && v1 > 0) {
                                    this.bp(0);
                                    --v1;
                                }
                                if((RecyclerView.ALLOW_THREAD_GAP_WORK) && v1 > 0 && !RecyclerView.this.mPrefetchRegistry.aV(recyclerView$ViewHolder0.mPosition)) {
                                    int v2;
                                    for(v2 = v1 - 1; v2 >= 0; --v2) {
                                        int v3 = ((ViewHolder)this.aGR.get(v2)).mPosition;
                                        if(!RecyclerView.this.mPrefetchRegistry.aV(v3)) {
                                            break;
                                        }
                                    }
                                    v1 = v2 + 1;
                                }
                                this.aGR.add(v1, recyclerView$ViewHolder0);
                                v = 1;
                            }
                            else {
                                v = 0;
                            }
                            if(v == 0) {
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, true);
                                z = true;
                            }
                        }
                        else {
                            v = 0;
                        }
                        RecyclerView.this.mViewInfoStore.Kkkkkkkkkkkkkkk(recyclerView$ViewHolder0);
                        if(v == 0 && !z && (z1)) {
                            recyclerView$ViewHolder0.mOwnerRecyclerView = null;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + recyclerView$ViewHolder0 + RecyclerView.this.exceptionLabel());
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Scrapped or attached views may not be recycled. isScrap:");
            stringBuilder0.append(recyclerView$ViewHolder0.isScrap());
            stringBuilder0.append(" isAttached:");
            if(recyclerView$ViewHolder0.itemView.getParent() != null) {
                z = true;
            }
            stringBuilder0.append(z);
            stringBuilder0.append(RecyclerView.this.exceptionLabel());
            throw new IllegalArgumentException(stringBuilder0.toString());
        }

        private void Wwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        private void Wwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            if(RecyclerView.this.isAccessibilityEnabled()) {
                View view0 = recyclerView$ViewHolder0.itemView;
                if(ViewCompat.Www(view0) == 0) {
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, 1);
                }
                if(!ViewCompat.Wwwwwwwwww(view0)) {
                    recyclerView$ViewHolder0.addFlags(0x4000);
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, RecyclerView.this.mAccessibilityDelegate.pf());
                }
            }
        }

        boolean Wwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
            if(recyclerView$ViewHolder0.isRemoved()) {
                return RecyclerView.this.mState.oU();
            }
            if(recyclerView$ViewHolder0.mPosition >= 0 && recyclerView$ViewHolder0.mPosition < RecyclerView.this.mAdapter.getItemCount()) {
                if(!RecyclerView.this.mState.oU() && RecyclerView.this.mAdapter.getItemViewType(recyclerView$ViewHolder0.mPosition) != recyclerView$ViewHolder0.getItemViewType()) {
                    return false;
                }
                return RecyclerView.this.mAdapter.hasStableIds() ? recyclerView$ViewHolder0.getItemId() == RecyclerView.this.mAdapter.getItemId(recyclerView$ViewHolder0.mPosition) : true;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + recyclerView$ViewHolder0 + RecyclerView.this.exceptionLabel());
        }

        ViewHolder Wwwwwwwwwwwwwwwwwwww(int v, boolean z) {
        }

        View Wwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, boolean z) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v, int v1, long v2) {
        }

        ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, long v1) {
        }

        ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, boolean z) {
            for(int v2 = this.aGP.size() - 1; v2 >= 0; --v2) {
                ViewHolder recyclerView$ViewHolder0 = (ViewHolder)this.aGP.get(v2);
                if(recyclerView$ViewHolder0.getItemId() == v && !recyclerView$ViewHolder0.wasReturnedFromScrap()) {
                    if(v1 == recyclerView$ViewHolder0.getItemViewType()) {
                        recyclerView$ViewHolder0.addFlags(0x20);
                        if((recyclerView$ViewHolder0.isRemoved()) && !RecyclerView.this.mState.oU()) {
                            recyclerView$ViewHolder0.setFlags(2, 14);
                        }
                        return recyclerView$ViewHolder0;
                    }
                    if(!z) {
                        this.aGP.remove(v2);
                        RecyclerView.this.removeDetachedView(recyclerView$ViewHolder0.itemView, false);
                        this.Cccccccccc(recyclerView$ViewHolder0.itemView);
                    }
                }
            }
            for(int v3 = this.aGR.size() - 1; v3 >= 0; --v3) {
                ViewHolder recyclerView$ViewHolder1 = (ViewHolder)this.aGR.get(v3);
                if(recyclerView$ViewHolder1.getItemId() == v) {
                    if(v1 == recyclerView$ViewHolder1.getItemViewType()) {
                        if(!z) {
                            this.aGR.remove(v3);
                        }
                        return recyclerView$ViewHolder1;
                    }
                    if(!z) {
                        this.bp(v3);
                        return null;
                    }
                }
            }
            return null;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, Adapter recyclerView$Adapter1, boolean z) {
        }

        public void Zz(View view0) {
        }

        public void bm(int v) {
            this.aGT = v;
            this.oH();
        }

        public int bn(int v) {
        }

        public View bo(int v) {
        }

        void bp(int v) {
        }

        View bq(int v) {
            return ((ViewHolder)this.aGP.get(v)).itemView;
        }

        ViewHolder br(int v) {
        }

        public void clear() {
        }

        void clearOldPositions() {
            int v = this.aGR.size();
            for(int v2 = 0; v2 < v; ++v2) {
                ((ViewHolder)this.aGR.get(v2)).clearOldPosition();
            }
            int v3 = this.aGP.size();
            for(int v4 = 0; v4 < v3; ++v4) {
                ((ViewHolder)this.aGP.get(v4)).clearOldPosition();
            }
            ArrayList arrayList0 = this.aGQ;
            if(arrayList0 != null) {
                int v5 = arrayList0.size();
                for(int v1 = 0; v1 < v5; ++v1) {
                    ((ViewHolder)this.aGQ.get(v1)).clearOldPosition();
                }
            }
        }

        RecycledViewPool getRecycledViewPool() {
            if(this.aGV == null) {
                this.aGV = new RecycledViewPool();
            }
            return this.aGV;
        }

        void markItemDecorInsetsDirty() {
        }

        void markKnownViewsInvalid() {
        }

        void oH() {
        }

        public List oI() {
        }

        void oJ() {
        }

        int oK() {
        }

        void oL() {
        }

        void offsetPositionRecordsForInsert(int v, int v1) {
        }

        void offsetPositionRecordsForMove(int v, int v1) {
        }

        void offsetPositionRecordsForRemove(int v, int v1, boolean z) {
        }

        void setRecycledViewPool(RecycledViewPool recyclerView$RecycledViewPool0) {
        }

        void setViewCacheExtension(ViewCacheExtension recyclerView$ViewCacheExtension0) {
        }
    }

    public interface RecyclerListener {
        void onViewRecycled(ViewHolder arg1);
    }

    class RecyclerViewDataObserver extends AdapterDataObserver {
        final RecyclerView aGd;

        RecyclerViewDataObserver(RecyclerView recyclerView0) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
        public void OO000(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
        public void OO0000(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
        public void Wwwwwwwwww(int v, int v1, int v2) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }

        void oM() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
        public void onChanged() {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        Parcelable aGY;

        static {
        }

        SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        SavedState(Parcelable parcelable0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SavedState recyclerView$SavedState0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.recyclerview.widget.RecyclerView.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState Wwwwwwwwwwwwwwww(Parcel parcel0) {
                return new SavedState(parcel0, null);
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
            }

            public SavedState[] bs(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class SimpleOnItemTouchListener implements OnItemTouchListener {
        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        }
    }

    public static abstract class SmoothScroller {
        public static class Action {
            public static final int aHd;
            private int aHe;
            private int aHf;
            private int aHg;
            private boolean aHh;
            private int aHi;
            private int mDuration;
            private Interpolator mInterpolator;

            public Action(int v, int v1) {
                this(v, v1, 0x80000000, null);
            }

            public Action(int v, int v1, int v2) {
                this(v, v1, v2, null);
            }

            public Action(int v, int v1, int v2, Interpolator interpolator0) {
                this.aHg = -1;
                this.aHh = false;
                this.aHi = 0;
                this.aHe = v;
                this.aHf = v1;
                this.mDuration = v2;
                this.mInterpolator = interpolator0;
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Interpolator interpolator0) {
            }

            public void bv(int v) {
            }

            public void bw(int v) {
            }

            public int getDuration() {
            }

            public Interpolator getInterpolator() {
            }

            boolean oP() {
            }

            public int oQ() {
            }

            public int oR() {
            }

            public void setDuration(int v) {
                this.aHh = true;
                this.mDuration = v;
            }

            public void setInterpolator(Interpolator interpolator0) {
            }

            private void validate() {
            }
        }

        public interface ScrollVectorProvider {
            PointF bb(int arg1);
        }

        private LayoutManager aFZ;
        private int aGZ;
        private boolean aHa;
        private View aHb;
        private final Action aHc;
        private boolean afZ;
        private RecyclerView mRecyclerView;
        private boolean mStarted;

        void QQOOOOO(int v, int v1) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
        }

        protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, State arg3, Action arg4);

        protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, State arg2, Action arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, LayoutManager recyclerView$LayoutManager0) {
        }

        public View ba(int v) {
        }

        public PointF bb(int v) {
        }

        public void bt(int v) {
        }

        public void bu(int v) {
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View view0) {
        }

        public LayoutManager getLayoutManager() {
        }

        public boolean isRunning() {
        }

        public boolean oN() {
        }

        public int oO() {
        }

        protected void onChildAttachedToWindow(View view0) {
        }

        protected abstract void onStart();

        protected abstract void onStop();

        protected final void stop() {
        }
    }

    public static class State {
        int aAz;
        int aGZ;
        int aHA;
        static final int aHj;
        static final int aHk;
        static final int aHl;
        private SparseArray aHm;
        int aHn;
        int aHo;
        int aHp;
        boolean aHq;
        boolean aHr;
        boolean aHs;
        boolean aHt;
        boolean aHu;
        boolean aHv;
        int aHw;
        long aHx;
        int aHy;
        int aHz;

        public State() {
            this.aGZ = -1;
            this.aHn = 0;
            this.aHo = 0;
            this.aHp = 1;
            this.aAz = 0;
            this.aHq = false;
            this.aHr = false;
            this.aHs = false;
            this.aHt = false;
            this.aHu = false;
            this.aHv = false;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0) {
        }

        void bx(int v) {
        }

        public Object get(int v) {
        }

        public int getItemCount() {
        }

        State oS() {
            this.aGZ = -1;
            SparseArray sparseArray0 = this.aHm;
            if(sparseArray0 != null) {
                sparseArray0.clear();
            }
            this.aAz = 0;
            this.aHq = false;
            this.aHt = false;
            return this;
        }

        public boolean oT() {
        }

        public boolean oU() {
        }

        public boolean oV() {
        }

        public boolean oW() {
        }

        public int oX() {
        }

        public boolean oY() {
        }

        public boolean oZ() {
            return this.aHq;
        }

        public int pa() {
        }

        public int pb() {
        }

        public void put(int v, Object object0) {
        }

        public void remove(int v) {
        }

        @Override
        public String toString() {
        }
    }

    public static abstract class ViewCacheExtension {
        public abstract View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Recycler arg1, int arg2, int arg3);
    }

    class ViewFlinger implements Runnable {
        final RecyclerView aGd;
        private int aHB;
        private int aHC;
        private boolean aHD;
        private boolean aHE;
        OverScroller acg;
        Interpolator mInterpolator;

        ViewFlinger(RecyclerView recyclerView0) {
        }

        private float Kkkkkkkkkkkkkkkk(float f) {
        }

        public void QQOOOO(int v, int v1) {
        }

        private int Wwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        public void Wwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Interpolator interpolator0) {
        }

        private void pc() {
        }

        private void pd() {
        }

        void pe() {
        }

        @Override
        public void run() {
            int v10;
            int v7;
            int v6;
            int v5;
            int v4;
            if(this.aGd.mLayout == null) {
                this.stop();
                return;
            }
            this.pc();
            this.aGd.consumePendingUpdateOperations();
            OverScroller overScroller0 = this.acg;
            SmoothScroller recyclerView$SmoothScroller0 = this.aGd.mLayout.aGu;
            if(overScroller0.computeScrollOffset()) {
                int[] arr_v = this.aGd.mScrollConsumed;
                int v = overScroller0.getCurrX();
                int v1 = overScroller0.getCurrY();
                int v2 = v - this.aHB;
                int v3 = v1 - this.aHC;
                this.aHB = v;
                this.aHC = v1;
                if(this.aGd.dispatchNestedPreScroll(v2, v3, arr_v, null, 1)) {
                    v2 -= arr_v[0];
                    v3 -= arr_v[1];
                }
                if(this.aGd.mAdapter == null) {
                    v4 = 0;
                    v5 = 0;
                    v6 = 0;
                    v7 = 0;
                }
                else {
                    this.aGd.scrollStep(v2, v3, this.aGd.mScrollStepConsumed);
                    v4 = this.aGd.mScrollStepConsumed[0];
                    v5 = this.aGd.mScrollStepConsumed[1];
                    v6 = v2 - v4;
                    v7 = v3 - v5;
                    if(recyclerView$SmoothScroller0 != null && !recyclerView$SmoothScroller0.oN() && (recyclerView$SmoothScroller0.isRunning())) {
                        int v8 = this.aGd.mState.getItemCount();
                        if(v8 == 0) {
                            recyclerView$SmoothScroller0.stop();
                        }
                        else {
                            if(recyclerView$SmoothScroller0.oO() >= v8) {
                                recyclerView$SmoothScroller0.bt(v8 - 1);
                            }
                            recyclerView$SmoothScroller0.QQOOOOO(v2 - v6, v3 - v7);
                        }
                    }
                }
                if(!this.aGd.mItemDecorations.isEmpty()) {
                    this.aGd.invalidate();
                }
                if(this.aGd.getOverScrollMode() != 2) {
                    this.aGd.considerReleasingGlowsOnScroll(v2, v3);
                }
                if(!this.aGd.dispatchNestedScroll(v4, v5, v6, v7, null, 1) && (v6 != 0 || v7 != 0)) {
                    int v9 = (int)overScroller0.getCurrVelocity();
                    if(v6 == v) {
                        v10 = 0;
                    }
                    else if(v6 < 0) {
                        v10 = -v9;
                    }
                    else if(v6 > 0) {
                        v10 = v9;
                    }
                    else {
                        v10 = 0;
                    }
                    if(v7 == v1) {
                        v9 = 0;
                    }
                    else if(v7 < 0) {
                        v9 = -v9;
                    }
                    else if(v7 <= 0) {
                        v9 = 0;
                    }
                    if(this.aGd.getOverScrollMode() != 2) {
                        this.aGd.absorbGlows(v10, v9);
                    }
                    if((v10 != 0 || v6 == v || overScroller0.getFinalX() == 0) && (v9 != 0 || v7 == v1 || overScroller0.getFinalY() == 0)) {
                        overScroller0.abortAnimation();
                    }
                }
                if(v4 != 0 || v5 != 0) {
                    this.aGd.dispatchOnScrolled(v4, v5);
                }
                if(!RecyclerView.access$200(this.aGd)) {
                    this.aGd.invalidate();
                }
                int v11 = v3 == 0 || !this.aGd.mLayout.nD() || v5 != v3 ? 0 : 1;
                int v12 = v2 == 0 && v3 == 0 || v2 != 0 && (this.aGd.mLayout.nC()) && v4 == v2 || v11 != 0 ? 1 : 0;
                if(!overScroller0.isFinished() && (v12 != 0 || (this.aGd.hasNestedScrollingParent(1)))) {
                    this.pe();
                    if(this.aGd.mGapWorker != null) {
                        this.aGd.mGapWorker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aGd, v2, v3);
                    }
                }
                else {
                    this.aGd.setScrollState(0);
                    if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        this.aGd.mPrefetchRegistry.ni();
                    }
                    this.aGd.stopNestedScroll(1);
                }
            }
            if(recyclerView$SmoothScroller0 != null) {
                if(recyclerView$SmoothScroller0.oN()) {
                    recyclerView$SmoothScroller0.QQOOOOO(0, 0);
                }
                if(!this.aHE) {
                    recyclerView$SmoothScroller0.stop();
                }
            }
            this.pd();
        }

        public void smoothScrollBy(int v, int v1) {
        }

        public void smoothScrollBy(int v, int v1, Interpolator interpolator0) {
        }

        public void stop() {
        }
    }

    public static abstract class ViewHolder {
        static final int FLAG_ADAPTER_FULLUPDATE;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST;
        static final int FLAG_BOUND;
        static final int FLAG_IGNORE;
        static final int FLAG_INVALID;
        static final int FLAG_MOVED;
        static final int FLAG_NOT_RECYCLABLE;
        static final int FLAG_REMOVED;
        static final int FLAG_RETURNED_FROM_SCRAP;
        static final int FLAG_SET_A11Y_ITEM_DELEGATE;
        static final int FLAG_TMP_DETACHED;
        static final int FLAG_UPDATE;
        private static final List FULLUPDATE_PAYLOADS;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET;
        public final View itemView;
        int mFlags;
        boolean mInChangeScrap;
        private int mIsRecyclableCount;
        long mItemId;
        int mItemViewType;
        WeakReference mNestedRecyclerView;
        int mOldPosition;
        RecyclerView mOwnerRecyclerView;
        List mPayloads;
        int mPendingAccessibilityState;
        int mPosition;
        int mPreLayoutPosition;
        Recycler mScrapContainer;
        ViewHolder mShadowedHolder;
        ViewHolder mShadowingHolder;
        List mUnmodifiedPayloads;
        private int mWasImportantForAccessibilityBeforeHidden;

        static {
        }

        public ViewHolder(View view0) {
        }

        void addChangePayload(Object object0) {
        }

        void addFlags(int v) {
            this.mFlags |= v;
        }

        void clearOldPosition() {
        }

        void clearPayload() {
        }

        void clearReturnedFromScrapFlag() {
        }

        void clearTmpDetachFlag() {
        }

        private void createPayloadsIfNeeded() {
        }

        boolean doesTransientStatePreventRecycling() {
        }

        void flagRemovedAndOffsetPosition(int v, int v1, boolean z) {
        }

        public final int getAdapterPosition() {
        }

        public final long getItemId() {
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
        }

        public final int getOldPosition() {
        }

        public final int getPosition() {
        }

        List getUnmodifiedPayloads() {
        }

        boolean hasAnyOfTheFlags(int v) {
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 0x200) != 0 || (this.isInvalid());
        }

        boolean isBound() {
        }

        boolean isInvalid() {
        }

        public final boolean isRecyclable() {
        }

        boolean isRemoved() {
        }

        boolean isScrap() {
        }

        boolean isTmpDetached() {
            return (this.mFlags & 0x100) != 0;
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        boolean needsUpdate() {
        }

        void offsetPosition(int v, boolean z) {
        }

        void onEnteredHiddenState(RecyclerView recyclerView0) {
        }

        void onLeftHiddenState(RecyclerView recyclerView0) {
        }

        void resetInternal() {
        }

        void saveOldPosition() {
        }

        void setFlags(int v, int v1) {
        }

        public final void setIsRecyclable(boolean z) {
            this.mIsRecyclableCount = z ? this.mIsRecyclableCount - 1 : this.mIsRecyclableCount + 1;
            int v = this.mIsRecyclableCount;
            if(v < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if(!z && v == 1) {
                this.mFlags |= 16;
                return;
            }
            if((z) && this.mIsRecyclableCount == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(Recycler recyclerView$Recycler0, boolean z) {
        }

        boolean shouldBeKeptAsChild() {
        }

        boolean shouldIgnore() {
        }

        void stopIgnoring() {
        }

        @Override
        public String toString() {
        }

        void unScrap() {
        }

        boolean wasReturnedFromScrap() {
        }
    }

    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
    static final boolean ALLOW_THREAD_GAP_WORK;
    private static final int[] CLIP_TO_PADDING_ATTR;
    static final boolean DEBUG;
    static final int DEFAULT_ORIENTATION;
    static final boolean DISPATCH_TEMP_DETACH;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST;
    static final long FOREVER_NS;
    public static final int HORIZONTAL;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD;
    private static final int INVALID_POINTER;
    public static final int INVALID_TYPE;
    private static final Class[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION;
    private static final int[] NESTED_SCROLLING_ATTRS;
    public static final long NO_ID;
    public static final int NO_POSITION;
    static final boolean POST_UPDATES_ON_ANIMATION;
    public static final int SCROLL_STATE_DRAGGING;
    public static final int SCROLL_STATE_IDLE;
    public static final int SCROLL_STATE_SETTLING;
    static final String TAG;
    public static final int TOUCH_SLOP_DEFAULT;
    public static final int TOUCH_SLOP_PAGING;
    static final String TRACE_BIND_VIEW_TAG;
    static final String TRACE_CREATE_VIEW_TAG;
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG;
    static final String TRACE_NESTED_PREFETCH_TAG;
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG;
    private static final String TRACE_ON_LAYOUT_TAG;
    static final String TRACE_PREFETCH_TAG;
    static final String TRACE_SCROLL_TAG;
    static final boolean VERBOSE_TRACING;
    public static final int VERTICAL;
    RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    private OnItemTouchListener mActiveOnItemTouchListener;
    Adapter mAdapter;
    AdapterHelper mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private ChildDrawingOrderCallback mChildDrawingOrderCallback;
    ChildHelper mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private EdgeEffectFactory mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    GapWorker mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    boolean mIsAttached;
    ItemAnimator mItemAnimator;
    private ItemAnimatorListener mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastTouchX;
    private int mLastTouchY;
    LayoutManager mLayout;
    boolean mLayoutFrozen;
    private int mLayoutOrScrollCounter;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final RecyclerViewDataObserver mObserver;
    private List mOnChildAttachStateListeners;
    private OnFlingListener mOnFlingListener;
    private final ArrayList mOnItemTouchListeners;
    final List mPendingAccessibilityImportanceChange;
    private SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    LayoutPrefetchRegistryImpl mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final Recycler mRecycler;
    RecyclerListener mRecyclerListener;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    final int[] mScrollConsumed;
    private OnScrollListener mScrollListener;
    private List mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    final int[] mScrollStepConsumed;
    private NestedScrollingChildHelper mScrollingChildHelper;
    final State mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final ViewFlinger mViewFlinger;
    private final ProcessCallback mViewInfoProcessCallback;
    final ViewInfoStore mViewInfoStore;
    static final Interpolator sQuinticInterpolator;

    static {
    }

    public RecyclerView(Context context0) {
    }

    public RecyclerView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public RecyclerView(Context context0, AttributeSet attributeSet0, int v) {
    }

    void absorbGlows(int v, int v1) {
    }

    static void access$000(RecyclerView recyclerView0, View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    static void access$100(RecyclerView recyclerView0, int v) {
    }

    static boolean access$200(RecyclerView recyclerView0) {
    }

    static void access$300(RecyclerView recyclerView0, int v, int v1) {
    }

    private void addAnimatingView(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
    }

    public void addItemDecoration(ItemDecoration recyclerView$ItemDecoration0) {
        this.addItemDecoration(recyclerView$ItemDecoration0, -1);
    }

    public void addItemDecoration(ItemDecoration recyclerView$ItemDecoration0, int v) {
    }

    public void addOnChildAttachStateChangeListener(OnChildAttachStateChangeListener recyclerView$OnChildAttachStateChangeListener0) {
    }

    public void addOnItemTouchListener(OnItemTouchListener recyclerView$OnItemTouchListener0) {
    }

    public void addOnScrollListener(OnScrollListener recyclerView$OnScrollListener0) {
    }

    void animateAppearance(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1) {
    }

    private void animateChange(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1, boolean z, boolean z1) {
        recyclerView$ViewHolder0.setIsRecyclable(false);
        if(z) {
            this.addAnimatingView(recyclerView$ViewHolder0);
        }
        if(recyclerView$ViewHolder0 != recyclerView$ViewHolder1) {
            if(z1) {
                this.addAnimatingView(recyclerView$ViewHolder1);
            }
            recyclerView$ViewHolder0.mShadowedHolder = recyclerView$ViewHolder1;
            this.addAnimatingView(recyclerView$ViewHolder0);
            this.mRecycler.Wwwwwwwwwww(recyclerView$ViewHolder0);
            recyclerView$ViewHolder1.setIsRecyclable(false);
            recyclerView$ViewHolder1.mShadowingHolder = recyclerView$ViewHolder0;
        }
        if(this.mItemAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, recyclerView$ViewHolder1, recyclerView$ItemAnimator$ItemHolderInfo0, recyclerView$ItemAnimator$ItemHolderInfo1)) {
            this.postAnimationRunner();
        }
    }

    void animateDisappearance(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1) {
    }

    void assertInLayoutOrScroll(String s) {
    }

    void assertNotInLayoutOrScroll(String s) {
    }

    boolean canReuseUpdatedViewHolder(ViewHolder recyclerView$ViewHolder0) {
        return this.mItemAnimator == null || (this.mItemAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, recyclerView$ViewHolder0.getUnmodifiedPayloads()));
    }

    private void cancelTouch() {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    static void clearNestedRecyclerViewIfNotNested(ViewHolder recyclerView$ViewHolder0) {
    }

    void clearOldPositions() {
    }

    public void clearOnChildAttachStateChangeListeners() {
    }

    public void clearOnScrollListeners() {
        List list0 = this.mScrollListeners;
        if(list0 != null) {
            list0.clear();
        }
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollExtent() {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager recyclerView$LayoutManager0 = this.mLayout;
        if(recyclerView$LayoutManager0 == null) {
            return 0;
        }
        return recyclerView$LayoutManager0.nC() ? this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mState) : 0;
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollRange() {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollExtent() {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollOffset() {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollRange() {
    }

    void considerReleasingGlowsOnScroll(int v, int v1) {
    }

    void consumePendingUpdateOperations() {
    }

    private void createLayoutManager(Context context0, String s, AttributeSet attributeSet0, int v, int v1) {
        Constructor constructor0;
        Class class0;
        if(s != null) {
            String s1 = s.trim();
            if(!s1.isEmpty()) {
                String s2 = this.getFullClassName(context0, s1);
                try {
                    class0 = (this.isInEditMode() ? this.getClass().getClassLoader() : context0.getClassLoader()).loadClass(s2).asSubclass(LayoutManager.class);
                }
                catch(ClassNotFoundException classNotFoundException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Unable to find LayoutManager " + s2, classNotFoundException0);
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, invocationTargetException0);
                }
                catch(InstantiationException instantiationException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, instantiationException0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Cannot access non-public constructor " + s2, illegalAccessException0);
                }
                catch(ClassCastException classCastException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Class is not a LayoutManager " + s2, classCastException0);
                }
                Object[] arr_object = null;
                try {
                    constructor0 = class0.getConstructor(RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    goto label_14;
                }
                catch(NoSuchMethodException noSuchMethodException0) {
                }
                catch(ClassNotFoundException classNotFoundException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Unable to find LayoutManager " + s2, classNotFoundException0);
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, invocationTargetException0);
                }
                catch(InstantiationException instantiationException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, instantiationException0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Cannot access non-public constructor " + s2, illegalAccessException0);
                }
                catch(ClassCastException classCastException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Class is not a LayoutManager " + s2, classCastException0);
                }
                try {
                    try {
                        constructor0 = class0.getConstructor();
                        goto label_16;
                    }
                    catch(NoSuchMethodException noSuchMethodException1) {
                    }
                    noSuchMethodException1.initCause(noSuchMethodException0);
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Error creating LayoutManager " + s2, noSuchMethodException1);
                label_14:
                    arr_object = new Object[]{context0, attributeSet0, v, v1};
                label_16:
                    constructor0.setAccessible(true);
                    this.setLayoutManager(((LayoutManager)constructor0.newInstance(arr_object)));
                    return;
                }
                catch(ClassNotFoundException classNotFoundException0) {
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, invocationTargetException0);
                }
                catch(InstantiationException instantiationException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s2, instantiationException0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Cannot access non-public constructor " + s2, illegalAccessException0);
                }
                catch(ClassCastException classCastException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Class is not a LayoutManager " + s2, classCastException0);
                }
                throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Unable to find LayoutManager " + s2, classNotFoundException0);
            }
        }
    }

    void defaultOnMeasure(int v, int v1) {
    }

    private boolean didChildRangeChange(int v, int v1) {
    }

    void dispatchChildAttached(View view0) {
        ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(view0);
        Adapter recyclerView$Adapter0 = this.mAdapter;
        if(recyclerView$Adapter0 != null && recyclerView$ViewHolder0 != null) {
            recyclerView$Adapter0.onViewAttachedToWindow(recyclerView$ViewHolder0);
        }
        List list0 = this.mOnChildAttachStateListeners;
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                ((OnChildAttachStateChangeListener)this.mOnChildAttachStateListeners.get(v)).Lllll(view0);
            }
        }
    }

    void dispatchChildDetached(View view0) {
    }

    private void dispatchContentChangedIfNecessary() {
    }

    void dispatchLayout() {
    }

    private void dispatchLayoutStep1() {
    }

    private void dispatchLayoutStep2() {
    }

    private void dispatchLayoutStep3() {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f1) {
        return this.getScrollingChildHelper().dispatchNestedPreFling(f, f1);
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4) {
    }

    private boolean dispatchOnItemTouch(MotionEvent motionEvent0) {
    }

    private boolean dispatchOnItemTouchIntercept(MotionEvent motionEvent0) {
    }

    void dispatchOnScrollStateChanged(int v) {
    }

    void dispatchOnScrolled(int v, int v1) {
    }

    void dispatchPendingImportantForAccessibilityChanges() {
        for(int v = this.mPendingAccessibilityImportanceChange.size() - 1; v >= 0; --v) {
            ViewHolder recyclerView$ViewHolder0 = (ViewHolder)this.mPendingAccessibilityImportanceChange.get(v);
            if(recyclerView$ViewHolder0.itemView.getParent() == this && !recyclerView$ViewHolder0.shouldIgnore()) {
                int v1 = recyclerView$ViewHolder0.mPendingAccessibilityState;
                if(v1 != -1) {
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, v1);
                    recyclerView$ViewHolder0.mPendingAccessibilityState = -1;
                }
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override  // android.view.ViewGroup
    protected void dispatchRestoreInstanceState(SparseArray sparseArray0) {
        this.dispatchThawSelfOnly(sparseArray0);
    }

    @Override  // android.view.ViewGroup
    protected void dispatchSaveInstanceState(SparseArray sparseArray0) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    public boolean drawChild(Canvas canvas0, View view0, long v) {
    }

    void ensureBottomGlow() {
    }

    void ensureLeftGlow() {
    }

    void ensureRightGlow() {
        if(this.mRightGlow != null) {
            return;
        }
        this.mRightGlow = this.mEdgeEffectFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 2);
        if(this.mClipToPadding) {
            this.mRightGlow.setSize(this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom(), this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight());
            return;
        }
        this.mRightGlow.setSize(this.getMeasuredHeight(), this.getMeasuredWidth());
    }

    void ensureTopGlow() {
    }

    String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + this.getContext();
    }

    final void fillRemainingScrollValues(State recyclerView$State0) {
    }

    public View findChildViewUnder(float f, float f1) {
    }

    public View findContainingItemView(View view0) {
    }

    public ViewHolder findContainingViewHolder(View view0) {
    }

    private void findMinMaxChildLayoutPositions(int[] arr_v) {
    }

    static RecyclerView findNestedRecyclerView(View view0) {
    }

    private View findNextViewToFocus() {
        int v = this.mState.aHw == -1 ? 0 : this.mState.aHw;
        int v1 = this.mState.getItemCount();
        for(int v2 = v; v2 < v1; ++v2) {
            ViewHolder recyclerView$ViewHolder0 = this.findViewHolderForAdapterPosition(v2);
            if(recyclerView$ViewHolder0 == null) {
                break;
            }
            if(recyclerView$ViewHolder0.itemView.hasFocusable()) {
                return recyclerView$ViewHolder0.itemView;
            }
        }
        for(int v3 = Math.min(v1, v) - 1; v3 >= 0; --v3) {
            ViewHolder recyclerView$ViewHolder1 = this.findViewHolderForAdapterPosition(v3);
            if(recyclerView$ViewHolder1 == null) {
                return null;
            }
            if(recyclerView$ViewHolder1.itemView.hasFocusable()) {
                return recyclerView$ViewHolder1.itemView;
            }
        }
        return null;
    }

    public ViewHolder findViewHolderForAdapterPosition(int v) {
        ViewHolder recyclerView$ViewHolder0 = null;
        if(this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int v1 = this.mChildHelper.mO();
        int v2 = 0;
        while(v2 < v1) {
            ViewHolder recyclerView$ViewHolder1 = RecyclerView.getChildViewHolderInt(this.mChildHelper.aO(v2));
            if(recyclerView$ViewHolder1 != null && !recyclerView$ViewHolder1.isRemoved() && this.getAdapterPositionFor(recyclerView$ViewHolder1) == v) {
                if(this.mChildHelper.Lllllllllll(recyclerView$ViewHolder1.itemView)) {
                    recyclerView$ViewHolder0 = recyclerView$ViewHolder1;
                    goto label_12;
                }
                return recyclerView$ViewHolder1;
            }
        label_12:
            ++v2;
        }
        return recyclerView$ViewHolder0;
    }

    public ViewHolder findViewHolderForItemId(long v) {
    }

    public ViewHolder findViewHolderForLayoutPosition(int v) {
    }

    public ViewHolder findViewHolderForPosition(int v) {
    }

    ViewHolder findViewHolderForPosition(int v, boolean z) {
    }

    public boolean fling(int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    public View focusSearch(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public Adapter getAdapter() {
    }

    int getAdapterPositionFor(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // android.view.View
    public int getBaseline() {
    }

    long getChangedHolderKey(ViewHolder recyclerView$ViewHolder0) {
    }

    public int getChildAdapterPosition(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected int getChildDrawingOrder(int v, int v1) {
        return this.mChildDrawingOrderCallback == null ? super.getChildDrawingOrder(v, v1) : this.mChildDrawingOrderCallback.O00(v, v1);
    }

    public long getChildItemId(View view0) {
        if(this.mAdapter != null && (this.mAdapter.hasStableIds())) {
            ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(view0);
            return recyclerView$ViewHolder0 == null ? -1L : recyclerView$ViewHolder0.getItemId();
        }
        return -1L;
    }

    public int getChildLayoutPosition(View view0) {
    }

    public int getChildPosition(View view0) {
    }

    public ViewHolder getChildViewHolder(View view0) {
    }

    static ViewHolder getChildViewHolderInt(View view0) {
    }

    @Override  // android.view.ViewGroup
    public boolean getClipToPadding() {
    }

    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view0, Rect rect0) {
    }

    static void getDecoratedBoundsWithMarginsInt(View view0, Rect rect0) {
    }

    private int getDeepestFocusedViewWithId(View view0) {
        int v = view0.getId();
        while(!view0.isFocused() && ((view0 instanceof ViewGroup)) && (view0.hasFocus())) {
            view0 = ((ViewGroup)view0).getFocusedChild();
            if(view0.getId() == -1) {
                continue;
            }
            v = view0.getId();
        }
        return v;
    }

    public EdgeEffectFactory getEdgeEffectFactory() {
    }

    private String getFullClassName(Context context0, String s) {
        if(s.charAt(0) == 46) {
            return "com.dji.industry.pilot" + s;
        }
        return s.contains(".") ? s : RecyclerView.class.getPackage().getName() + '.' + s;
    }

    public ItemAnimator getItemAnimator() {
    }

    Rect getItemDecorInsetsForChild(View view0) {
    }

    public ItemDecoration getItemDecorationAt(int v) {
    }

    public int getItemDecorationCount() {
    }

    public LayoutManager getLayoutManager() {
    }

    public int getMaxFlingVelocity() {
    }

    public int getMinFlingVelocity() {
    }

    long getNanoTime() {
    }

    public OnFlingListener getOnFlingListener() {
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public RecycledViewPool getRecycledViewPool() {
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
    }

    private void handleMissingPreInfoForChangeError(long v, ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.getScrollingChildHelper().hasNestedScrollingParent();
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int v) {
    }

    public boolean hasPendingAdapterUpdates() {
    }

    private boolean hasUpdatedView() {
    }

    void initAdapterManager() {

        class androidx.recyclerview.widget.RecyclerView.6 implements androidx.recyclerview.widget.AdapterHelper.Callback {
            final RecyclerView aGd;

            androidx.recyclerview.widget.RecyclerView.6(RecyclerView recyclerView0) {
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void IIl(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void IIll(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void IIlll(int v, int v1) {
                this.aGd.offsetPositionRecordsForRemove(v, v1, true);
                this.aGd.mItemsAddedOrRemoved = true;
                this.aGd.mState.aHo += v1;
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void O0000000000(int v, int v1) {
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
                switch(adapterHelper$UpdateOp0.cmd) {
                    case 1: {
                        this.aGd.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aGd, adapterHelper$UpdateOp0.aAd, adapterHelper$UpdateOp0.aAe);
                        return;
                    }
                    case 2: {
                        this.aGd.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aGd, adapterHelper$UpdateOp0.aAd, adapterHelper$UpdateOp0.aAe);
                        return;
                    }
                    case 4: {
                        this.aGd.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aGd, adapterHelper$UpdateOp0.aAd, adapterHelper$UpdateOp0.aAe, adapterHelper$UpdateOp0.payload);
                        return;
                    }
                    case 8: {
                        this.aGd.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aGd, adapterHelper$UpdateOp0.aAd, adapterHelper$UpdateOp0.aAe, 1);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
                this.aGd.viewRangeUpdate(v, v1, object0);
                this.aGd.mItemsChanged = true;
            }

            @Override  // androidx.recyclerview.widget.AdapterHelper$Callback
            public ViewHolder aE(int v) {
            }
        }

    }

    private void initAutofill() {
    }

    private void initChildrenHelper() {

        class androidx.recyclerview.widget.RecyclerView.5 implements androidx.recyclerview.widget.ChildHelper.Callback {
            final RecyclerView aGd;

            androidx.recyclerview.widget.RecyclerView.5(RecyclerView recyclerView0) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void Llllll(View view0) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void Lllllll(View view0) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void addView(View view0, int v) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void attachViewToParent(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void detachViewFromParent(int v) {
                View view0 = this.getChildAt(v);
                if(view0 != null) {
                    ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(view0);
                    if(recyclerView$ViewHolder0 != null) {
                        if((recyclerView$ViewHolder0.isTmpDetached()) && !recyclerView$ViewHolder0.shouldIgnore()) {
                            throw new IllegalArgumentException("called detach on an already detached child " + recyclerView$ViewHolder0 + this.aGd.exceptionLabel());
                        }
                        recyclerView$ViewHolder0.addFlags(0x100);
                    }
                }
                RecyclerView.access$100(this.aGd, v);
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public View getChildAt(int v) {
                return this.aGd.getChildAt(v);
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public int getChildCount() {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public ViewHolder getChildViewHolder(View view0) {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public int indexOfChild(View view0) {
                return this.aGd.indexOfChild(view0);
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void removeAllViews() {
            }

            @Override  // androidx.recyclerview.widget.ChildHelper$Callback
            public void removeViewAt(int v) {
            }
        }

    }

    void initFastScroller(StateListDrawable stateListDrawable0, Drawable drawable0, StateListDrawable stateListDrawable1, Drawable drawable1) {
    }

    void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if(this.mItemDecorations.size() == 0) {
            return;
        }
        LayoutManager recyclerView$LayoutManager0 = this.mLayout;
        if(recyclerView$LayoutManager0 != null) {
            recyclerView$LayoutManager0.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        this.markItemDecorInsetsDirty();
        this.requestLayout();
    }

    boolean isAccessibilityEnabled() {
    }

    public boolean isAnimating() {
    }

    @Override  // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
    }

    public boolean isLayoutFrozen() {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
    }

    private boolean isPreferredNextFocus(View view0, View view1, int v) {
    }

    void jumpToPositionForSmoothScroller(int v) {
    }

    void markItemDecorInsetsDirty() {
    }

    void markKnownViewsInvalid() {
        int v = this.mChildHelper.mO();
        for(int v1 = 0; v1 < v; ++v1) {
            ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(this.mChildHelper.aO(v1));
            if(recyclerView$ViewHolder0 != null && !recyclerView$ViewHolder0.shouldIgnore()) {
                recyclerView$ViewHolder0.addFlags(6);
            }
        }
        this.markItemDecorInsetsDirty();
        this.mRecycler.markKnownViewsInvalid();
    }

    public void offsetChildrenHorizontal(int v) {
    }

    public void offsetChildrenVertical(int v) {
    }

    void offsetPositionRecordsForInsert(int v, int v1) {
        int v2 = this.mChildHelper.mO();
        for(int v3 = 0; v3 < v2; ++v3) {
            ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(this.mChildHelper.aO(v3));
            if(recyclerView$ViewHolder0 != null && !recyclerView$ViewHolder0.shouldIgnore() && recyclerView$ViewHolder0.mPosition >= v) {
                recyclerView$ViewHolder0.offsetPosition(v1, false);
                this.mState.aHq = true;
            }
        }
        this.mRecycler.offsetPositionRecordsForInsert(v, v1);
        this.requestLayout();
    }

    void offsetPositionRecordsForMove(int v, int v1) {
    }

    void offsetPositionRecordsForRemove(int v, int v1, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    public void onChildAttachedToWindow(View view0) {
    }

    public void onChildDetachedFromWindow(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    void onEnterLayoutOrScroll() {
    }

    void onExitLayoutOrScroll() {
    }

    void onExitLayoutOrScroll(boolean z) {
    }

    @Override  // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    private void onPointerUp(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int v, Rect rect0) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        this.mPendingSavedState = (SavedState)parcelable0;
        super.onRestoreInstanceState(this.mPendingSavedState.getSuperState());
        if(this.mLayout != null && this.mPendingSavedState.aGY != null) {
            this.mLayout.onRestoreInstanceState(this.mPendingSavedState.aGY);
        }
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    public void onScrollStateChanged(int v) {
    }

    public void onScrolled(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    void postAnimationRunner() {
    }

    private boolean predictiveItemAnimationsEnabled() {
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
    }

    void processDataSetCompletelyChanged(boolean z) {
    }

    private void pullGlows(float f, float f1, float f2, float f3) {
    }

    void recordAnimationInfoIfBouncedHiddenView(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0) {
    }

    private void recoverFocusFromState() {
    }

    private void releaseGlows() {
    }

    void removeAndRecycleViews() {
    }

    boolean removeAnimatingView(View view0) {
        this.startInterceptRequestLayout();
        int v = this.mChildHelper.Llllllll(view0);
        if(v) {
            ViewHolder recyclerView$ViewHolder0 = RecyclerView.getChildViewHolderInt(view0);
            this.mRecycler.Wwwwwwwwwww(recyclerView$ViewHolder0);
            this.mRecycler.Wwwwwwwwwwww(recyclerView$ViewHolder0);
        }
        this.stopInterceptRequestLayout(((boolean)(v ^ 1)));
        return v != 0;
    }

    @Override  // android.view.ViewGroup
    protected void removeDetachedView(View view0, boolean z) {
    }

    public void removeItemDecoration(ItemDecoration recyclerView$ItemDecoration0) {
    }

    public void removeItemDecorationAt(int v) {
    }

    public void removeOnChildAttachStateChangeListener(OnChildAttachStateChangeListener recyclerView$OnChildAttachStateChangeListener0) {
    }

    public void removeOnItemTouchListener(OnItemTouchListener recyclerView$OnItemTouchListener0) {
    }

    public void removeOnScrollListener(OnScrollListener recyclerView$OnScrollListener0) {
    }

    void repositionShadowingViews() {
    }

    @Override  // android.view.ViewGroup
    public void requestChildFocus(View view0, View view1) {
        if(!this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.mState, view0, view1) && view1 != null) {
            this.requestChildOnScreen(view0, view1);
        }
        super.requestChildFocus(view0, view1);
    }

    private void requestChildOnScreen(View view0, View view1) {
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if(this.mInterceptRequestLayoutDepth == 0 && !this.mLayoutFrozen) {
            super.requestLayout();
            return;
        }
        this.mLayoutWasDefered = true;
    }

    private void resetFocusInfo() {
    }

    private void resetTouch() {
        VelocityTracker velocityTracker0 = this.mVelocityTracker;
        if(velocityTracker0 != null) {
            velocityTracker0.clear();
        }
        this.stopNestedScroll(0);
        this.releaseGlows();
    }

    private void saveFocusInfo() {
    }

    void saveOldPositions() {
    }

    @Override  // android.view.View
    public void scrollBy(int v, int v1) {
        LayoutManager recyclerView$LayoutManager0 = this.mLayout;
        if(recyclerView$LayoutManager0 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(this.mLayoutFrozen) {
            return;
        }
        boolean z = recyclerView$LayoutManager0.nC();
        boolean z1 = this.mLayout.nD();
        if((z) || (z1)) {
            if(!z) {
                v = 0;
            }
            if(!z1) {
                v1 = 0;
            }
            this.scrollByInternal(v, v1, null);
        }
    }

    boolean scrollByInternal(int v, int v1, MotionEvent motionEvent0) {
        int v7;
        int v6;
        int v5;
        int v4;
        this.consumePendingUpdateOperations();
        if(this.mAdapter == null) {
            v4 = 0;
            v6 = 0;
            v7 = 0;
            v5 = 0;
        }
        else {
            this.scrollStep(v, v1, this.mScrollStepConsumed);
            int v2 = this.mScrollStepConsumed[0];
            int v3 = v1 - this.mScrollStepConsumed[1];
            v4 = this.mScrollStepConsumed[1];
            v5 = v2;
            v6 = v - v2;
            v7 = v3;
        }
        if(!this.mItemDecorations.isEmpty()) {
            this.invalidate();
        }
        if(this.dispatchNestedScroll(v5, v4, v6, v7, this.mScrollOffset, 0)) {
            int[] arr_v = this.mScrollOffset;
            this.mLastTouchX -= arr_v[0];
            this.mLastTouchY -= arr_v[1];
            if(motionEvent0 != null) {
                motionEvent0.offsetLocation(((float)arr_v[0]), ((float)arr_v[1]));
            }
            this.mNestedOffsets[0] += this.mScrollOffset[0];
            this.mNestedOffsets[1] += this.mScrollOffset[1];
        }
        else if(this.getOverScrollMode() != 2) {
            if(motionEvent0 != null && !MotionEventCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, 0x2002)) {
                this.pullGlows(motionEvent0.getX(), ((float)v6), motionEvent0.getY(), ((float)v7));
            }
            this.considerReleasingGlowsOnScroll(v, v1);
        }
        if(v5 != 0 || v4 != 0) {
            this.dispatchOnScrolled(v5, v4);
        }
        if(!this.awakenScrollBars()) {
            this.invalidate();
        }
        return v5 != 0 || v4 != 0;
    }

    void scrollStep(int v, int v1, int[] arr_v) {
    }

    @Override  // android.view.View
    public void scrollTo(int v, int v1) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int v) {
    }

    @Override  // android.view.View
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent0) {
    }

    public void setAccessibilityDelegateCompat(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate0) {
    }

    public void setAdapter(Adapter recyclerView$Adapter0) {
        this.setLayoutFrozen(false);
        this.setAdapterInternal(recyclerView$Adapter0, false, true);
        this.processDataSetCompletelyChanged(false);
        this.requestLayout();
    }

    private void setAdapterInternal(Adapter recyclerView$Adapter0, boolean z, boolean z1) {
    }

    public void setChildDrawingOrderCallback(ChildDrawingOrderCallback recyclerView$ChildDrawingOrderCallback0) {
    }

    boolean setChildImportantForAccessibilityInternal(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
    }

    public void setEdgeEffectFactory(EdgeEffectFactory recyclerView$EdgeEffectFactory0) {
    }

    public void setHasFixedSize(boolean z) {
    }

    public void setItemAnimator(ItemAnimator recyclerView$ItemAnimator0) {
    }

    public void setItemViewCacheSize(int v) {
    }

    public void setLayoutFrozen(boolean z) {
        if(z != this.mLayoutFrozen) {
            this.assertNotInLayoutOrScroll("Do not setLayoutFrozen in layout or scroll");
            if(!z) {
                this.mLayoutFrozen = false;
                if((this.mLayoutWasDefered) && this.mLayout != null && this.mAdapter != null) {
                    this.requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long v = SystemClock.uptimeMillis();
            this.onTouchEvent(MotionEvent.obtain(v, v, 3, 0.0f, 0.0f, 0));
            this.mLayoutFrozen = true;
            this.mIgnoreMotionEventTillDown = true;
            this.stopScroll();
        }
    }

    public void setLayoutManager(LayoutManager recyclerView$LayoutManager0) {
        if(recyclerView$LayoutManager0 == this.mLayout) {
            return;
        }
        this.stopScroll();
        if(this.mLayout == null) {
            this.mRecycler.clear();
        }
        else {
            ItemAnimator recyclerView$ItemAnimator0 = this.mItemAnimator;
            if(recyclerView$ItemAnimator0 != null) {
                recyclerView$ItemAnimator0.mS();
            }
            this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRecycler);
            this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRecycler);
            this.mRecycler.clear();
            if(this.mIsAttached) {
                this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        }
        this.mChildHelper.mN();
        this.mLayout = recyclerView$LayoutManager0;
        if(recyclerView$LayoutManager0 != null) {
            if(recyclerView$LayoutManager0.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + recyclerView$LayoutManager0 + " is already attached to a RecyclerView:" + recyclerView$LayoutManager0.mRecyclerView.exceptionLabel());
            }
            this.mLayout.setRecyclerView(this);
            if(this.mIsAttached) {
                this.mLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }
        this.mRecycler.oH();
        this.requestLayout();
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
    }

    public void setOnFlingListener(OnFlingListener recyclerView$OnFlingListener0) {
        this.mOnFlingListener = recyclerView$OnFlingListener0;
    }

    @Deprecated
    public void setOnScrollListener(OnScrollListener recyclerView$OnScrollListener0) {
        this.mScrollListener = recyclerView$OnScrollListener0;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
    }

    public void setRecycledViewPool(RecycledViewPool recyclerView$RecycledViewPool0) {
    }

    public void setRecyclerListener(RecyclerListener recyclerView$RecyclerListener0) {
    }

    void setScrollState(int v) {
    }

    public void setScrollingTouchSlop(int v) {
    }

    public void setViewCacheExtension(ViewCacheExtension recyclerView$ViewCacheExtension0) {
    }

    boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    public void smoothScrollBy(int v, int v1) {
        this.smoothScrollBy(v, v1, null);
    }

    public void smoothScrollBy(int v, int v1, Interpolator interpolator0) {
    }

    public void smoothScrollToPosition(int v) {
    }

    void startInterceptRequestLayout() {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int v, int v1) {
    }

    void stopInterceptRequestLayout(boolean z) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.getScrollingChildHelper().stopNestedScroll();
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int v) {
    }

    public void stopScroll() {
    }

    private void stopScrollersInternal() {
    }

    public void swapAdapter(Adapter recyclerView$Adapter0, boolean z) {
    }

    void viewRangeUpdate(int v, int v1, Object object0) {
    }

    class androidx.recyclerview.widget.RecyclerView.1 implements Runnable {
        final RecyclerView aGd;

        androidx.recyclerview.widget.RecyclerView.1(RecyclerView recyclerView0) {
        }

        @Override
        public void run() {
            if((this.aGd.mFirstLayoutComplete) && !this.aGd.isLayoutRequested()) {
                if(!this.aGd.mIsAttached) {
                    this.aGd.requestLayout();
                    return;
                }
                if(this.aGd.mLayoutFrozen) {
                    this.aGd.mLayoutWasDefered = true;
                    return;
                }
                this.aGd.consumePendingUpdateOperations();
            }
        }
    }


    class androidx.recyclerview.widget.RecyclerView.2 implements Runnable {
        final RecyclerView aGd;

        androidx.recyclerview.widget.RecyclerView.2(RecyclerView recyclerView0) {
        }

        @Override
        public void run() {
        }
    }


    final class androidx.recyclerview.widget.RecyclerView.3 implements Interpolator {
        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f1 = f - 1.0f;
            return f1 * f1 * f1 * f1 * f1 + 1.0f;
        }
    }


    class androidx.recyclerview.widget.RecyclerView.4 implements ProcessCallback {
        final RecyclerView aGd;

        androidx.recyclerview.widget.RecyclerView.4(RecyclerView recyclerView0) {
        }

        @Override  // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        public void Wwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        }

        @Override  // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1) {
        }

        @Override  // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1) {
            this.aGd.animateAppearance(recyclerView$ViewHolder0, recyclerView$ItemAnimator$ItemHolderInfo0, recyclerView$ItemAnimator$ItemHolderInfo1);
        }

        @Override  // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo0, ItemHolderInfo recyclerView$ItemAnimator$ItemHolderInfo1) {
        }
    }

}

