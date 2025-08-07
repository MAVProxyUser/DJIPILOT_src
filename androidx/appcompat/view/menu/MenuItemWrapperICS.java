package androidx.appcompat.view.menu;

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
import android.widget.FrameLayout;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;
import java.lang.reflect.Method;

public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {
    class ActionProviderWrapper extends ActionProvider {
        final android.view.ActionProvider je;
        final MenuItemWrapperICS jf;

        public ActionProviderWrapper(MenuItemWrapperICS menuItemWrapperICS0, Context context0, android.view.ActionProvider actionProvider0) {
        }

        @Override  // androidx.core.view.ActionProvider
        public boolean hasSubMenu() {
        }

        @Override  // androidx.core.view.ActionProvider
        public View onCreateActionView() {
            return this.je.onCreateActionView();
        }

        @Override  // androidx.core.view.ActionProvider
        public boolean onPerformDefaultAction() {
        }

        @Override  // androidx.core.view.ActionProvider
        public void onPrepareSubMenu(SubMenu subMenu0) {
        }
    }

    static class CollapsibleActionViewWrapper extends FrameLayout implements CollapsibleActionView {
        final android.view.CollapsibleActionView jg;

        CollapsibleActionViewWrapper(View view0) {
        }

        View Llllll() {
        }

        @Override  // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewCollapsed() {
        }

        @Override  // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewExpanded() {
            this.jg.onActionViewExpanded();
        }
    }

    class OnActionExpandListenerWrapper extends BaseWrapper implements MenuItem.OnActionExpandListener {
        final MenuItemWrapperICS jf;

        OnActionExpandListenerWrapper(MenuItemWrapperICS menuItemWrapperICS0, MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
        }

        @Override  // android.view.MenuItem$OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem0) {
        }

        @Override  // android.view.MenuItem$OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem0) {
        }
    }

    class OnMenuItemClickListenerWrapper extends BaseWrapper implements MenuItem.OnMenuItemClickListener {
        final MenuItemWrapperICS jf;

        OnMenuItemClickListenerWrapper(MenuItemWrapperICS menuItemWrapperICS0, MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
        }

        @Override  // android.view.MenuItem$OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem0) {
        }
    }

    static final String LOG_TAG;
    private Method jd;

    MenuItemWrapperICS(Context context0, SupportMenuItem supportMenuItem0) {
    }

    public void Wwwwwwwwwwww(boolean z) {
    }

    ActionProviderWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.ActionProvider actionProvider0) {
        return new ActionProviderWrapper(this, this.mContext, actionProvider0);
    }

    @Override  // android.view.MenuItem
    public boolean collapseActionView() {
    }

    @Override  // android.view.MenuItem
    public boolean expandActionView() {
    }

    @Override  // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
    }

    @Override  // android.view.MenuItem
    public View getActionView() {
        View view0 = ((SupportMenuItem)this.hD).getActionView();
        return (view0 instanceof CollapsibleActionViewWrapper) ? ((CollapsibleActionViewWrapper)view0).Llllll() : view0;
    }

    @Override  // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return ((SupportMenuItem)this.hD).getAlphabeticModifiers();
    }

    @Override  // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return ((SupportMenuItem)this.hD).getAlphabeticShortcut();
    }

    @Override  // android.view.MenuItem
    public CharSequence getContentDescription() {
        return ((SupportMenuItem)this.hD).getContentDescription();
    }

    @Override  // android.view.MenuItem
    public int getGroupId() {
        return ((SupportMenuItem)this.hD).getGroupId();
    }

    @Override  // android.view.MenuItem
    public Drawable getIcon() {
    }

    @Override  // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return ((SupportMenuItem)this.hD).getIconTintList();
    }

    @Override  // android.view.MenuItem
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
    }

    @Override  // android.view.MenuItem
    public int getNumericModifiers() {
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return ((SupportMenuItem)this.hD).getNumericShortcut();
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
        return ((SupportMenuItem)this.hD).getOrder();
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

    @Override  // android.view.MenuItem
    public CharSequence getTooltipText() {
        return ((SupportMenuItem)this.hD).getTooltipText();
    }

    @Override  // android.view.MenuItem
    public boolean hasSubMenu() {
        return ((SupportMenuItem)this.hD).hasSubMenu();
    }

    @Override  // android.view.MenuItem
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
        return ((SupportMenuItem)this.hD).isVisible();
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionView(int v) {
        ((SupportMenuItem)this.hD).setActionView(v);
        View view0 = ((SupportMenuItem)this.hD).getActionView();
        if((view0 instanceof android.view.CollapsibleActionView)) {
            ((SupportMenuItem)this.hD).setActionView(new CollapsibleActionViewWrapper(view0));
        }
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionView(View view0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        ((SupportMenuItem)this.hD).setChecked(z);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(int v) {
        ((SupportMenuItem)this.hD).setIcon(v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setIntent(Intent intent0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int v) {
        ((SupportMenuItem)this.hD).setNumericShortcut(c, v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
    }

    @Override  // android.view.MenuItem
    public void setShowAsAction(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence0) {
        ((SupportMenuItem)this.hD).setTitle(charSequence0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
    }
}

