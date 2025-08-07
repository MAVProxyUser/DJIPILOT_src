package dji.thirdparty.spinnerwheel;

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
import dji.thirdparty.spinnerwheel.adapters.WheelViewAdapter;
import java.util.List;

public abstract class AbstractWheel extends View {
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        int currentItem;

        static {
        }

        private SavedState(Parcel parcel0) {
        }

        SavedState(Parcel parcel0, dji.thirdparty.spinnerwheel.AbstractWheel.1 abstractWheel$10) {
        }

        SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class dji.thirdparty.spinnerwheel.AbstractWheel.SavedState.1 implements Parcelable.Creator {
            public SavedState createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public SavedState[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final boolean DEF_IS_CYCLIC;
    private static final int DEF_VISIBLE_ITEMS;
    private final String LOG_TAG;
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
    private WheelRecycler mRecycler;
    protected WheelScroller mScroller;
    protected int mScrollingOffset;
    protected WheelViewAdapter mViewAdapter;
    protected int mVisibleItems;
    private List scrollingListeners;

    static {
    }

    public AbstractWheel(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void access$000(AbstractWheel abstractWheel0, int v) {
    }

    static String access$100(AbstractWheel abstractWheel0) {
    }

    public void addChangingListener(OnWheelChangedListener onWheelChangedListener0) {
        this.changingListeners.add(onWheelChangedListener0);
    }

    public void addClickingListener(OnWheelClickedListener onWheelClickedListener0) {
    }

    private boolean addItemView(int v, boolean z) {
    }

    public void addScrollingListener(OnWheelScrollListener onWheelScrollListener0) {
    }

    protected abstract void createItemsLayout();

    protected abstract WheelScroller createScroller(ScrollingListener arg1);

    protected abstract void doItemsLayout();

    private void doScroll(int v) {
        this.mScrollingOffset += v;
        int v1 = this.getItemDimension();
        int v2 = this.mScrollingOffset / v1;
        int v3 = this.mCurrentItemIdx - v2;
        int v4 = this.mViewAdapter.getItemsCount();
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
        if(this.mViewAdapter != null && this.mViewAdapter.getItemsCount() != 0) {
            int v1 = this.mViewAdapter.getItemsCount();
            if(!this.isValidItemIndex(v)) {
                return this.mViewAdapter.getEmptyItem(this.mRecycler.getEmptyItem(), this.mItemsLayout);
            }
            while(v < 0) {
                v += v1;
            }
            return this.mViewAdapter.getItem(v % v1, this.mRecycler.getItem(), this.mItemsLayout);
        }
        return null;
    }

    private ItemsRange getItemsRange() {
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
            @Override  // android.database.DataSetObserver
            public void onChanged() {
            }

            @Override  // android.database.DataSetObserver
            public void onInvalidated() {
                AbstractWheel.this.invalidateItemsLayout(true);
            }
        };
        this.mScroller = this.createScroller(new ScrollingListener() {
            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onFinished() {
            }

            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onJustify() {
            }

            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onScroll(int v) {
            }

            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onStarted() {
            }

            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onTouch() {
            }

            @Override  // dji.thirdparty.spinnerwheel.WheelScroller$ScrollingListener
            public void onTouchUp() {
            }
        });
    }

    public void invalidateItemsLayout(boolean z) {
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
        if(z) {
            int v4 = v2 - v;
            int v5 = v3 - v1;
            this.doItemsLayout();
            if(this.mLayoutWidth != v4 || this.mLayoutHeight != v5) {
                this.recreateAssets(this.getMeasuredWidth(), this.getMeasuredHeight());
            }
            this.mLayoutWidth = v4;
            this.mLayoutHeight = v5;
        }
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.mCurrentItemIdx = ((SavedState)parcelable0).currentItem;
        this.postDelayed(new Runnable() {
            @Override
            public void run() {
            }
        }, 100L);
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
        if((this.isEnabled()) && this.getViewAdapter() != null) {
            int v = motionEvent0.getAction();
            if(v != 0) {
                switch(v) {
                    case 1: {
                        goto label_5;
                    }
                    case 2: {
                        goto label_11;
                    }
                }
                return this.mScroller.onTouchEvent(motionEvent0);
            label_5:
                if(this.mIsScrollingPerformed) {
                    return this.mScroller.onTouchEvent(motionEvent0);
                }
                int v1 = ((int)this.getMotionEventPosition(motionEvent0)) - this.getBaseDimension() / 2;
                int v2 = (v1 <= 0 ? v1 - this.getItemDimension() / 2 : v1 + this.getItemDimension() / 2) / this.getItemDimension();
                if(v2 == 0 || !this.isValidItemIndex(this.mCurrentItemIdx + v2)) {
                    return this.mScroller.onTouchEvent(motionEvent0);
                }
                this.notifyClickListenersAboutClick(this.mCurrentItemIdx + v2);
                return this.mScroller.onTouchEvent(motionEvent0);
            }
        label_11:
            if(this.getParent() != null) {
                this.getParent().requestDisallowInterceptTouchEvent(true);
            }
            return this.mScroller.onTouchEvent(motionEvent0);
        }
        return true;
    }

    protected boolean rebuildItems() {
    }

    protected abstract void recreateAssets(int arg1, int arg2);

    public void removeChangingListener(OnWheelChangedListener onWheelChangedListener0) {
    }

    public void removeClickingListener(OnWheelClickedListener onWheelClickedListener0) {
    }

    public void removeScrollingListener(OnWheelScrollListener onWheelScrollListener0) {
    }

    public void scroll(int v, int v1) {
    }

    public void setAllItemsVisible(boolean z) {
    }

    public void setCurrentItem(int v) {
    }

    public void setCurrentItem(int v, boolean z) {
    }

    public void setCyclic(boolean z) {
    }

    public void setInterpolator(Interpolator interpolator0) {
        this.mScroller.setInterpolator(interpolator0);
    }

    public void setViewAdapter(WheelViewAdapter wheelViewAdapter0) {
    }

    public void setVisibleItems(int v) {
    }

    public void stopScrolling() {
        this.mScroller.stopScrolling();
    }
}

