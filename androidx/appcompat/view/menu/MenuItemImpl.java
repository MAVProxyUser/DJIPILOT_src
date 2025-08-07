package androidx.appcompat.view.menu;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug.CapturedViewProperty;
import androidx.appcompat.R.string;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider.VisibilityListener;
import androidx.core.view.ActionProvider;

public final class MenuItemImpl implements SupportMenuItem {
    private static final int ENABLED;
    private static final String TAG;
    MenuBuilder dD;
    private final int gO;
    private final int gP;
    private final int gQ;
    private CharSequence gR;
    private char gS;
    private int gT;
    private char gU;
    private int gV;
    private Drawable gW;
    private int gX;
    private MenuItem.OnMenuItemClickListener gY;
    private CharSequence gZ;
    private CharSequence ha;
    private ColorStateList hb;
    private PorterDuff.Mode hc;
    private boolean hd;
    private boolean he;
    static final int hf;
    private static final int hg;
    private static final int hh;
    private static final int hi;
    private static final int hj;
    private static final int iQ;
    private SubMenuBuilder iR;
    private Runnable iS;
    private boolean iT;
    private static final int iU;
    private int iV;
    private View iW;
    private ActionProvider iX;
    private MenuItem.OnActionExpandListener iY;
    private boolean iZ;
    private ContextMenu.ContextMenuInfo jb;
    private int mFlags;
    private final int mId;
    private Intent mIntent;
    private CharSequence mTitle;

    MenuItemImpl(MenuBuilder menuBuilder0, int v, int v1, int v2, int v3, CharSequence charSequence0, int v4) {
    }

    public SupportMenuItem Kkkkkkkkkkkkkkk(int v) {
    }

    public SupportMenuItem Kkkkkkkkkkkkkkkk(int v) {
    }

    public boolean Lllllll() {
    }

    public boolean Llllllll() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean Lllllllll() {
    }

    public boolean Llllllllll() {
    }

    public boolean Lllllllllll() {
    }

    public void Llllllllllll() {
    }

    public boolean Ooo() {
        return (this.mFlags & 4) != 0;
    }

    boolean Oooo() {
    }

    String Ooooo() {
        int v = this.Oooooo();
        if(v == 0) {
            return "";
        }
        Resources resources0 = this.dD.getContext().getResources();
        StringBuilder stringBuilder0 = new StringBuilder();
        if(ViewConfiguration.get(this.dD.getContext()).hasPermanentMenuKey()) {
            stringBuilder0.append(resources0.getString(string.abc_prepend_shortcut_label));
        }
        int v1 = this.dD.isQwertyMode() ? this.gV : this.gT;
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 0x10000, resources0.getString(string.abc_menu_meta_shortcut_label));
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 0x1000, resources0.getString(string.abc_menu_ctrl_shortcut_label));
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 2, resources0.getString(string.abc_menu_alt_shortcut_label));
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 1, resources0.getString(string.abc_menu_shift_shortcut_label));
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 4, resources0.getString(string.abc_menu_sym_shortcut_label));
        MenuItemImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, v1, 8, resources0.getString(string.abc_menu_function_shortcut_label));
        switch(v) {
            case 8: {
                stringBuilder0.append(resources0.getString(string.abc_menu_delete_shortcut_label));
                return stringBuilder0.toString();
            }
            case 10: {
                stringBuilder0.append(resources0.getString(string.abc_menu_enter_shortcut_label));
                return stringBuilder0.toString();
            }
            case 0x20: {
                stringBuilder0.append(resources0.getString(string.abc_menu_space_shortcut_label));
                return stringBuilder0.toString();
            }
            default: {
                stringBuilder0.append(((char)v));
                return stringBuilder0.toString();
            }
        }
    }

    char Oooooo() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public ActionProvider QQOOOOOO() {
    }

    public boolean QQOOOOOOO() {
    }

    public void Wwwwwwww(boolean z) {
    }

    public void Wwwwwwwww(boolean z) {
    }

    boolean Wwwwwwwwww(boolean z) {
        int v = this.mFlags;
        this.mFlags = (z ? 0 : 8) | v & -9;
        return v != this.mFlags;
    }

    void Wwwwwwwwwww(boolean z) {
        int v = this.mFlags;
        this.mFlags = (z ? 2 : 0) | v & -3;
        if(v != this.mFlags) {
            this.dD.onItemsChanged(false);
        }
    }

    public void Wwwwwwwwwwww(boolean z) {
    }

    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwww(View view0) {
        this.iW = view0;
        this.iX = null;
        if(view0 != null && view0.getId() == -1) {
            int v = this.mId;
            if(v > 0) {
                view0.setId(v);
            }
        }
        this.dD.onItemActionRequestChanged(this);
        return this;
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubMenuBuilder subMenuBuilder0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, int v, int v1, String s) {
    }

    public MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionProvider actionProvider0) {
        ActionProvider actionProvider1 = this.iX;
        if(actionProvider1 != null) {
            actionProvider1.reset();
        }
        this.iW = null;
        this.iX = actionProvider0;
        this.dD.onItemsChanged(true);
        ActionProvider actionProvider2 = this.iX;
        if(actionProvider2 != null) {
            actionProvider2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VisibilityListener() {
                final MenuItemImpl jc;

                @Override  // androidx.core.view.ActionProvider$VisibilityListener
                public void onActionProviderVisibilityChanged(boolean z) {
                }
            });
        }
        return this;
    }

    CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemView menuView$ItemView0) {
        return menuView$ItemView0 == null || !menuView$ItemView0.prefersCondensedTitle() ? this.getTitle() : this.getTitleCondensed();
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean collapseActionView() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean expandActionView() {
        if(!this.Lllllll()) {
            return false;
        }
        return this.iY == null || (this.iY.onMenuItemActionExpand(this)) ? this.dD.expandItemActionView(this) : false;
    }

    @Override  // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public View getActionView() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public int getAlphabeticModifiers() {
    }

    @Override  // android.view.MenuItem
    public char getAlphabeticShortcut() {
    }

    Runnable getCallback() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public CharSequence getContentDescription() {
    }

    @Override  // android.view.MenuItem
    public int getGroupId() {
    }

    @Override  // android.view.MenuItem
    public Drawable getIcon() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public ColorStateList getIconTintList() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.hc;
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

    @Override  // androidx.core.internal.view.SupportMenuItem
    public int getNumericModifiers() {
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return this.gS;
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
    }

    public int getOrdering() {
        return this.gQ;
    }

    @Override  // android.view.MenuItem
    public SubMenu getSubMenu() {
    }

    @Override  // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.mTitle;
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitleCondensed() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public CharSequence getTooltipText() {
    }

    @Override  // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.iR != null;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean isActionViewExpanded() {
    }

    @Override  // android.view.MenuItem
    public boolean isCheckable() {
    }

    @Override  // android.view.MenuItem
    public boolean isChecked() {
        return (this.mFlags & 2) == 2;
    }

    @Override  // android.view.MenuItem
    public boolean isEnabled() {
    }

    @Override  // android.view.MenuItem
    public boolean isVisible() {
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider0) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setActionView(int v) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setActionView(View view0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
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
        this.hb = colorStateList0;
        this.hd = true;
        this.iT = true;
        this.dD.onItemsChanged(false);
        return this;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.hc = porterDuff$Mode0;
        this.he = true;
        this.iT = true;
        this.dD.onItemsChanged(false);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIntent(Intent intent0) {
        this.mIntent = intent0;
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setNumericShortcut(char c, int v) {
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

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public void setShowAsAction(int v) {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setShowAsActionFlags(int v) {
        return this.Kkkkkkkkkkkkkkk(v);
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(int v) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence0) {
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

    public boolean shouldShowIcon() {
    }

    @Override
    public String toString() {
    }
}

