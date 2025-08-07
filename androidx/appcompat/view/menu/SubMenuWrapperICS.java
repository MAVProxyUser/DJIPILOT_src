package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.internal.view.SupportSubMenu;

class SubMenuWrapperICS extends MenuWrapperICS implements SubMenu {
    SubMenuWrapperICS(Context context0, SupportSubMenu supportSubMenu0) {
    }

    public SupportSubMenu Ll() {
    }

    @Override  // androidx.appcompat.view.menu.BaseWrapper
    public Object Sssssss() {
    }

    @Override  // android.view.SubMenu
    public void clearHeader() {
    }

    @Override  // android.view.SubMenu
    public MenuItem getItem() {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderIcon(int v) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable0) {
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderTitle(int v) {
        this.Ll().setHeaderTitle(v);
        return this;
    }

    @Override  // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence0) {
        this.Ll().setHeaderTitle(charSequence0);
        return this;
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
}

