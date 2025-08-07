package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView.ItemView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.widget.TextViewCompat;

public class BottomNavigationItemView extends FrameLayout implements ItemView {
    private static final int[] CHECKED_STATE_SET;
    public static final int INVALID_ITEM_POSITION;
    private final int defaultMargin;
    private ImageView icon;
    private ColorStateList iconTint;
    private boolean isShifting;
    private MenuItemImpl itemData;
    private int itemPosition;
    private int labelVisibilityMode;
    private final TextView largeLabel;
    private float scaleDownFactor;
    private float scaleUpFactor;
    private float shiftAmount;
    private final TextView smallLabel;

    static {
        BottomNavigationItemView.CHECKED_STATE_SET = new int[]{0x10100A0};
    }

    public BottomNavigationItemView(Context context0) {
    }

    public BottomNavigationItemView(Context context0, AttributeSet attributeSet0) {
    }

    public BottomNavigationItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void calculateTextScaleFactors(float f, float f1) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public MenuItemImpl getItemData() {
    }

    public int getItemPosition() {
        return this.itemPosition;
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void initialize(MenuItemImpl menuItemImpl0, int v) {
        this.itemData = menuItemImpl0;
        this.setCheckable(menuItemImpl0.isCheckable());
        this.setChecked(menuItemImpl0.isChecked());
        this.setEnabled(menuItemImpl0.isEnabled());
        this.setIcon(menuItemImpl0.getIcon());
        this.setTitle(menuItemImpl0.getTitle());
        this.setId(menuItemImpl0.getItemId());
        if(!TextUtils.isEmpty(menuItemImpl0.getContentDescription())) {
            this.setContentDescription(menuItemImpl0.getContentDescription());
        }
        TooltipCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, menuItemImpl0.getTooltipText());
        this.setVisibility((menuItemImpl0.isVisible() ? 0 : 8));
    }

    @Override  // android.view.ViewGroup
    public int[] onCreateDrawableState(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean prefersCondensedTitle() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setCheckable(boolean z) {
        this.refreshDrawableState();
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setChecked(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView, android.view.View
    public void setEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setIcon(Drawable drawable0) {
    }

    public void setIconSize(int v) {
    }

    public void setIconTintList(ColorStateList colorStateList0) {
    }

    public void setItemBackground(int v) {
    }

    public void setItemBackground(Drawable drawable0) {
    }

    public void setItemPosition(int v) {
    }

    public void setLabelVisibilityMode(int v) {
    }

    public void setShifting(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearanceActive(int v) {
        TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.largeLabel, v);
        this.calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
    }

    public void setTextAppearanceInactive(int v) {
    }

    public void setTextColor(ColorStateList colorStateList0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setTitle(CharSequence charSequence0) {
    }

    private void setViewLayoutParams(View view0, int v, int v1) {
    }

    private void setViewValues(View view0, float f, float f1, int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean showsIcon() {
    }
}

