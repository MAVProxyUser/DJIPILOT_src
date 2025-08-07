package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.animation.AlphaInAnimation;
import com.chad.library.adapter.base.animation.BaseAnimation;
import com.chad.library.adapter.base.animation.ScaleInAnimation;
import com.chad.library.adapter.base.animation.SlideInBottomAnimation;
import com.chad.library.adapter.base.animation.SlideInLeftAnimation;
import com.chad.library.adapter.base.animation.SlideInRightAnimation;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.chad.library.adapter.base.loadmore.SimpleLoadMoreView;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class BaseQuickAdapter extends Adapter {
    public @interface AnimationType {
    }

    public interface OnItemChildClickListener {
        void onItemChildClick(BaseQuickAdapter arg1, View arg2, int arg3);
    }

    public interface OnItemChildLongClickListener {
        boolean onItemChildLongClick(BaseQuickAdapter arg1, View arg2, int arg3);
    }

    public interface OnItemClickListener {
        void onItemClick(BaseQuickAdapter arg1, View arg2, int arg3);
    }

    public interface OnItemLongClickListener {
        boolean onItemLongClick(BaseQuickAdapter arg1, View arg2, int arg3);
    }

    public interface RequestLoadMoreListener {
        void onLoadMoreRequested();
    }

    public interface SpanSizeLookup {
        int getSpanSize(GridLayoutManager arg1, int arg2);
    }

    public interface UpFetchListener {
        void onUpFetch();
    }

    public static final int ALPHAIN;
    public static final int EMPTY_VIEW;
    public static final int FOOTER_VIEW;
    public static final int HEADER_VIEW;
    public static final int LOADING_VIEW;
    public static final int SCALEIN;
    public static final int SLIDEIN_BOTTOM;
    public static final int SLIDEIN_LEFT;
    public static final int SLIDEIN_RIGHT;
    protected static final String TAG;
    private boolean footerViewAsFlow;
    private boolean headerViewAsFlow;
    protected Context mContext;
    private BaseAnimation mCustomAnimation;
    protected List mData;
    private int mDuration;
    private FrameLayout mEmptyLayout;
    private boolean mEnableLoadMoreEndClick;
    private boolean mFirstOnlyEnable;
    private boolean mFootAndEmptyEnable;
    private LinearLayout mFooterLayout;
    private boolean mHeadAndEmptyEnable;
    private LinearLayout mHeaderLayout;
    private Interpolator mInterpolator;
    private boolean mIsUseEmpty;
    private int mLastPosition;
    protected LayoutInflater mLayoutInflater;
    protected int mLayoutResId;
    private boolean mLoadMoreEnable;
    private LoadMoreView mLoadMoreView;
    private boolean mLoading;
    private MultiTypeDelegate mMultiTypeDelegate;
    private boolean mNextLoadEnable;
    private OnItemChildClickListener mOnItemChildClickListener;
    private OnItemChildLongClickListener mOnItemChildLongClickListener;
    private OnItemClickListener mOnItemClickListener;
    private OnItemLongClickListener mOnItemLongClickListener;
    private boolean mOpenAnimationEnable;
    private int mPreLoadNumber;
    private RecyclerView mRecyclerView;
    private RequestLoadMoreListener mRequestLoadMoreListener;
    private BaseAnimation mSelectAnimation;
    private SpanSizeLookup mSpanSizeLookup;
    private int mStartUpFetchPosition;
    private boolean mUpFetchEnable;
    private UpFetchListener mUpFetchListener;
    private boolean mUpFetching;

    static {
    }

    public BaseQuickAdapter(int v) {
    }

    public BaseQuickAdapter(int v, List list0) {
        this.mNextLoadEnable = false;
        this.mLoadMoreEnable = false;
        this.mLoading = false;
        this.mLoadMoreView = new SimpleLoadMoreView();
        this.mEnableLoadMoreEndClick = false;
        this.mFirstOnlyEnable = true;
        this.mOpenAnimationEnable = false;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300;
        this.mLastPosition = -1;
        this.mSelectAnimation = new AlphaInAnimation();
        this.mIsUseEmpty = true;
        this.mStartUpFetchPosition = 1;
        this.mPreLoadNumber = 1;
        if(list0 == null) {
            list0 = new ArrayList();
        }
        this.mData = list0;
        if(v != 0) {
            this.mLayoutResId = v;
        }
    }

    public BaseQuickAdapter(List list0) {
    }

    static boolean access$000(BaseQuickAdapter baseQuickAdapter0, LinearLayoutManager linearLayoutManager0) {
    }

    static int access$100(BaseQuickAdapter baseQuickAdapter0, int[] arr_v) {
        return baseQuickAdapter0.getTheBiggestNumber(arr_v);
    }

    static LoadMoreView access$200(BaseQuickAdapter baseQuickAdapter0) {
        return baseQuickAdapter0.mLoadMoreView;
    }

    static boolean access$300(BaseQuickAdapter baseQuickAdapter0) {
        return baseQuickAdapter0.mEnableLoadMoreEndClick;
    }

    static SpanSizeLookup access$400(BaseQuickAdapter baseQuickAdapter0) {
    }

    static RequestLoadMoreListener access$500(BaseQuickAdapter baseQuickAdapter0) {
        return baseQuickAdapter0.mRequestLoadMoreListener;
    }

    public void add(int v, Object object0) {
    }

    private void addAnimation(ViewHolder recyclerView$ViewHolder0) {
    }

    public void addData(int v, Object object0) {
        this.mData.add(v, object0);
        this.notifyItemInserted(v + this.getHeaderLayoutCount());
        this.compatibilityDataSizeChanged(1);
    }

    public void addData(int v, Collection collection0) {
    }

    public void addData(Object object0) {
    }

    public void addData(Collection collection0) {
    }

    public int addFooterView(View view0) {
    }

    public int addFooterView(View view0, int v) {
    }

    public int addFooterView(View view0, int v, int v1) {
    }

    public int addHeaderView(View view0) {
    }

    public int addHeaderView(View view0, int v) {
    }

    public int addHeaderView(View view0, int v, int v1) {
    }

    private void autoLoadMore(int v) {

        class com.chad.library.adapter.base.BaseQuickAdapter.7 implements Runnable {
            com.chad.library.adapter.base.BaseQuickAdapter.7(BaseQuickAdapter baseQuickAdapter0) {
            }

            @Override
            public void run() {
                BaseQuickAdapter.access$500(BaseQuickAdapter.this).onLoadMoreRequested();
            }
        }

    }

    private void autoUpFetch(int v) {
        if((this.isUpFetchEnable()) && !this.isUpFetching() && v <= this.mStartUpFetchPosition) {
            UpFetchListener baseQuickAdapter$UpFetchListener0 = this.mUpFetchListener;
            if(baseQuickAdapter$UpFetchListener0 != null) {
                baseQuickAdapter$UpFetchListener0.onUpFetch();
            }
        }
    }

    public void bindToRecyclerView(RecyclerView recyclerView0) {
    }

    private void bindViewClickListener(BaseViewHolder baseViewHolder0) {

        class com.chad.library.adapter.base.BaseQuickAdapter.5 implements View.OnClickListener {
            final BaseViewHolder val$baseViewHolder;

            com.chad.library.adapter.base.BaseQuickAdapter.5(BaseQuickAdapter baseQuickAdapter0, BaseViewHolder baseViewHolder0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.chad.library.adapter.base.BaseQuickAdapter.6 implements View.OnLongClickListener {
            final BaseViewHolder val$baseViewHolder;

            com.chad.library.adapter.base.BaseQuickAdapter.6(BaseQuickAdapter baseQuickAdapter0, BaseViewHolder baseViewHolder0) {
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
            }
        }

    }

    private void checkNotNull() {
    }

    public void closeLoadAnimation() {
    }

    public int collapse(int v) {
    }

    public int collapse(int v, boolean z) {
    }

    public int collapse(int v, boolean z, boolean z1) {
    }

    private void compatibilityDataSizeChanged(int v) {
    }

    protected abstract void convert(BaseViewHolder arg1, Object arg2);

    protected BaseViewHolder createBaseViewHolder(View view0) {
    }

    protected BaseViewHolder createBaseViewHolder(ViewGroup viewGroup0, int v) {
        return this.createBaseViewHolder(this.getItemView(v, viewGroup0));
    }

    private BaseViewHolder createGenericKInstance(Class class0, View view0) {
    }

    public void disableLoadMoreIfNotFullPage() {
    }

    public void disableLoadMoreIfNotFullPage(RecyclerView recyclerView0) {
        this.setEnableLoadMore(false);
        if(recyclerView0 == null) {
            return;
        }
        LayoutManager recyclerView$LayoutManager0 = recyclerView0.getLayoutManager();
        if(recyclerView$LayoutManager0 == null) {
            return;
        }
        if((recyclerView$LayoutManager0 instanceof LinearLayoutManager)) {
            recyclerView0.postDelayed(new Runnable(((LinearLayoutManager)recyclerView$LayoutManager0)) {
                final LinearLayoutManager val$linearLayoutManager;

                @Override
                public void run() {
                }
            }, 50L);
            return;
        }
        if((recyclerView$LayoutManager0 instanceof StaggeredGridLayoutManager)) {
            recyclerView0.postDelayed(new Runnable(((StaggeredGridLayoutManager)recyclerView$LayoutManager0)) {
                final StaggeredGridLayoutManager val$staggeredGridLayoutManager;

                @Override
                public void run() {
                }
            }, 50L);
        }
    }

    public void enableLoadMoreEndClick(boolean z) {
    }

    public int expand(int v) {
    }

    public int expand(int v, boolean z) {
        return this.expand(v, z, true);
    }

    public int expand(int v, boolean z, boolean z1) {
    }

    public int expandAll(int v, boolean z) {
        return this.expandAll(v, true, ((boolean)(((int)z) ^ 1)));
    }

    public int expandAll(int v, boolean z, boolean z1) {
    }

    public void expandAll() {
    }

    public List getData() {
    }

    protected int getDefItemViewType(int v) {
        MultiTypeDelegate multiTypeDelegate0 = this.mMultiTypeDelegate;
        return multiTypeDelegate0 == null ? super.getItemViewType(v) : multiTypeDelegate0.getDefItemViewType(this.mData, v);
    }

    public View getEmptyView() {
    }

    public int getEmptyViewCount() {
        if(this.mEmptyLayout != null && this.mEmptyLayout.getChildCount() != 0) {
            if(!this.mIsUseEmpty) {
                return 0;
            }
            return this.mData.size() == 0 ? 1 : 0;
        }
        return 0;
    }

    private IExpandable getExpandableItem(int v) {
    }

    public LinearLayout getFooterLayout() {
    }

    public int getFooterLayoutCount() {
    }

    private int getFooterViewPosition() {
    }

    public int getFooterViewsCount() {
    }

    public LinearLayout getHeaderLayout() {
    }

    public int getHeaderLayoutCount() {
    }

    private int getHeaderViewPosition() {
    }

    public int getHeaderViewsCount() {
    }

    private Class getInstancedGenericKClass(Class class0) {
        Type type0 = class0.getGenericSuperclass();
        if((type0 instanceof ParameterizedType)) {
            Type[] arr_type = ((ParameterizedType)type0).getActualTypeArguments();
            for(int v = 0; v < arr_type.length; ++v) {
                Type type1 = arr_type[v];
                if((type1 instanceof Class)) {
                    if(BaseViewHolder.class.isAssignableFrom(((Class)type1))) {
                        return (Class)type1;
                    }
                }
                else if((type1 instanceof ParameterizedType)) {
                    Type type2 = ((ParameterizedType)type1).getRawType();
                    if(((type2 instanceof Class)) && (BaseViewHolder.class.isAssignableFrom(((Class)type2)))) {
                        return (Class)type2;
                    }
                }
            }
        }
        return null;
    }

    public Object getItem(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public long getItemId(int v) {
    }

    private int getItemPosition(Object object0) {
    }

    protected View getItemView(int v, ViewGroup viewGroup0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemViewType(int v) {
    }

    public int getLoadMoreViewCount() {
    }

    public int getLoadMoreViewPosition() {
    }

    private BaseViewHolder getLoadingView(ViewGroup viewGroup0) {

        class com.chad.library.adapter.base.BaseQuickAdapter.3 implements View.OnClickListener {
            com.chad.library.adapter.base.BaseQuickAdapter.3(BaseQuickAdapter baseQuickAdapter0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    public MultiTypeDelegate getMultiTypeDelegate() {
    }

    public final OnItemChildClickListener getOnItemChildClickListener() {
    }

    public final OnItemChildLongClickListener getOnItemChildLongClickListener() {
        return this.mOnItemChildLongClickListener;
    }

    public final OnItemClickListener getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public final OnItemLongClickListener getOnItemLongClickListener() {
    }

    public int getParentPosition(Object object0) {
    }

    protected RecyclerView getRecyclerView() {
    }

    private int getTheBiggestNumber(int[] arr_v) {
        int v = -1;
        if(arr_v != null && arr_v.length != 0) {
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                int v2 = arr_v[v1];
                if(v2 > v) {
                    v = v2;
                }
            }
        }
        return v;
    }

    public View getViewByPosition(int v, int v1) {
    }

    public View getViewByPosition(RecyclerView recyclerView0, int v, int v1) {
    }

    public boolean hasSubItems(IExpandable iExpandable0) {
    }

    public boolean isExpandable(Object object0) {
    }

    public void isFirstOnly(boolean z) {
    }

    protected boolean isFixedViewType(int v) {
    }

    public boolean isFooterViewAsFlow() {
    }

    private boolean isFullScreen(LinearLayoutManager linearLayoutManager0) {
    }

    public boolean isHeaderViewAsFlow() {
    }

    public boolean isLoadMoreEnable() {
    }

    public boolean isLoading() {
        return this.mLoading;
    }

    public boolean isUpFetchEnable() {
    }

    public boolean isUpFetching() {
    }

    public void isUseEmpty(boolean z) {
    }

    public void loadMoreComplete() {
    }

    public void loadMoreEnd() {
    }

    public void loadMoreEnd(boolean z) {
    }

    public void loadMoreFail() {
    }

    public void notifyLoadMoreToLoading() {
        if(this.mLoadMoreView.getLoadMoreStatus() == 2) {
            return;
        }
        this.mLoadMoreView.setLoadMoreStatus(1);
        this.notifyItemChanged(this.getLoadMoreViewPosition());
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {

        class com.chad.library.adapter.base.BaseQuickAdapter.4 extends androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup {
            final GridLayoutManager val$gridManager;

            com.chad.library.adapter.base.BaseQuickAdapter.4(BaseQuickAdapter baseQuickAdapter0, GridLayoutManager gridLayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
            public int getSpanSize(int v) {
            }
        }

    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        this.onBindViewHolder(((BaseViewHolder)recyclerView$ViewHolder0), v);
    }

    public void onBindViewHolder(BaseViewHolder baseViewHolder0, int v) {
    }

    protected BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onViewAttachedToWindow(ViewHolder recyclerView$ViewHolder0) {
    }

    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder0) {
    }

    public void openLoadAnimation() {
    }

    public void openLoadAnimation(int v) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = null;
        switch(v) {
            case 1: {
                this.mSelectAnimation = new AlphaInAnimation();
                return;
            }
            case 2: {
                this.mSelectAnimation = new ScaleInAnimation();
                return;
            }
            case 3: {
                this.mSelectAnimation = new SlideInBottomAnimation();
                return;
            }
            case 4: {
                this.mSelectAnimation = new SlideInLeftAnimation();
                return;
            }
            case 5: {
                this.mSelectAnimation = new SlideInRightAnimation();
                return;
            }
            default: {
                return;
            }
        }
    }

    public void openLoadAnimation(BaseAnimation baseAnimation0) {
    }

    private void openLoadMore(RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener0) {
    }

    private int recursiveCollapse(int v) {
    }

    private int recursiveExpand(int v, List list0) {
        int v1 = list0.size();
        int v2 = v + list0.size() - 1;
        int v3 = list0.size() - 1;
        while(v3 >= 0) {
            if((list0.get(v3) instanceof IExpandable)) {
                IExpandable iExpandable0 = (IExpandable)list0.get(v3);
                if((iExpandable0.isExpanded()) && (this.hasSubItems(iExpandable0))) {
                    List list1 = iExpandable0.getSubItems();
                    this.mData.addAll(v2 + 1, list1);
                    v1 += this.recursiveExpand(v2 + 1, list1);
                }
            }
            --v3;
            --v2;
        }
        return v1;
    }

    public final void refreshNotifyItemChanged(int v) {
    }

    public void remove(int v) {
        this.mData.remove(v);
        int v1 = v + this.getHeaderLayoutCount();
        this.notifyItemRemoved(v1);
        this.compatibilityDataSizeChanged(0);
        this.notifyItemRangeChanged(v1, this.mData.size() - v1);
    }

    public void removeAllFooterView() {
    }

    public void removeAllHeaderView() {
        if(this.getHeaderLayoutCount() == 0) {
            return;
        }
        this.mHeaderLayout.removeAllViews();
        int v = this.getHeaderViewPosition();
        if(v != -1) {
            this.notifyItemRemoved(v);
        }
    }

    public void removeFooterView(View view0) {
    }

    public void removeHeaderView(View view0) {
    }

    public void replaceData(Collection collection0) {
    }

    public void setAutoLoadMoreSize(int v) {
    }

    public void setData(int v, Object object0) {
    }

    public void setDuration(int v) {
    }

    public void setEmptyView(int v) {
    }

    public void setEmptyView(int v, ViewGroup viewGroup0) {
    }

    public void setEmptyView(View view0) {
    }

    public void setEnableLoadMore(boolean z) {
        int v = this.getLoadMoreViewCount();
        this.mLoadMoreEnable = z;
        int v1 = this.getLoadMoreViewCount();
        if(v == 1) {
            if(v1 == 0) {
                this.notifyItemRemoved(this.getLoadMoreViewPosition());
                return;
            }
        }
        else if(v1 == 1) {
            this.mLoadMoreView.setLoadMoreStatus(1);
            this.notifyItemInserted(this.getLoadMoreViewPosition());
        }
    }

    public int setFooterView(View view0) {
        return this.setFooterView(view0, 0, 1);
    }

    public int setFooterView(View view0, int v) {
    }

    public int setFooterView(View view0, int v, int v1) {
    }

    public void setFooterViewAsFlow(boolean z) {
        this.footerViewAsFlow = z;
    }

    protected void setFullSpan(ViewHolder recyclerView$ViewHolder0) {
    }

    public void setHeaderAndEmpty(boolean z) {
    }

    public void setHeaderFooterEmpty(boolean z, boolean z1) {
        this.mHeadAndEmptyEnable = z;
        this.mFootAndEmptyEnable = z1;
    }

    public int setHeaderView(View view0) {
        return this.setHeaderView(view0, 0, 1);
    }

    public int setHeaderView(View view0, int v) {
        return this.setHeaderView(view0, v, 1);
    }

    public int setHeaderView(View view0, int v, int v1) {
    }

    public void setHeaderViewAsFlow(boolean z) {
    }

    public void setLoadMoreView(LoadMoreView loadMoreView0) {
        this.mLoadMoreView = loadMoreView0;
    }

    public void setMultiTypeDelegate(MultiTypeDelegate multiTypeDelegate0) {
    }

    public void setNewData(List list0) {
        if(list0 == null) {
            list0 = new ArrayList();
        }
        this.mData = list0;
        if(this.mRequestLoadMoreListener != null) {
            this.mNextLoadEnable = true;
            this.mLoadMoreEnable = true;
            this.mLoading = false;
            this.mLoadMoreView.setLoadMoreStatus(1);
        }
        this.mLastPosition = -1;
        this.notifyDataSetChanged();
    }

    public void setNotDoAnimationCount(int v) {
    }

    public void setOnItemChildClickListener(OnItemChildClickListener baseQuickAdapter$OnItemChildClickListener0) {
    }

    public void setOnItemChildLongClickListener(OnItemChildLongClickListener baseQuickAdapter$OnItemChildLongClickListener0) {
        this.mOnItemChildLongClickListener = baseQuickAdapter$OnItemChildLongClickListener0;
    }

    public void setOnItemClick(View view0, int v) {
    }

    public void setOnItemClickListener(OnItemClickListener baseQuickAdapter$OnItemClickListener0) {
    }

    public boolean setOnItemLongClick(View view0, int v) {
    }

    public void setOnItemLongClickListener(OnItemLongClickListener baseQuickAdapter$OnItemLongClickListener0) {
    }

    public void setOnLoadMoreListener(RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener0) {
    }

    public void setOnLoadMoreListener(RequestLoadMoreListener baseQuickAdapter$RequestLoadMoreListener0, RecyclerView recyclerView0) {
    }

    public void setPreLoadNumber(int v) {
    }

    private void setRecyclerView(RecyclerView recyclerView0) {
    }

    public void setSpanSizeLookup(SpanSizeLookup baseQuickAdapter$SpanSizeLookup0) {
    }

    public void setStartUpFetchPosition(int v) {
    }

    public void setUpFetchEnable(boolean z) {
        this.mUpFetchEnable = z;
    }

    public void setUpFetchListener(UpFetchListener baseQuickAdapter$UpFetchListener0) {
        this.mUpFetchListener = baseQuickAdapter$UpFetchListener0;
    }

    public void setUpFetching(boolean z) {
    }

    protected void startAnim(Animator animator0, int v) {
    }
}

