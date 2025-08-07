package com.dji.industry.pandora.uikit.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

public class ActionMenuItem implements SupportMenuItem {
    private int cgy;
    private int gQ;
    private Drawable gW;
    private View iW;
    private Context mContext;
    private boolean mEnable;
    private int mId;
    private CharSequence mTitle;
    private boolean mVisible;

    public ActionMenuItem(Context context0, int v, int v1, int v2, CharSequence charSequence0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public ActionProvider QQOOOOOO() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionProvider actionProvider0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean collapseActionView() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean expandActionView() {
    }

    @Override  // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        return null;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public View getActionView() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public int getAlphabeticModifiers() {
        return 0;
    }

    @Override  // android.view.MenuItem
    public char getAlphabeticShortcut() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public CharSequence getContentDescription() {
    }

    @Override  // android.view.MenuItem
    public int getGroupId() {
        return this.cgy;
    }

    @Override  // android.view.MenuItem
    public Drawable getIcon() {
        return this.gW;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public ColorStateList getIconTintList() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public PorterDuff.Mode getIconTintMode() {
    }

    @Override  // android.view.MenuItem
    public Intent getIntent() {
    }

    @Override  // android.view.MenuItem
    public int getItemId() {
    }

    @Override  // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public int getNumericModifiers() {
        return 0;
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return '\u0000';
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
        return this.gQ;
    }

    @Override  // android.view.MenuItem
    public SubMenu getSubMenu() {
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitle() {
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitleCondensed() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public CharSequence getTooltipText() {
    }

    @Override  // android.view.MenuItem
    public boolean hasSubMenu() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean isActionViewExpanded() {
    }

    @Override  // android.view.MenuItem
    public boolean isCheckable() {
    }

    @Override  // android.view.MenuItem
    public boolean isChecked() {
    }

    @Override  // android.view.MenuItem
    public boolean isEnabled() {
    }

    @Override  // android.view.MenuItem
    public boolean isVisible() {
        return this.mVisible;
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider0) {
        return this;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setActionView(int v) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setActionView(View view0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        return this;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setAlphabeticShortcut(char c, int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIntent(Intent intent0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setNumericShortcut(char c, int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public void setShowAsAction(int v) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setShowAsActionFlags(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence0) {
        this.mTitle = charSequence0;
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence0) {
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
    }
}

