package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem;
import android.view.View;
import androidx.core.internal.view.SupportMenuItem;

public final class MenuItemCompat {
    public interface OnActionExpandListener {
        boolean onMenuItemActionCollapse(MenuItem arg1);

        boolean onMenuItemActionExpand(MenuItem arg1);
    }

    public static final int SHOW_AS_ACTION_ALWAYS;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW;
    public static final int SHOW_AS_ACTION_IF_ROOM;
    public static final int SHOW_AS_ACTION_NEVER;
    public static final int SHOW_AS_ACTION_WITH_TEXT;
    private static final String TAG;

    public static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        if((menuItem0 instanceof SupportMenuItem)) {
            return ((SupportMenuItem)menuItem0).getIconTintMode();
        }
        return Build.VERSION.SDK_INT < 26 ? null : menuItem0.getIconTintMode();
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        if((menuItem0 instanceof SupportMenuItem)) {
            return ((SupportMenuItem)menuItem0).getAlphabeticModifiers();
        }
        return Build.VERSION.SDK_INT < 26 ? 0 : menuItem0.getAlphabeticModifiers();
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    @Deprecated
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        return menuItem0.collapseActionView();
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static ActionProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    public static MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, char c, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, CharSequence charSequence0) {
        if((menuItem0 instanceof SupportMenuItem)) {
            ((SupportMenuItem)menuItem0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0);
            return;
        }
        if(Build.VERSION.SDK_INT >= 26) {
            menuItem0.setTooltipText(charSequence0);
        }
    }

    public static MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
    }

    public static MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, ActionProvider actionProvider0) {
    }

    @Deprecated
    public static MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, OnActionExpandListener menuItemCompat$OnActionExpandListener0) {
        return menuItem0.setOnActionExpandListener(new MenuItem.OnActionExpandListener(menuItemCompat$OnActionExpandListener0) {
            final OnActionExpandListener XO;

            @Override  // android.view.MenuItem$OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem0) {
            }

            @Override  // android.view.MenuItem$OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem0) {
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, char c, char c1, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, char c, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, PorterDuff.Mode porterDuff$Mode0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, CharSequence charSequence0) {
    }
}

