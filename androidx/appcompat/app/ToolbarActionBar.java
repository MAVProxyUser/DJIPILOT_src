package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window.Callback;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar.OnMenuItemClickListener;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

class ToolbarActionBar extends ActionBar {
    final class ActionMenuPresenterCallback implements Callback {
        private boolean Ccccccc;
        final ToolbarActionBar cm;

        ActionMenuPresenterCallback(ToolbarActionBar toolbarActionBar0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
            if(this.cm.ce != null) {
                this.cm.ce.onMenuOpened(108, menuBuilder0);
                return true;
            }
            return false;
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }
    }

    final class MenuBuilderCallback implements androidx.appcompat.view.menu.MenuBuilder.Callback {
        final ToolbarActionBar cm;

        MenuBuilderCallback(ToolbarActionBar toolbarActionBar0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public void onMenuModeChange(MenuBuilder menuBuilder0) {
        }
    }

    class ToolbarCallbackWrapper extends WindowCallbackWrapper {
        final ToolbarActionBar cm;

        public ToolbarCallbackWrapper(ToolbarActionBar toolbarActionBar0, Window.Callback window$Callback0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public View onCreatePanelView(int v) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean onPreparePanel(int v, View view0, Menu menu0) {
        }
    }

    DecorToolbar cb;
    boolean cd;
    Window.Callback ce;
    private boolean cg;
    private boolean ch;
    private ArrayList ci;
    private final Runnable cj;
    private final OnMenuItemClickListener ck;

    ToolbarActionBar(Toolbar toolbar0, CharSequence charSequence0, Window.Callback window$Callback0) {
        this.ci = new ArrayList();
        this.cj = new Runnable() {
            final ToolbarActionBar cm;

            @Override
            public void run() {
            }
        };
        this.ck = new OnMenuItemClickListener() {
            final ToolbarActionBar cm;

            @Override  // androidx.appcompat.widget.Toolbar$OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem0) {
            }
        };
        this.cb = new ToolbarWidgetWrapper(toolbar0, false);
        this.ce = new ToolbarCallbackWrapper(this, window$Callback0);
        this.cb.setWindowCallback(this.ce);
        toolbar0.setOnMenuItemClickListener(this.ck);
        this.cb.setWindowTitle(charSequence0);
    }

    void Illllllllllllllllllllllll() {
    }

    public Window.Callback Illlllllllllllllllllllllll() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean Wwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean Wwwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean Wwwwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwwwwww(int v) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuVisibilityListener actionBar$OnMenuVisibilityListener0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams actionBar$LayoutParams0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter spinnerAdapter0, OnNavigationListener actionBar$OnNavigationListener0) {
        this.cb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerAdapter0, new NavItemSelectedListener(actionBar$OnNavigationListener0));
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuVisibilityListener actionBar$OnMenuVisibilityListener0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, int v, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean collapseActionView() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public View getCustomView() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getDisplayOptions() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public float getElevation() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getHeight() {
    }

    private Menu getMenu() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getNavigationItemCount() {
        return 0;
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getNavigationMode() {
        return 0;
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getSelectedNavigationIndex() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public CharSequence getSubtitle() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getTabCount() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Context getThemedContext() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public CharSequence getTitle() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void hide() {
        this.cb.setVisibility(8);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean isShowing() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean isTitleTruncated() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    void onDestroy() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void removeAllTabs() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void removeTabAt(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean requestFocus() {
        ViewGroup viewGroup0 = this.cb.D();
        if(viewGroup0 != null && !viewGroup0.hasFocus()) {
            viewGroup0.requestFocus();
            return true;
        }
        return false;
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setCustomView(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setCustomView(View view0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, new LayoutParams(-2, -2));
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayHomeAsUpEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayOptions(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayOptions(int v, int v1) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayShowCustomEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayShowHomeEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayShowTitleEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setDisplayUseLogoEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setElevation(float f) {
        ViewCompat.Wwwwwwwwwwwwwwwwwwwww(this.cb.D(), f);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHomeActionContentDescription(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHomeActionContentDescription(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHomeAsUpIndicator(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHomeAsUpIndicator(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setIcon(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setIcon(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setLogo(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setLogo(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setNavigationMode(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setSelectedNavigationItem(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setSplitBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setStackedBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setSubtitle(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setTitle(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setWindowTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void show() {
    }
}

