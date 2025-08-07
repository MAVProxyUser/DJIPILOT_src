package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public class SubMenuBuilder extends MenuBuilder implements SubMenu {
    private MenuItemImpl mItem;
    private MenuBuilder mParentMenu;

    public SubMenuBuilder(Context context0, MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public boolean collapseItemActionView(MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    boolean dispatchMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public boolean expandItemActionView(MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public String getActionViewStatesKey() {
        int v = this.mItem == null ? 0 : this.mItem.getItemId();
        return v == 0 ? null : "android:menu:actionviewstates:" + v;
    }

    @Override  // android.view.SubMenu
    public MenuItem getItem() {
        return this.mItem;
    }

    public Menu getParentMenu() {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public MenuBuilder getRootMenu() {
        return this.mParentMenu.getRootMenu();
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public boolean isGroupDividerEnabled() {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public boolean isQwertyMode() {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public boolean isShortcutsVisible() {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public void setCallback(Callback menuBuilder$Callback0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderIcon(int v) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable0) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderTitle(int v) {
        return (SubMenu)super.setHeaderTitleInt(v);
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence0) {
        return (SubMenu)super.setHeaderTitleInt(charSequence0);
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderView(View view0) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setIcon(int v) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.mParentMenu.setQwertyMode(z);
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder
    public void setShortcutsVisible(boolean z) {
        this.mParentMenu.setShortcutsVisible(z);
    }
}

