package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.ActionMode.Callback;
import androidx.appcompat.view.ActionMode;
import androidx.fragment.app.FragmentTransaction;

public abstract class ActionBar {
    public @interface DisplayOptions {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;

        public LayoutParams(int v) {
        }

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(int v, int v1, int v2) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(LayoutParams actionBar$LayoutParams0) {
        }
    }

    public @interface NavigationMode {
    }

    public interface OnMenuVisibilityListener {
        void onMenuVisibilityChanged(boolean arg1);
    }

    public interface OnNavigationListener {
        boolean onNavigationItemSelected(int arg1, long arg2);
    }

    public static abstract class Tab {
        public static final int INVALID_POSITION;

        public abstract Tab Wwwwwwwwwwwwwwww(int arg1);

        public abstract Tab Wwwwwwwwwwwwwwwww(int arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwww(int arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwww(int arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabListener arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence arg1);

        public abstract Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1);

        public abstract CharSequence getContentDescription();

        public abstract View getCustomView();

        public abstract Drawable getIcon();

        public abstract int getPosition();

        public abstract Object getTag();

        public abstract CharSequence getText();

        public abstract void select();
    }

    public interface TabListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, FragmentTransaction arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, FragmentTransaction arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, FragmentTransaction arg2);
    }

    public static final int DISPLAY_HOME_AS_UP;
    public static final int DISPLAY_SHOW_CUSTOM;
    public static final int DISPLAY_SHOW_HOME;
    public static final int DISPLAY_SHOW_TITLE;
    public static final int DISPLAY_USE_LOGO;
    public static final int NAVIGATION_MODE_LIST;
    public static final int NAVIGATION_MODE_STANDARD;
    public static final int NAVIGATION_MODE_TABS;

    public boolean Wwwwwwwwwwwwww() {
    }

    public boolean Wwwwwwwwwwwwwww() {
    }

    public boolean Wwwwwwwwwwwwwwww() {
    }

    public abstract Tab Wwwwwwwwwwwwwwwww();

    public abstract Tab Wwwwwwwwwwwwwwwwww();

    public abstract Tab Wwwwwwwwwwwwwwwwwwww(int arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuVisibilityListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    public ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback actionMode$Callback0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, LayoutParams arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter arg1, OnNavigationListener arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuVisibilityListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1);

    @Deprecated
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, int arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, int arg2, boolean arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab arg1, boolean arg2);

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyEvent keyEvent0) {
    }

    public boolean collapseActionView() {
    }

    public abstract View getCustomView();

    public abstract int getDisplayOptions();

    public float getElevation() {
    }

    public abstract int getHeight();

    public int getHideOffset() {
    }

    public abstract int getNavigationItemCount();

    public abstract int getNavigationMode();

    @Deprecated
    public abstract int getSelectedNavigationIndex();

    public abstract CharSequence getSubtitle();

    public abstract int getTabCount();

    public Context getThemedContext() {
    }

    public abstract CharSequence getTitle();

    public abstract void hide();

    public boolean isHideOnContentScrollEnabled() {
    }

    public abstract boolean isShowing();

    public boolean isTitleTruncated() {
    }

    public void onConfigurationChanged(Configuration configuration0) {
    }

    void onDestroy() {
    }

    public boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
    }

    public abstract void removeAllTabs();

    @Deprecated
    public abstract void removeTabAt(int arg1);

    boolean requestFocus() {
    }

    public abstract void setBackgroundDrawable(Drawable arg1);

    public abstract void setCustomView(int arg1);

    public abstract void setCustomView(View arg1);

    public abstract void setDisplayHomeAsUpEnabled(boolean arg1);

    public abstract void setDisplayOptions(int arg1);

    public abstract void setDisplayOptions(int arg1, int arg2);

    public abstract void setDisplayShowCustomEnabled(boolean arg1);

    public abstract void setDisplayShowHomeEnabled(boolean arg1);

    public abstract void setDisplayShowTitleEnabled(boolean arg1);

    public abstract void setDisplayUseLogoEnabled(boolean arg1);

    public void setElevation(float f) {
        if(f == 0.0f) {
            return;
        }
        throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
    }

    public void setHideOffset(int v) {
    }

    public void setHideOnContentScrollEnabled(boolean z) {
    }

    public void setHomeActionContentDescription(int v) {
    }

    public void setHomeActionContentDescription(CharSequence charSequence0) {
    }

    public void setHomeAsUpIndicator(int v) {
    }

    public void setHomeAsUpIndicator(Drawable drawable0) {
    }

    public void setHomeButtonEnabled(boolean z) {
    }

    public abstract void setIcon(int arg1);

    public abstract void setIcon(Drawable arg1);

    public abstract void setLogo(int arg1);

    public abstract void setLogo(Drawable arg1);

    public abstract void setNavigationMode(int arg1);

    public abstract void setSelectedNavigationItem(int arg1);

    public void setSplitBackgroundDrawable(Drawable drawable0) {
    }

    public void setStackedBackgroundDrawable(Drawable drawable0) {
    }

    public abstract void setSubtitle(int arg1);

    public abstract void setSubtitle(CharSequence arg1);

    public abstract void setTitle(int arg1);

    public abstract void setTitle(CharSequence arg1);

    public void setWindowTitle(CharSequence charSequence0) {
    }

    public abstract void show();
}

