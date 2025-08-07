package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R.attr;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools.Pool;
import androidx.core.util.Pools.SynchronizedPool;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import com.google.android.material.R.dimen;
import com.google.android.material.internal.TextScale;

public class BottomNavigationMenuView extends ViewGroup implements MenuView {
    private static final long ACTIVE_ANIMATION_DURATION_MS;
    private static final int[] CHECKED_STATE_SET;
    private static final int[] DISABLED_STATE_SET;
    private final int activeItemMaxWidth;
    private final int activeItemMinWidth;
    private BottomNavigationItemView[] buttons;
    private final int inactiveItemMaxWidth;
    private final int inactiveItemMinWidth;
    private Drawable itemBackground;
    private int itemBackgroundRes;
    private final int itemHeight;
    private boolean itemHorizontalTranslationEnabled;
    private int itemIconSize;
    private ColorStateList itemIconTint;
    private final Pool itemPool;
    private int itemTextAppearanceActive;
    private int itemTextAppearanceInactive;
    private final ColorStateList itemTextColorDefault;
    private ColorStateList itemTextColorFromUser;
    private int labelVisibilityMode;
    private MenuBuilder menu;
    private final View.OnClickListener onClickListener;
    private BottomNavigationPresenter presenter;
    private int selectedItemId;
    private int selectedItemPosition;
    private final TransitionSet set;
    private int[] tempChildWidths;

    static {
        BottomNavigationMenuView.CHECKED_STATE_SET = new int[]{0x10100A0};
        BottomNavigationMenuView.DISABLED_STATE_SET = new int[]{0xFEFEFF62};
    }

    public BottomNavigationMenuView(Context context0) {
        this(context0, null);
    }

    public BottomNavigationMenuView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.itemPool = new SynchronizedPool(5);
        this.selectedItemId = 0;
        this.selectedItemPosition = 0;
        Resources resources0 = this.getResources();
        this.inactiveItemMaxWidth = resources0.getDimensionPixelSize(dimen.design_bottom_navigation_item_max_width);
        this.inactiveItemMinWidth = resources0.getDimensionPixelSize(dimen.design_bottom_navigation_item_min_width);
        this.activeItemMaxWidth = resources0.getDimensionPixelSize(dimen.design_bottom_navigation_active_item_max_width);
        this.activeItemMinWidth = resources0.getDimensionPixelSize(dimen.design_bottom_navigation_active_item_min_width);
        this.itemHeight = resources0.getDimensionPixelSize(dimen.design_bottom_navigation_height);
        this.itemTextColorDefault = this.createDefaultColorStateList(0x1010038);
        this.set = new AutoTransition();
        this.set.cm(0);
        this.set.Www(0x73L);
        FastOutSlowInInterpolator fastOutSlowInInterpolator0 = new FastOutSlowInInterpolator();
        this.set.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fastOutSlowInInterpolator0);
        TextScale textScale0 = new TextScale();
        this.set.Wwwwwwwwwwwwwwwwwwwwwwwwwww(textScale0);
        this.onClickListener = new View.OnClickListener() {
            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        this.tempChildWidths = new int[5];
    }

    static BottomNavigationPresenter access$000(BottomNavigationMenuView bottomNavigationMenuView0) {
    }

    static MenuBuilder access$100(BottomNavigationMenuView bottomNavigationMenuView0) {
    }

    public void buildMenuView() {
    }

    public ColorStateList createDefaultColorStateList(int v) {
        TypedValue typedValue0 = new TypedValue();
        if(!this.getContext().getTheme().resolveAttribute(v, typedValue0, true)) {
            return null;
        }
        ColorStateList colorStateList0 = AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), typedValue0.resourceId);
        if(!this.getContext().getTheme().resolveAttribute(attr.colorPrimary, typedValue0, true)) {
            return null;
        }
        int v1 = typedValue0.data;
        int v2 = colorStateList0.getDefaultColor();
        return new ColorStateList(new int[][]{BottomNavigationMenuView.DISABLED_STATE_SET, BottomNavigationMenuView.CHECKED_STATE_SET, BottomNavigationMenuView.EMPTY_STATE_SET}, new int[]{colorStateList0.getColorForState(BottomNavigationMenuView.DISABLED_STATE_SET, v2), v1, v2});
    }

    public ColorStateList getIconTintList() {
    }

    public Drawable getItemBackground() {
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.itemBackgroundRes;
    }

    public int getItemIconSize() {
    }

    public int getItemTextAppearanceActive() {
    }

    public int getItemTextAppearanceInactive() {
    }

    public ColorStateList getItemTextColor() {
    }

    public int getLabelVisibilityMode() {
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView bottomNavigationItemView0 = (BottomNavigationItemView)this.itemPool.acquire();
        return bottomNavigationItemView0 == null ? new BottomNavigationItemView(this.getContext()) : bottomNavigationItemView0;
    }

    public int getSelectedItemId() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder0) {
        this.menu = menuBuilder0;
    }

    public boolean isItemHorizontalTranslationEnabled() {
    }

    private boolean isShifting(int v, int v1) {
        switch(v) {
            case -1: {
                return v1 > 3;
            }
            case 0: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getChildCount();
        int v5 = v3 - v1;
        int v7 = 0;
        for(int v6 = 0; v6 < v4; ++v6) {
            View view0 = this.getChildAt(v6);
            if(view0.getVisibility() != 8) {
                if(ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this) == 1) {
                    int v8 = v2 - v - v7;
                    view0.layout(v8 - view0.getMeasuredWidth(), 0, v8, v5);
                }
                else {
                    view0.layout(v7, 0, view0.getMeasuredWidth() + v7, v5);
                }
                v7 += view0.getMeasuredWidth();
            }
        }
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setIconTintList(ColorStateList colorStateList0) {
    }

    public void setItemBackground(Drawable drawable0) {
    }

    public void setItemBackgroundRes(int v) {
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
    }

    public void setItemIconSize(int v) {
    }

    public void setItemTextAppearanceActive(int v) {
    }

    public void setItemTextAppearanceInactive(int v) {
    }

    public void setItemTextColor(ColorStateList colorStateList0) {
    }

    public void setLabelVisibilityMode(int v) {
        this.labelVisibilityMode = v;
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter0) {
    }

    void tryRestoreSelectedItemId(int v) {
        int v1 = this.menu.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            MenuItem menuItem0 = this.menu.getItem(v2);
            if(v == menuItem0.getItemId()) {
                this.selectedItemId = v;
                this.selectedItemPosition = v2;
                menuItem0.setChecked(true);
                return;
            }
        }
    }

    public void updateMenuView() {
    }
}

