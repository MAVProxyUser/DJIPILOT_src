package antistatic.spinnerwheel;

import android.content.Context;
import android.database.DataSetObserver;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.BaseSavedState;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import antistatic.spinnerwheel.adapters.WheelViewAdapter;
import java.util.List;

public abstract class AbstractWheel extends View {
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        int currentItem;

        static {
        }

        private SavedState(Parcel parcel0) {
        }

        SavedState(Parcel parcel0, antistatic.spinnerwheel.AbstractWheel.1 abstractWheel$10) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class antistatic.spinnerwheel.AbstractWheel.SavedState.1 implements Parcelable.Creator {
            antistatic.spinnerwheel.AbstractWheel.SavedState.1() {
                super();
            }

            public SavedState Wwwwwwwwww(Parcel parcel0) {
                return new SavedState(parcel0, null);
            }

            public SavedState[] cC(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final boolean DEF_IS_CYCLIC;
    private static final int DEF_VISIBLE_ITEMS;
    private final String LOG_TAG;
    protected WheelScroller aWB;
    protected WheelViewAdapter aWC;
    private WheelRecycler aWD;
    private List changingListeners;
    private List clickingListeners;
    private static int itemID;
    protected int mCurrentItemIdx;
    private DataSetObserver mDataObserver;
    protected int mFirstItemIdx;
    protected boolean mIsAllVisible;
    protected boolean mIsCyclic;
    protected boolean mIsScrollingPerformed;
    protected LinearLayout mItemsLayout;
    protected int mLayoutHeight;
    protected int mLayoutWidth;
    protected int mScrollingOffset;
    protected int mVisibleItems;
    private List scrollingListeners;

    static {
    }

    public AbstractWheel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelChangedListener onWheelChangedListener0) {
        this.changingListeners.remove(onWheelChangedListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelClickedListener onWheelClickedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelScrollListener onWheelScrollListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractWheel abstractWheel0, int v) {
    }

    protected abstract WheelScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollingListener arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelChangedListener onWheelChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelClickedListener onWheelClickedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWheelScrollListener onWheelScrollListener0) {
    }

    private boolean addItemView(int v, boolean z) {
        View view0 = this.getItemView(v);
        if(view0 != null) {
            if(z) {
                this.mItemsLayout.addView(view0, 0);
                return true;
            }
            this.mItemsLayout.addView(view0);
            return true;
        }
        return false;
    }

    protected abstract void createItemsLayout();

    protected abstract void doItemsLayout();

    private void doScroll(int v) {
        this.mScrollingOffset += v;
        int v1 = this.getItemDimension();
        int v2 = this.mScrollingOffset / v1;
        int v3 = this.mCurrentItemIdx - v2;
        int v4 = this.aWC.getItemsCount();
        int v5 = this.mScrollingOffset % v1;
        if(Math.abs(v5) <= v1 / 2) {
            v5 = 0;
        }
        if((this.mIsCyclic) && v4 > 0) {
            if(v5 > 0) {
                --v3;
                ++v2;
            }
            else if(v5 < 0) {
                ++v3;
                --v2;
            }
            while(v3 < 0) {
                v3 += v4;
            }
            v3 %= v4;
        }
        else if(v3 < 0) {
            v2 = this.mCurrentItemIdx;
            v3 = 0;
        }
        else if(v3 >= v4) {
            v2 = this.mCurrentItemIdx - v4 + 1;
            v3 = v4 - 1;
        }
        else if(v3 > 0 && v5 > 0) {
            --v3;
            ++v2;
        }
        else if(v3 < v4 - 1 && v5 < 0) {
            ++v3;
            --v2;
        }
        int v6 = this.mScrollingOffset;
        if(v3 == this.mCurrentItemIdx) {
            this.invalidate();
        }
        else {
            this.setCurrentItem(v3, false);
        }
        int v7 = this.getBaseDimension();
        this.mScrollingOffset = v6 - v2 * v1;
        int v8 = this.mScrollingOffset;
        if(v8 > v7) {
            this.mScrollingOffset = v8 % v7 + v7;
        }
    }

    protected abstract int getBaseDimension();

    public int getCurrentItem() {
    }

    protected abstract int getItemDimension();

    private View getItemView(int v) {
    }

    private ItemsRange getItemsRange() {
        if(this.mIsAllVisible) {
            int v = this.getBaseDimension();
            int v1 = this.getItemDimension();
            if(v1 != 0) {
                this.mVisibleItems = v / v1 + 1;
            }
        }
        int v2 = this.mCurrentItemIdx - this.mVisibleItems / 2;
        int v3 = v2 + this.mVisibleItems - (this.mVisibleItems % 2 == 0 ? 0 : 1);
        int v4 = this.mScrollingOffset;
        if(v4 != 0) {
            if(v4 > 0) {
                --v2;
            }
            else {
                ++v3;
            }
        }
        if(!this.isCyclic()) {
            if(v2 < 0) {
                v2 = 0;
            }
            WheelViewAdapter wheelViewAdapter0 = this.aWC;
            if(wheelViewAdapter0 == null) {
                return new ItemsRange(v2, 1 - v2);
            }
            if(v3 > wheelViewAdapter0.getItemsCount()) {
                v3 = this.aWC.getItemsCount();
            }
        }
        return new ItemsRange(v2, v3 - v2 + 1);
    }

    protected abstract float getMotionEventPosition(MotionEvent arg1);

    public WheelViewAdapter getViewAdapter() {
    }

    public int getVisibleItems() {
        return this.mVisibleItems;
    }

    protected void initAttributes(AttributeSet attributeSet0, int v) {
    }

    protected void initData(Context context0) {
        this.mDataObserver = new DataSetObserver() {
            final AbstractWheel aWE;

            @Override  // android.database.DataSetObserver
            public void onChanged() {
            }

            @Override  // android.database.DataSetObserver
            public void onInvalidated() {
            }
        };
        this.aWB = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ScrollingListener() {
            final AbstractWheel aWE;

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onFinished() {
            }

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onJustify() {
            }

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onScroll(int v) {
            }

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onStarted() {
            }

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onTouch() {
            }

            @Override  // antistatic.spinnerwheel.WheelScroller$ScrollingListener
            public void onTouchUp() {
            }
        });
    }

    public void invalidateItemsLayout(boolean z) {
        if(z) {
            this.aWD.clearAll();
            LinearLayout linearLayout0 = this.mItemsLayout;
            if(linearLayout0 != null) {
                linearLayout0.removeAllViews();
            }
            this.mScrollingOffset = 0;
        }
        else {
            LinearLayout linearLayout1 = this.mItemsLayout;
            if(linearLayout1 != null) {
                this.aWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearLayout1, this.mFirstItemIdx, new ItemsRange());
            }
        }
        this.invalidate();
    }

    public boolean isCyclic() {
    }

    protected boolean isValidItemIndex(int v) {
    }

    protected void notifyChangingListeners(int v, int v1) {
    }

    protected void notifyClickListenersAboutClick(int v) {
    }

    protected void notifyScrollingListenersAboutEnd() {
    }

    protected void notifyScrollingListenersAboutStart() {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {

        class antistatic.spinnerwheel.AbstractWheel.3 implements Runnable {
            final AbstractWheel aWE;

            antistatic.spinnerwheel.AbstractWheel.3(AbstractWheel abstractWheel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    protected void onScrollFinished() {
    }

    protected void onScrollStarted() {
    }

    protected void onScrollTouched() {
    }

    protected void onScrollTouchedUp() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    protected boolean rebuildItems() {
    }

    protected abstract void recreateAssets(int arg1, int arg2);

    public void scroll(int v, int v1) {
    }

    public void setAllItemsVisible(boolean z) {
    }

    public void setCurrentItem(int v) {
    }

    public void setCurrentItem(int v, boolean z) {
        if(this.aWC != null && this.aWC.getItemsCount() != 0) {
            int v1 = this.aWC.getItemsCount();
            if(v < 0 || v >= v1) {
                if(!this.mIsCyclic) {
                    return;
                }
                while(v < 0) {
                    v += v1;
                }
                v %= v1;
                goto label_8;
            }
            else {
            label_8:
                int v2 = this.mCurrentItemIdx;
                if(v != v2) {
                    if(z) {
                        int v3 = v - v2;
                        if(this.mIsCyclic) {
                            int v4 = v1 + Math.min(v, v2) - Math.max(v, this.mCurrentItemIdx);
                            if(v4 < Math.abs(v3)) {
                                v3 = v3 >= 0 ? -v4 : v4;
                            }
                        }
                        this.scroll(v3, 0);
                        return;
                    }
                    this.mScrollingOffset = 0;
                    this.mCurrentItemIdx = v;
                    this.notifyChangingListeners(v2, this.mCurrentItemIdx);
                    this.invalidate();
                }
            }
        }
    }

    public void setCyclic(boolean z) {
    }

    public void setInterpolator(Interpolator interpolator0) {
    }

    public void setViewAdapter(WheelViewAdapter wheelViewAdapter0) {
    }

    public void setVisibleItems(int v) {
    }

    public void stopScrolling() {
    }
}

