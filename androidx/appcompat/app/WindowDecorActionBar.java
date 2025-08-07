package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class WindowDecorActionBar extends ActionBar implements ActionBarVisibilityCallback {
    public class ActionModeImpl extends ActionMode implements Callback {
        final WindowDecorActionBar dB;
        private final Context dC;
        private final MenuBuilder dD;
        private androidx.appcompat.view.ActionMode.Callback dE;
        private WeakReference dF;

        public ActionModeImpl(WindowDecorActionBar windowDecorActionBar0, Context context0, androidx.appcompat.view.ActionMode.Callback actionMode$Callback0) {
        }

        public boolean Illlllll() {
            boolean z;
            this.dD.stopDispatchingItemsChanged();
            try {
                z = this.dE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dD);
            }
            catch(Throwable throwable0) {
                this.dD.startDispatchingItemsChanged();
                throw throwable0;
            }
            this.dD.startDispatchingItemsChanged();
            return z;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubMenuBuilder subMenuBuilder0) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void finish() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public View getCustomView() {
            return this.dF == null ? null : ((View)this.dF.get());
        }

        @Override  // androidx.appcompat.view.ActionMode
        public Menu getMenu() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public MenuInflater getMenuInflater() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public CharSequence getSubtitle() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public CharSequence getTitle() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void invalidate() {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public boolean isTitleOptional() {
        }

        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public void onMenuModeChange(MenuBuilder menuBuilder0) {
            if(this.dE == null) {
                return;
            }
            this.invalidate();
            this.dB.cW.showOverflowMenu();
        }

        public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setCustomView(View view0) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setSubtitle(int v) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setSubtitle(CharSequence charSequence0) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setTitle(int v) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setTitle(CharSequence charSequence0) {
        }

        @Override  // androidx.appcompat.view.ActionMode
        public void setTitleOptionalHint(boolean z) {
            super.setTitleOptionalHint(z);
            this.dB.cW.setTitleOptional(z);
        }
    }

    public class TabImpl extends Tab {
        private Drawable O0000000;
        final WindowDecorActionBar dB;
        private TabListener dG;
        private Object dH;
        private CharSequence dI;
        private CharSequence dJ;
        private View dK;
        private int mPosition;

        public TabImpl(WindowDecorActionBar windowDecorActionBar0) {
        }

        public TabListener Illllll() {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
            this.O0000000 = drawable0;
            if(this.mPosition >= 0) {
                this.dB.cY.Illlllllllllllllll(this.mPosition);
            }
            return this;
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            this.dK = view0;
            if(this.mPosition >= 0) {
                this.dB.cY.Illlllllllllllllll(this.mPosition);
            }
            return this;
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabListener actionBar$TabListener0) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Tab Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public CharSequence getContentDescription() {
            return this.dJ;
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public View getCustomView() {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Drawable getIcon() {
            return this.O0000000;
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public int getPosition() {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public Object getTag() {
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public CharSequence getText() {
            return this.dI;
        }

        @Override  // androidx.appcompat.app.ActionBar$Tab
        public void select() {
        }

        public void setPosition(int v) {
        }
    }

    static final boolean $assertionsDisabled;
    private static final int INVALID_POSITION;
    private static final String TAG;
    private static final Interpolator cR;
    private static final Interpolator cS;
    private Context cT;
    ActionBarOverlayLayout cU;
    ActionBarContainer cV;
    ActionBarContextView cW;
    View cX;
    ScrollingTabContainerView cY;
    private ArrayList cZ;
    DecorToolbar cb;
    private boolean ch;
    private ArrayList ci;
    final ViewPropertyAnimatorUpdateListener dA;
    private TabImpl da;
    private int dd;
    private boolean de;
    ActionModeImpl dg;
    ActionMode dh;
    androidx.appcompat.view.ActionMode.Callback di;
    private static final long dj;
    private static final long dk;
    private boolean dl;
    private int dm;
    boolean do;
    boolean dq;
    boolean dr;
    private boolean dt;
    private boolean du;
    ViewPropertyAnimatorCompatSet dv;
    private boolean dw;
    boolean dx;
    final ViewPropertyAnimatorListener dy;
    final ViewPropertyAnimatorListener dz;
    private Activity mActivity;
    Context mContext;
    private Dialog mDialog;

    static {
    }

    public WindowDecorActionBar(Activity activity0, boolean z) {
    }

    public WindowDecorActionBar(Dialog dialog0) {
    }

    public WindowDecorActionBar(View view0) {
    }

    public boolean Illllllll() {
    }

    public boolean Illlllllll() {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void Illllllllll() {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void Illlllllllll() {
    }

    private boolean Illllllllllll() {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void Illlllllllllll() {
    }

    private void Illllllllllllll() {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void Illlllllllllllll() {
    }

    private void Illllllllllllllll() {
    }

    private void Illlllllllllllllll() {
    }

    void Illllllllllllllllll() {
    }

    private void Illlllllllllllllllll() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwww() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwwww() {
    }

    public void Wwwwwwwwwwwwwwwwww(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwww(boolean z) {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet0 = this.dv;
        if(viewPropertyAnimatorCompatSet0 != null) {
            viewPropertyAnimatorCompatSet0.cancel();
        }
        if(this.dm == 0 && ((this.dw) || (z))) {
            this.cV.setAlpha(1.0f);
            this.cV.setTransitioning(true);
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet1 = new ViewPropertyAnimatorCompatSet();
            float f = (float)(-this.cV.getHeight());
            if(z) {
                int[] arr_v = {0, 0};
                this.cV.getLocationInWindow(arr_v);
                f -= (float)arr_v[1];
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0 = ViewCompat.Kkkk(this.cV).Wwwwwwwwwwwwwwww(f);
            viewPropertyAnimatorCompat0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dA);
            viewPropertyAnimatorCompatSet1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewPropertyAnimatorCompat0);
            if(this.do) {
                View view0 = this.cX;
                if(view0 != null) {
                    viewPropertyAnimatorCompatSet1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewCompat.Kkkk(view0).Wwwwwwwwwwwwwwww(f));
                }
            }
            viewPropertyAnimatorCompatSet1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowDecorActionBar.cR);
            viewPropertyAnimatorCompatSet1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xFAL);
            viewPropertyAnimatorCompatSet1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dy);
            this.dv = viewPropertyAnimatorCompatSet1;
            viewPropertyAnimatorCompatSet1.start();
            return;
        }
        this.dy.Wwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public Tab Wwwwwwwwwwwwwwwwwwww(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void Wwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private DecorToolbar Wwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
        int v = -1;
        if(this.getNavigationMode() != 2) {
            if(actionBar$Tab0 != null) {
                v = actionBar$Tab0.getPosition();
            }
            this.dd = v;
            return;
        }
        FragmentTransaction fragmentTransaction0 = !(this.mActivity instanceof FragmentActivity) || (this.cb.D().isInEditMode()) ? null : ((FragmentActivity)this.mActivity).getSupportFragmentManager().jY().jK();
        TabImpl windowDecorActionBar$TabImpl0 = this.da;
        if(windowDecorActionBar$TabImpl0 != actionBar$Tab0) {
            ScrollingTabContainerView scrollingTabContainerView0 = this.cY;
            if(actionBar$Tab0 != null) {
                v = actionBar$Tab0.getPosition();
            }
            scrollingTabContainerView0.setTabSelected(v);
            TabImpl windowDecorActionBar$TabImpl1 = this.da;
            if(windowDecorActionBar$TabImpl1 != null) {
                windowDecorActionBar$TabImpl1.Illllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.da, fragmentTransaction0);
            }
            this.da = (TabImpl)actionBar$Tab0;
            TabImpl windowDecorActionBar$TabImpl2 = this.da;
            if(windowDecorActionBar$TabImpl2 != null) {
                windowDecorActionBar$TabImpl2.Illllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.da, fragmentTransaction0);
            }
        }
        else if(windowDecorActionBar$TabImpl0 != null) {
            windowDecorActionBar$TabImpl0.Illllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.da, fragmentTransaction0);
            this.cY.animateToTab(actionBar$Tab0.getPosition());
        }
        if(fragmentTransaction0 != null && !fragmentTransaction0.isEmpty()) {
            fragmentTransaction0.commit();
        }
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuVisibilityListener actionBar$OnMenuVisibilityListener0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode.Callback actionMode$Callback0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams actionBar$LayoutParams0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter spinnerAdapter0, OnNavigationListener actionBar$OnNavigationListener0) {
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
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tab actionBar$Tab0, boolean z) {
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
        return ViewCompat.Illlllllllllllllllllll(this.cV);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getHeight() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getHideOffset() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getNavigationItemCount() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getNavigationMode() {
        return this.cb.getNavigationMode();
    }

    @Override  // androidx.appcompat.app.ActionBar
    public int getSelectedNavigationIndex() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public CharSequence getSubtitle() {
        return this.cb.getSubtitle();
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
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean isHideOnContentScrollEnabled() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean isShowing() {
        int v = this.getHeight();
        return (this.du) && (v == 0 || this.getHideOffset() < v);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean isTitleTruncated() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
    public void onWindowVisibilityChanged(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void removeAllTabs() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void removeTabAt(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public boolean requestFocus() {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setCustomView(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setCustomView(View view0) {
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
        this.setDisplayOptions(((int)z), 1);
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setElevation(float f) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHideOffset(int v) {
    }

    @Override  // androidx.appcompat.app.ActionBar
    public void setHideOnContentScrollEnabled(boolean z) {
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

    class androidx.appcompat.app.WindowDecorActionBar.3 implements ViewPropertyAnimatorUpdateListener {
        final WindowDecorActionBar dB;

        androidx.appcompat.app.WindowDecorActionBar.3(WindowDecorActionBar windowDecorActionBar0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorUpdateListener
        public void Wwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }
    }


    class androidx.appcompat.app.WindowDecorActionBar.1 extends ViewPropertyAnimatorListenerAdapter {
        final WindowDecorActionBar dB;

        androidx.appcompat.app.WindowDecorActionBar.1(WindowDecorActionBar windowDecorActionBar0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }
    }


    class androidx.appcompat.app.WindowDecorActionBar.2 extends ViewPropertyAnimatorListenerAdapter {
        final WindowDecorActionBar dB;

        androidx.appcompat.app.WindowDecorActionBar.2(WindowDecorActionBar windowDecorActionBar0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            this.dB.dv = null;
            this.dB.cV.requestLayout();
        }
    }

}

