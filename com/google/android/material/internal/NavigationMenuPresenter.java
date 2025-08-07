package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.google.android.material.R.layout;
import java.util.ArrayList;

public class NavigationMenuPresenter implements MenuPresenter {
    static class HeaderViewHolder extends ViewHolder {
        public HeaderViewHolder(View view0) {
        }
    }

    class NavigationMenuAdapter extends Adapter {
        private static final String STATE_ACTION_VIEWS;
        private static final String STATE_CHECKED_ITEM;
        private static final int VIEW_TYPE_HEADER;
        private static final int VIEW_TYPE_NORMAL;
        private static final int VIEW_TYPE_SEPARATOR;
        private static final int VIEW_TYPE_SUBHEADER;
        private MenuItemImpl checkedItem;
        private final ArrayList items;
        private boolean updateSuspended;

        NavigationMenuAdapter(NavigationMenuPresenter navigationMenuPresenter0) {
        }

        private void appendTransparentIconIfMissing(int v, int v1) {
            while(v < v1) {
                ((NavigationMenuTextItem)this.items.get(v)).needsEmptyIcon = true;
                ++v;
            }
        }

        public Bundle createInstanceState() {
        }

        public MenuItemImpl getCheckedItem() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public int getItemCount() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public long getItemId(int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public int getItemViewType(int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0, int v) {
        }

        public void onBindViewHolder(ViewHolder navigationMenuPresenter$ViewHolder0, int v) {
            switch(this.getItemViewType(v)) {
                case 0: {
                    NavigationMenuItemView navigationMenuItemView0 = (NavigationMenuItemView)navigationMenuPresenter$ViewHolder0.itemView;
                    navigationMenuItemView0.setIconTintList(NavigationMenuPresenter.this.iconTintList);
                    if(NavigationMenuPresenter.this.textAppearanceSet) {
                        navigationMenuItemView0.setTextAppearance(NavigationMenuPresenter.this.textAppearance);
                    }
                    if(NavigationMenuPresenter.this.textColor != null) {
                        navigationMenuItemView0.setTextColor(NavigationMenuPresenter.this.textColor);
                    }
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(navigationMenuItemView0, (NavigationMenuPresenter.this.itemBackground == null ? null : NavigationMenuPresenter.this.itemBackground.getConstantState().newDrawable()));
                    NavigationMenuTextItem navigationMenuPresenter$NavigationMenuTextItem0 = (NavigationMenuTextItem)this.items.get(v);
                    navigationMenuItemView0.setNeedsEmptyIcon(navigationMenuPresenter$NavigationMenuTextItem0.needsEmptyIcon);
                    navigationMenuItemView0.setHorizontalPadding(NavigationMenuPresenter.this.itemHorizontalPadding);
                    navigationMenuItemView0.setIconPadding(NavigationMenuPresenter.this.itemIconPadding);
                    navigationMenuItemView0.initialize(navigationMenuPresenter$NavigationMenuTextItem0.getMenuItem(), 0);
                    return;
                }
                case 1: {
                    ((TextView)navigationMenuPresenter$ViewHolder0.itemView).setText(((NavigationMenuTextItem)this.items.get(v)).getMenuItem().getTitle());
                    return;
                }
                case 2: {
                    NavigationMenuSeparatorItem navigationMenuPresenter$NavigationMenuSeparatorItem0 = (NavigationMenuSeparatorItem)this.items.get(v);
                    navigationMenuPresenter$ViewHolder0.itemView.setPadding(0, navigationMenuPresenter$NavigationMenuSeparatorItem0.getPaddingTop(), 0, navigationMenuPresenter$NavigationMenuSeparatorItem0.getPaddingBottom());
                    return;
                }
                default: {
                    return;
                }
            }
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
            return this.onCreateViewHolder(viewGroup0, v);
        }

        public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public void onViewRecycled(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0) {
            this.onViewRecycled(((ViewHolder)recyclerView$ViewHolder0));
        }

        public void onViewRecycled(ViewHolder navigationMenuPresenter$ViewHolder0) {
        }

        private void prepareMenuItems() {
        }

        public void restoreInstanceState(Bundle bundle0) {
        }

        public void setCheckedItem(MenuItemImpl menuItemImpl0) {
        }

        public void setUpdateSuspended(boolean z) {
        }

        public void update() {
            this.prepareMenuItems();
            this.notifyDataSetChanged();
        }
    }

    static class NavigationMenuHeaderItem implements NavigationMenuItem {
    }

    interface NavigationMenuItem {
    }

    static class NavigationMenuSeparatorItem implements NavigationMenuItem {
        private final int paddingBottom;
        private final int paddingTop;

        public NavigationMenuSeparatorItem(int v, int v1) {
        }

        public int getPaddingBottom() {
        }

        public int getPaddingTop() {
            return this.paddingTop;
        }
    }

    static class NavigationMenuTextItem implements NavigationMenuItem {
        private final MenuItemImpl menuItem;
        boolean needsEmptyIcon;

        NavigationMenuTextItem(MenuItemImpl menuItemImpl0) {
        }

        public MenuItemImpl getMenuItem() {
            return this.menuItem;
        }
    }

    static class NormalViewHolder extends ViewHolder {
        public NormalViewHolder(LayoutInflater layoutInflater0, ViewGroup viewGroup0, View.OnClickListener view$OnClickListener0) {
            super(layoutInflater0.inflate(layout.design_navigation_item, viewGroup0, false));
            this.itemView.setOnClickListener(view$OnClickListener0);
        }
    }

    static class SeparatorViewHolder extends ViewHolder {
        public SeparatorViewHolder(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
            super(layoutInflater0.inflate(layout.design_navigation_item_separator, viewGroup0, false));
        }
    }

    static class SubheaderViewHolder extends ViewHolder {
        public SubheaderViewHolder(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
            super(layoutInflater0.inflate(layout.design_navigation_item_subheader, viewGroup0, false));
        }
    }

    static abstract class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        public ViewHolder(View view0) {
        }
    }

    private static final String STATE_ADAPTER;
    private static final String STATE_HEADER;
    private static final String STATE_HIERARCHY;
    NavigationMenuAdapter adapter;
    private Callback callback;
    LinearLayout headerLayout;
    ColorStateList iconTintList;
    private int id;
    Drawable itemBackground;
    int itemHorizontalPadding;
    int itemIconPadding;
    LayoutInflater layoutInflater;
    MenuBuilder menu;
    private NavigationMenuView menuView;
    final View.OnClickListener onClickListener;
    int paddingSeparator;
    private int paddingTopDefault;
    int textAppearance;
    boolean textAppearanceSet;
    ColorStateList textColor;

    public void addHeaderView(View view0) {
        this.headerLayout.addView(view0);
        this.menuView.setPadding(0, 0, 0, this.menuView.getPaddingBottom());
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    public void dispatchApplyWindowInsets(WindowInsetsCompat windowInsetsCompat0) {
        int v = windowInsetsCompat0.getSystemWindowInsetTop();
        if(this.paddingTopDefault != v) {
            this.paddingTopDefault = v;
            if(this.headerLayout.getChildCount() == 0) {
                this.menuView.setPadding(0, this.paddingTopDefault, 0, this.menuView.getPaddingBottom());
            }
        }
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.headerLayout, windowInsetsCompat0);
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
    }

    public MenuItemImpl getCheckedItem() {
    }

    public int getHeaderCount() {
        return this.headerLayout.getChildCount();
    }

    public View getHeaderView(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
    }

    public Drawable getItemBackground() {
    }

    public int getItemHorizontalPadding() {
        return this.itemHorizontalPadding;
    }

    public int getItemIconPadding() {
    }

    public ColorStateList getItemTextColor() {
        return this.textColor;
    }

    public ColorStateList getItemTintList() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup0) {
    }

    public View inflateHeaderView(int v) {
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
        Parcelable parcelable0 = new Bundle();
        if(this.menuView != null) {
            SparseArray sparseArray0 = new SparseArray();
            this.menuView.saveHierarchyState(sparseArray0);
            ((Bundle)parcelable0).putSparseParcelableArray("android:menu:list", sparseArray0);
        }
        NavigationMenuAdapter navigationMenuPresenter$NavigationMenuAdapter0 = this.adapter;
        if(navigationMenuPresenter$NavigationMenuAdapter0 != null) {
            ((Bundle)parcelable0).putBundle("android:menu:adapter", navigationMenuPresenter$NavigationMenuAdapter0.createInstanceState());
        }
        if(this.headerLayout != null) {
            SparseArray sparseArray1 = new SparseArray();
            this.headerLayout.saveHierarchyState(sparseArray1);
            ((Bundle)parcelable0).putSparseParcelableArray("android:menu:header", sparseArray1);
        }
        return parcelable0;
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
    }

    public void removeHeaderView(View view0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(Callback menuPresenter$Callback0) {
    }

    public void setCheckedItem(MenuItemImpl menuItemImpl0) {
        this.adapter.setCheckedItem(menuItemImpl0);
    }

    public void setId(int v) {
    }

    public void setItemBackground(Drawable drawable0) {
        this.itemBackground = drawable0;
        this.updateMenuView(false);
    }

    public void setItemHorizontalPadding(int v) {
        this.itemHorizontalPadding = v;
        this.updateMenuView(false);
    }

    public void setItemIconPadding(int v) {
    }

    public void setItemIconTintList(ColorStateList colorStateList0) {
    }

    public void setItemTextAppearance(int v) {
    }

    public void setItemTextColor(ColorStateList colorStateList0) {
    }

    public void setUpdateSuspended(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
    }

    class com.google.android.material.internal.NavigationMenuPresenter.1 implements View.OnClickListener {
        com.google.android.material.internal.NavigationMenuPresenter.1(NavigationMenuPresenter navigationMenuPresenter0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

}

