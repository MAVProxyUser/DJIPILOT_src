package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenu;

class MenuWrapperICS extends BaseMenuWrapper implements Menu {
    MenuWrapperICS(Context context0, SupportMenu supportMenu0) {
    }

    @Override  // android.view.Menu
    public MenuItem add(int v) {
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public MenuItem add(CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public int addIntentOptions(int v, int v1, int v2, ComponentName componentName0, Intent[] arr_intent, Intent intent0, int v3, MenuItem[] arr_menuItem) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SupportMenu)this.hD).addSubMenu(v));
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, CharSequence charSequence0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SupportMenu)this.hD).addSubMenu(v, v1, v2, charSequence0));
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence0) {
    }

    @Override  // android.view.Menu
    public void clear() {
    }

    @Override  // android.view.Menu
    public void close() {
    }

    @Override  // android.view.Menu
    public MenuItem findItem(int v) {
    }

    @Override  // android.view.Menu
    public MenuItem getItem(int v) {
    }

    @Override  // android.view.Menu
    public boolean hasVisibleItems() {
    }

    @Override  // android.view.Menu
    public boolean isShortcutKey(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.Menu
    public boolean performIdentifierAction(int v, int v1) {
        return ((SupportMenu)this.hD).performIdentifierAction(v, v1);
    }

    @Override  // android.view.Menu
    public boolean performShortcut(int v, KeyEvent keyEvent0, int v1) {
    }

    @Override  // android.view.Menu
    public void removeGroup(int v) {
    }

    @Override  // android.view.Menu
    public void removeItem(int v) {
    }

    @Override  // android.view.Menu
    public void setGroupCheckable(int v, boolean z, boolean z1) {
    }

    @Override  // android.view.Menu
    public void setGroupEnabled(int v, boolean z) {
    }

    @Override  // android.view.Menu
    public void setGroupVisible(int v, boolean z) {
    }

    @Override  // android.view.Menu
    public void setQwertyMode(boolean z) {
    }

    @Override  // android.view.Menu
    public int size() {
    }
}

