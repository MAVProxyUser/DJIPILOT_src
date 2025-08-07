package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;

public class Toolbar extends ViewGroup {
    class ExpandedActionViewMenuPresenter implements MenuPresenter {
        MenuBuilder dD;
        final Toolbar tC;
        MenuItemImpl tD;

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public boolean collapseItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
            if((Toolbar.this.mExpandedActionView instanceof CollapsibleActionView)) {
                ((CollapsibleActionView)Toolbar.this.mExpandedActionView).onActionViewCollapsed();
            }
            Toolbar.this.removeView(Toolbar.this.mExpandedActionView);
            Toolbar.this.removeView(Toolbar.this.mCollapseButtonView);
            Toolbar.this.mExpandedActionView = null;
            Toolbar.this.addChildrenForExpandedActionView();
            this.tD = null;
            Toolbar.this.requestLayout();
            menuItemImpl0.Wwwwwwww(false);
            return true;
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public boolean expandItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public boolean flagActionItems() {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public MenuView getMenuView(ViewGroup viewGroup0) {
            return null;
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public void initForMenu(Context context0, MenuBuilder menuBuilder0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public void onRestoreInstanceState(Parcelable parcelable0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public void setCallback(Callback menuPresenter$Callback0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter
        public void updateMenuView(boolean z) {
        }
    }

    public static class LayoutParams extends androidx.appcompat.app.ActionBar.LayoutParams {
        static final int SYSTEM;
        static final int tE;
        static final int tF;
        int tG;

        public LayoutParams(int v) {
        }

        public LayoutParams(int v, int v1) {
            super(v, v1);
            this.tG = 0;
            this.gravity = 0x800013;
        }

        public LayoutParams(int v, int v1, int v2) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(androidx.appcompat.app.ActionBar.LayoutParams actionBar$LayoutParams0) {
        }

        public LayoutParams(LayoutParams toolbar$LayoutParams0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem arg1);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        int tH;
        boolean tI;

        static {
            SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                public SavedState[] Illlllllllll(int v) {
                    return new SavedState[v];
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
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
            };
        }

        public SavedState(Parcel parcel0) {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    private static final String TAG;
    private Callback mActionMenuPresenterCallback;
    int mButtonGravity;
    ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private RtlSpacingHelper mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    View mExpandedActionView;
    private ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    private androidx.appcompat.view.menu.MenuBuilder.Callback mMenuBuilderCallback;
    private ActionMenuView mMenuView;
    private final androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    OnMenuItemClickListener mOnMenuItemClickListener;
    private ActionMenuPresenter mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private int mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private int mTitleTextColor;
    private TextView mTitleTextView;
    private ToolbarWidgetWrapper mWrapper;

    public Toolbar(Context context0) {
    }

    public Toolbar(Context context0, AttributeSet attributeSet0) {
    }

    public Toolbar(Context context0, AttributeSet attributeSet0, int v) {
    }

    void addChildrenForExpandedActionView() {
    }

    private void addCustomViewsWithGravity(List list0, int v) {
    }

    private void addSystemView(View view0, boolean z) {
    }

    public boolean canShowOverflowMenu() {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void collapseActionView() {
    }

    public void dismissPopupMenus() {
    }

    void ensureCollapseButtonView() {

        class androidx.appcompat.widget.Toolbar.3 implements View.OnClickListener {
            final Toolbar tC;

            androidx.appcompat.widget.Toolbar.3(Toolbar toolbar0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private void ensureContentInsets() {
    }

    private void ensureLogoView() {
    }

    private void ensureMenu() {
    }

    private void ensureMenuView() {
    }

    private void ensureNavButtonView() {
        if(this.mNavButtonView == null) {
            this.mNavButtonView = new AppCompatImageButton(this.getContext(), null, attr.toolbarNavigationButtonStyle);
            LayoutParams toolbar$LayoutParams0 = this.generateDefaultLayoutParams();
            toolbar$LayoutParams0.gravity = 0x800003 | this.mButtonGravity & 0x70;
            this.mNavButtonView.setLayoutParams(toolbar$LayoutParams0);
        }
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    protected LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private int getChildHorizontalGravity(int v) {
    }

    private int getChildTop(View view0, int v) {
    }

    private int getChildVerticalGravity(int v) {
        switch(v & 0x70) {
            case 16: 
            case 0x30: 
            case 80: {
                return v & 0x70;
            }
            default: {
                return this.mGravity & 0x70;
            }
        }
    }

    public int getContentInsetEnd() {
    }

    public int getContentInsetEndWithActions() {
    }

    public int getContentInsetLeft() {
    }

    public int getContentInsetRight() {
    }

    public int getContentInsetStart() {
    }

    public int getContentInsetStartWithNavigation() {
    }

    public int getCurrentContentInsetEnd() {
    }

    public int getCurrentContentInsetLeft() {
    }

    public int getCurrentContentInsetRight() {
    }

    public int getCurrentContentInsetStart() {
        return this.getNavigationIcon() == null ? this.getContentInsetStart() : Math.max(this.getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0));
    }

    private int getHorizontalMargins(View view0) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        return MarginLayoutParamsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0) + MarginLayoutParamsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0);
    }

    public Drawable getLogo() {
    }

    public CharSequence getLogoDescription() {
    }

    public Menu getMenu() {
    }

    private MenuInflater getMenuInflater() {
    }

    public CharSequence getNavigationContentDescription() {
    }

    public Drawable getNavigationIcon() {
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    public Drawable getOverflowIcon() {
    }

    Context getPopupContext() {
    }

    public int getPopupTheme() {
    }

    public CharSequence getSubtitle() {
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public int getTitleMarginBottom() {
    }

    public int getTitleMarginEnd() {
    }

    public int getTitleMarginStart() {
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    private int getVerticalMargins(View view0) {
    }

    private int getViewListMeasuredWidth(List list0, int[] arr_v) {
    }

    public DecorToolbar getWrapper() {
        if(this.mWrapper == null) {
            this.mWrapper = new ToolbarWidgetWrapper(this, true);
        }
        return this.mWrapper;
    }

    public boolean hasExpandedActionView() {
        return this.mExpandedMenuPresenter != null && this.mExpandedMenuPresenter.tD != null;
    }

    public boolean hideOverflowMenu() {
    }

    public void inflateMenu(int v) {
    }

    private boolean isChildOrHidden(View view0) {
    }

    private static boolean isCustomView(View view0) {
    }

    public boolean isOverflowMenuShowPending() {
    }

    public boolean isOverflowMenuShowing() {
    }

    public boolean isTitleTruncated() {
    }

    private int layoutChildLeft(View view0, int v, int[] arr_v, int v1) {
    }

    private int layoutChildRight(View view0, int v, int[] arr_v, int v1) {
    }

    private int measureChildCollapseMargins(View view0, int v, int v1, int v2, int v3, int[] arr_v) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = viewGroup$MarginLayoutParams0.leftMargin - arr_v[0];
        int v5 = viewGroup$MarginLayoutParams0.rightMargin - arr_v[1];
        int v6 = Math.max(0, v4) + Math.max(0, v5);
        arr_v[0] = Math.max(0, -v4);
        arr_v[1] = Math.max(0, -v5);
        view0.measure(Toolbar.getChildMeasureSpec(v, this.getPaddingLeft() + this.getPaddingRight() + v6 + v1, viewGroup$MarginLayoutParams0.width), Toolbar.getChildMeasureSpec(v2, this.getPaddingTop() + this.getPaddingBottom() + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin + v3, viewGroup$MarginLayoutParams0.height));
        return view0.getMeasuredWidth() + v6;
    }

    private void measureChildConstrained(View view0, int v, int v1, int v2, int v3, int v4) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
        if(Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(v);
        }
        this.ensureContentInsets();
        this.mContentInsets.Kkkkkkkkkkkkkkkkkkkkkkkk(v == 1);
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void postShowOverflowMenu() {
    }

    void removeChildrenForExpandedActionView() {
        for(int v = this.getChildCount() - 1; v >= 0; --v) {
            View view0 = this.getChildAt(v);
            if(((LayoutParams)view0.getLayoutParams()).tG != 2 && view0 != this.mMenuView) {
                this.removeViewAt(v);
                this.mHiddenViews.add(view0);
            }
        }
    }

    public void setCollapsible(boolean z) {
    }

    public void setContentInsetEndWithActions(int v) {
    }

    public void setContentInsetStartWithNavigation(int v) {
    }

    public void setContentInsetsAbsolute(int v, int v1) {
    }

    public void setContentInsetsRelative(int v, int v1) {
        this.ensureContentInsets();
        this.mContentInsets.Wwwwwwwwwwwwwwwwwwwwwww(v, v1);
    }

    public void setLogo(int v) {
    }

    public void setLogo(Drawable drawable0) {
    }

    public void setLogoDescription(int v) {
    }

    public void setLogoDescription(CharSequence charSequence0) {
    }

    public void setMenu(MenuBuilder menuBuilder0, ActionMenuPresenter actionMenuPresenter0) {
    }

    public void setMenuCallbacks(Callback menuPresenter$Callback0, androidx.appcompat.view.menu.MenuBuilder.Callback menuBuilder$Callback0) {
    }

    public void setNavigationContentDescription(int v) {
    }

    public void setNavigationContentDescription(CharSequence charSequence0) {
    }

    public void setNavigationIcon(int v) {
    }

    public void setNavigationIcon(Drawable drawable0) {
        if(drawable0 != null) {
            this.ensureNavButtonView();
            if(!this.isChildOrHidden(this.mNavButtonView)) {
                this.addSystemView(this.mNavButtonView, true);
            }
        }
        else if(this.mNavButtonView != null && (this.isChildOrHidden(this.mNavButtonView))) {
            this.removeView(this.mNavButtonView);
            this.mHiddenViews.remove(this.mNavButtonView);
        }
        ImageButton imageButton0 = this.mNavButtonView;
        if(imageButton0 != null) {
            imageButton0.setImageDrawable(drawable0);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener toolbar$OnMenuItemClickListener0) {
    }

    public void setOverflowIcon(Drawable drawable0) {
    }

    public void setPopupTheme(int v) {
    }

    public void setSubtitle(int v) {
    }

    public void setSubtitle(CharSequence charSequence0) {
    }

    public void setSubtitleTextAppearance(Context context0, int v) {
    }

    public void setSubtitleTextColor(int v) {
        this.mSubtitleTextColor = v;
        TextView textView0 = this.mSubtitleTextView;
        if(textView0 != null) {
            textView0.setTextColor(v);
        }
    }

    public void setTitle(int v) {
    }

    public void setTitle(CharSequence charSequence0) {
    }

    public void setTitleMargin(int v, int v1, int v2, int v3) {
    }

    public void setTitleMarginBottom(int v) {
    }

    public void setTitleMarginEnd(int v) {
    }

    public void setTitleMarginStart(int v) {
        this.mTitleMarginStart = v;
        this.requestLayout();
    }

    public void setTitleMarginTop(int v) {
    }

    public void setTitleTextAppearance(Context context0, int v) {
    }

    public void setTitleTextColor(int v) {
    }

    private boolean shouldCollapse() {
    }

    private boolean shouldLayout(View view0) {
    }

    public boolean showOverflowMenu() {
    }

    class androidx.appcompat.widget.Toolbar.2 implements Runnable {
        final Toolbar tC;

        androidx.appcompat.widget.Toolbar.2() {
            Toolbar.this = toolbar0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class androidx.appcompat.widget.Toolbar.1 implements androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener {
        final Toolbar tC;

        androidx.appcompat.widget.Toolbar.1(Toolbar toolbar0) {
        }

        @Override  // androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem0) {
        }
    }

}

