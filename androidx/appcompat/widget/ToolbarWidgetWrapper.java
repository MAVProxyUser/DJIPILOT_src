package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.Window.Callback;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.id;
import androidx.appcompat.R.styleable;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

public class ToolbarWidgetWrapper implements DecorToolbar {
    private Drawable O0000000;
    private static final String TAG;
    Window.Callback ce;
    private View dK;
    private ActionMenuPresenter jy;
    private CharSequence mSubtitle;
    CharSequence mTitle;
    Toolbar mToolbar;
    private static final int tJ;
    private static final long tK;
    private int tL;
    private View tM;
    private Spinner tN;
    private Drawable tO;
    private Drawable tP;
    private boolean tQ;
    private CharSequence tR;
    boolean tS;
    private int tT;
    private int tU;
    private Drawable tV;

    public ToolbarWidgetWrapper(Toolbar toolbar0, boolean z) {
    }

    public ToolbarWidgetWrapper(Toolbar toolbar0, boolean z, int v, int v1) {
        this.tT = 0;
        this.tU = 0;
        this.mToolbar = toolbar0;
        this.mTitle = toolbar0.getTitle();
        this.mSubtitle = toolbar0.getSubtitle();
        this.tQ = this.mTitle != null;
        this.tP = toolbar0.getNavigationIcon();
        TintTypedArray tintTypedArray0 = TintTypedArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(toolbar0.getContext(), null, styleable.ActionBar, attr.actionBarStyle, 0);
        this.tV = tintTypedArray0.getDrawable(styleable.ActionBar_homeAsUpIndicator);
        if(z) {
            CharSequence charSequence0 = tintTypedArray0.getText(styleable.ActionBar_title);
            if(!TextUtils.isEmpty(charSequence0)) {
                this.setTitle(charSequence0);
            }
            CharSequence charSequence1 = tintTypedArray0.getText(styleable.ActionBar_subtitle);
            if(!TextUtils.isEmpty(charSequence1)) {
                this.setSubtitle(charSequence1);
            }
            Drawable drawable0 = tintTypedArray0.getDrawable(styleable.ActionBar_logo);
            if(drawable0 != null) {
                this.setLogo(drawable0);
            }
            Drawable drawable1 = tintTypedArray0.getDrawable(styleable.ActionBar_icon);
            if(drawable1 != null) {
                this.setIcon(drawable1);
            }
            if(this.tP == null) {
                Drawable drawable2 = this.tV;
                if(drawable2 != null) {
                    this.setNavigationIcon(drawable2);
                }
            }
            this.setDisplayOptions(tintTypedArray0.getInt(styleable.ActionBar_displayOptions, 0));
            int v2 = tintTypedArray0.getResourceId(styleable.ActionBar_customNavigationLayout, 0);
            if(v2 != 0) {
                this.setCustomView(LayoutInflater.from(this.mToolbar.getContext()).inflate(v2, this.mToolbar, false));
                this.setDisplayOptions(this.tL | 16);
            }
            int v3 = tintTypedArray0.getLayoutDimension(styleable.ActionBar_height, 0);
            if(v3 > 0) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.mToolbar.getLayoutParams();
                viewGroup$LayoutParams0.height = v3;
                this.mToolbar.setLayoutParams(viewGroup$LayoutParams0);
            }
            int v4 = tintTypedArray0.getDimensionPixelOffset(styleable.ActionBar_contentInsetStart, -1);
            int v5 = tintTypedArray0.getDimensionPixelOffset(styleable.ActionBar_contentInsetEnd, -1);
            if(v4 >= 0 || v5 >= 0) {
                this.mToolbar.setContentInsetsRelative(Math.max(v4, 0), Math.max(v5, 0));
            }
            int v6 = tintTypedArray0.getResourceId(styleable.ActionBar_titleTextStyle, 0);
            if(v6 != 0) {
                this.mToolbar.setTitleTextAppearance(this.mToolbar.getContext(), v6);
            }
            int v7 = tintTypedArray0.getResourceId(styleable.ActionBar_subtitleTextStyle, 0);
            if(v7 != 0) {
                this.mToolbar.setSubtitleTextAppearance(this.mToolbar.getContext(), v7);
            }
            int v8 = tintTypedArray0.getResourceId(styleable.ActionBar_popupTheme, 0);
            if(v8 != 0) {
                this.mToolbar.setPopupTheme(v8);
            }
        }
        else {
            this.tL = this.aw();
        }
        tintTypedArray0.recycle();
        this.Illllllllllllllllllll(v);
        this.tR = this.mToolbar.getNavigationContentDescription();
        this.mToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            final ActionMenuItem tW;
            final ToolbarWidgetWrapper tX;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public ViewGroup D() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void E() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void F() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int G() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int H() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean Illllllll() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean Illlllllll() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Illllllllllllllllllll(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Illlllllllllllllllllll(int v) {
        Spinner spinner0 = this.tN;
        if(spinner0 != null) {
            spinner0.setSelection(v);
            return;
        }
        throw new IllegalStateException("Can\'t set dropdown selected position without an adapter");
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Kkkkkkkkk(int v) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, 200L);
        if(viewPropertyAnimatorCompat0 != null) {
            viewPropertyAnimatorCompat0.start();
        }
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean O000() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Wwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {

        class androidx.appcompat.widget.ToolbarWidgetWrapper.2 extends ViewPropertyAnimatorListenerAdapter {
            private boolean jC;
            final ToolbarWidgetWrapper tX;
            final int tY;

            androidx.appcompat.widget.ToolbarWidgetWrapper.2(ToolbarWidgetWrapper toolbarWidgetWrapper0, int v) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }

    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Callback menuPresenter$Callback0) {
        if(this.jy == null) {
            this.jy = new ActionMenuPresenter(this.mToolbar.getContext());
            this.jy.setId(id.action_menu_presenter);
        }
        this.jy.setCallback(menuPresenter$Callback0);
        this.mToolbar.setMenu(((MenuBuilder)menu0), this.jy);
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter spinnerAdapter0, AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollingTabContainerView scrollingTabContainerView0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void Xxxxxxxxxx() {
    }

    private void aA() {
    }

    private int aw() {
    }

    private void ax() {
        Drawable drawable0;
        int v = this.tL;
        if((v & 2) == 0) {
            drawable0 = null;
        }
        else if((v & 1) != 0) {
            drawable0 = this.tO;
            if(drawable0 == null) {
                drawable0 = this.O0000000;
            }
        }
        else {
            drawable0 = this.O0000000;
        }
        this.mToolbar.setLogo(drawable0);
    }

    private void ay() {
    }

    private void az() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean canShowOverflowMenu() {
        return this.mToolbar.canShowOverflowMenu();
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void collapseActionView() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void dismissPopupMenus() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public Context getContext() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public View getCustomView() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int getDisplayOptions() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int getHeight() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public Menu getMenu() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int getNavigationMode() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public CharSequence getSubtitle() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public CharSequence getTitle() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public int getVisibility() {
        return this.mToolbar.getVisibility();
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean hasExpandedActionView() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean hideOverflowMenu() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean isOverflowMenuShowPending() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean isOverflowMenuShowing() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean isTitleTruncated() {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void restoreHierarchyState(SparseArray sparseArray0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void saveHierarchyState(SparseArray sparseArray0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setCollapsible(boolean z) {
        this.mToolbar.setCollapsible(z);
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setCustomView(View view0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setDisplayOptions(int v) {
        int v1 = this.tL ^ v;
        this.tL = v;
        if(v1 != 0) {
            if((v1 & 4) != 0) {
                if((v & 4) != 0) {
                    this.aA();
                }
                this.az();
            }
            if((v1 & 3) != 0) {
                this.ax();
            }
            if((v1 & 8) != 0) {
                if((v & 8) == 0) {
                    this.mToolbar.setTitle(null);
                    this.mToolbar.setSubtitle(null);
                }
                else {
                    this.mToolbar.setTitle(this.mTitle);
                    this.mToolbar.setSubtitle(this.mSubtitle);
                }
            }
            if((v1 & 16) != 0) {
                View view0 = this.dK;
                if(view0 != null) {
                    if((v & 16) != 0) {
                        this.mToolbar.addView(view0);
                        return;
                    }
                    this.mToolbar.removeView(view0);
                }
            }
        }
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setIcon(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setIcon(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setLogo(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setLogo(Drawable drawable0) {
        this.tO = drawable0;
        this.ax();
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setMenuCallbacks(Callback menuPresenter$Callback0, androidx.appcompat.view.menu.MenuBuilder.Callback menuBuilder$Callback0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setNavigationContentDescription(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setNavigationContentDescription(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setNavigationIcon(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setNavigationIcon(Drawable drawable0) {
        this.tP = drawable0;
        this.az();
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setNavigationMode(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setVisibility(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setWindowCallback(Window.Callback window$Callback0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public void setWindowTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.DecorToolbar
    public boolean showOverflowMenu() {
    }
}

