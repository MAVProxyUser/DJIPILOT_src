package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.KeyEvent;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

public class ActionMenuItem implements SupportMenuItem {
    private static final int ENABLED;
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
    private static final int hf;
    private static final int hg;
    private static final int hh;
    private static final int hi;
    private static final int hj;
    private Context mContext;
    private int mFlags;
    private final int mId;
    private Intent mIntent;
    private CharSequence mTitle;

    public ActionMenuItem(Context context0, int v, int v1, int v2, int v3, CharSequence charSequence0) {
    }

    public SupportMenuItem Kkkkkkkkkkkkkkk(int v) {
    }

    public SupportMenuItem Kkkkkkkkkkkkkkkk(int v) {
    }

    private void QQOOOOO() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public ActionProvider QQOOOOOO() {
        return null;
    }

    public boolean QQOOOOOOO() {
        if(this.gY != null && (this.gY.onMenuItemClick(this))) {
            return true;
        }
        Intent intent0 = this.mIntent;
        if(intent0 != null) {
            this.mContext.startActivity(intent0);
            return true;
        }
        return false;
    }

    public ActionMenuItem Wwwwwwwwwwwwww(boolean z) {
    }

    public SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwww(View view0) {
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
        return false;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public boolean expandActionView() {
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
        return this.hb;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public PorterDuff.Mode getIconTintMode() {
    }

    @Override  // android.view.MenuItem
    public Intent getIntent() {
        return this.mIntent;
    }

    @Override  // android.view.MenuItem
    public int getItemId() {
    }

    @Override  // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public int getNumericModifiers() {
        return this.gT;
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return this.gS;
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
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
        return (this.mFlags & 16) != 0;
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
        this.gX = v;
        this.gW = ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, v);
        this.QQOOOOO();
        return this;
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
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1) {
        this.gS = c;
        this.gU = Character.toLowerCase(c1);
        return this;
    }

    @Override  // androidx.core.internal.view.SupportMenuItem
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
        this.gS = c;
        this.gT = KeyEvent.normalizeMetaState(v);
        this.gU = Character.toLowerCase(c1);
        this.gV = KeyEvent.normalizeMetaState(v1);
        return this;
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

