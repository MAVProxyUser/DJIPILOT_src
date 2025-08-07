package androidx.core.internal.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.ActionProvider;

public interface SupportMenuItem extends MenuItem {
    public static final int SHOW_AS_ACTION_ALWAYS;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW;
    public static final int SHOW_AS_ACTION_IF_ROOM;
    public static final int SHOW_AS_ACTION_NEVER;
    public static final int SHOW_AS_ACTION_WITH_TEXT;

    boolean Lllllllll();

    ActionProvider QQOOOOOO();

    SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence arg1);

    SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence arg1);

    SupportMenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionProvider arg1);

    @Override  // android.view.MenuItem
    boolean collapseActionView();

    @Override  // android.view.MenuItem
    boolean expandActionView();

    @Override  // android.view.MenuItem
    View getActionView();

    @Override  // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override  // android.view.MenuItem
    CharSequence getContentDescription();

    @Override  // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override  // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override  // android.view.MenuItem
    int getNumericModifiers();

    @Override  // android.view.MenuItem
    CharSequence getTooltipText();

    boolean gx();

    @Override  // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override  // android.view.MenuItem
    MenuItem setActionView(int arg1);

    @Override  // android.view.MenuItem
    MenuItem setActionView(View arg1);

    @Override  // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char arg1, int arg2);

    @Override  // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList arg1);

    @Override  // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode arg1);

    @Override  // android.view.MenuItem
    MenuItem setNumericShortcut(char arg1, int arg2);

    @Override  // android.view.MenuItem
    MenuItem setShortcut(char arg1, char arg2, int arg3, int arg4);

    @Override  // android.view.MenuItem
    void setShowAsAction(int arg1);

    @Override  // android.view.MenuItem
    MenuItem setShowAsActionFlags(int arg1);
}

