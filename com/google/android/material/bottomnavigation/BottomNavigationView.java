package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.content.ContextCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R.color;
import com.google.android.material.R.dimen;

public class BottomNavigationView extends FrameLayout {
    public interface OnNavigationItemReselectedListener {
        void onNavigationItemReselected(MenuItem arg1);
    }

    public interface OnNavigationItemSelectedListener {
        boolean onNavigationItemSelected(MenuItem arg1);
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        Bundle menuPresenterState;

        static {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.readFromParcel(parcel0, classLoader0);
        }

        public SavedState(Parcelable parcelable0) {
        }

        private void readFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.google.android.material.bottomnavigation.BottomNavigationView.SavedState.1 implements Parcelable.ClassLoaderCreator {
            com.google.android.material.bottomnavigation.BottomNavigationView.SavedState.1() {
                super();
            }

            public SavedState createFromParcel(Parcel parcel0) {
            }

            public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            public SavedState[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final int MENU_PRESENTER_ID;
    private final MenuBuilder menu;
    private MenuInflater menuInflater;
    private final BottomNavigationMenuView menuView;
    private final BottomNavigationPresenter presenter;
    private OnNavigationItemReselectedListener reselectedListener;
    private OnNavigationItemSelectedListener selectedListener;

    public BottomNavigationView(Context context0) {
    }

    public BottomNavigationView(Context context0, AttributeSet attributeSet0) {
    }

    public BottomNavigationView(Context context0, AttributeSet attributeSet0, int v) {

        class com.google.android.material.bottomnavigation.BottomNavigationView.1 implements Callback {
            com.google.android.material.bottomnavigation.BottomNavigationView.1() {
                BottomNavigationView.this = bottomNavigationView0;
                super();
            }

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
            }

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public void onMenuModeChange(MenuBuilder menuBuilder0) {
            }
        }

    }

    static OnNavigationItemReselectedListener access$000(BottomNavigationView bottomNavigationView0) {
        return bottomNavigationView0.reselectedListener;
    }

    static OnNavigationItemSelectedListener access$100(BottomNavigationView bottomNavigationView0) {
    }

    private void addCompatibilityTopDivider(Context context0) {
        View view0 = new View(context0);
        view0.setBackgroundColor(ContextCompat.Wwwwwwwwwwwwwwwww(context0, color.design_bottom_navigation_shadow_color));
        view0.setLayoutParams(new FrameLayout.LayoutParams(-1, this.getResources().getDimensionPixelSize(dimen.design_bottom_navigation_shadow_height)));
        this.addView(view0);
    }

    public Drawable getItemBackground() {
    }

    public int getItemBackgroundResource() {
    }

    public int getItemIconSize() {
        return this.menuView.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
    }

    public int getItemTextAppearanceActive() {
    }

    public int getItemTextAppearanceInactive() {
    }

    public ColorStateList getItemTextColor() {
    }

    public int getLabelVisibilityMode() {
    }

    public int getMaxItemCount() {
    }

    public Menu getMenu() {
    }

    private MenuInflater getMenuInflater() {
    }

    public int getSelectedItemId() {
    }

    public void inflateMenu(int v) {
        this.presenter.setUpdateSuspended(true);
        this.getMenuInflater().inflate(v, this.menu);
        this.presenter.setUpdateSuspended(false);
        this.presenter.updateMenuView(true);
    }

    public boolean isItemHorizontalTranslationEnabled() {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    public void setItemBackground(Drawable drawable0) {
    }

    public void setItemBackgroundResource(int v) {
        this.menuView.setItemBackgroundRes(v);
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        if(this.menuView.isItemHorizontalTranslationEnabled() != z) {
            this.menuView.setItemHorizontalTranslationEnabled(z);
            this.presenter.updateMenuView(false);
        }
    }

    public void setItemIconSize(int v) {
    }

    public void setItemIconSizeRes(int v) {
        this.setItemIconSize(this.getResources().getDimensionPixelSize(v));
    }

    public void setItemIconTintList(ColorStateList colorStateList0) {
    }

    public void setItemTextAppearanceActive(int v) {
    }

    public void setItemTextAppearanceInactive(int v) {
    }

    public void setItemTextColor(ColorStateList colorStateList0) {
        this.menuView.setItemTextColor(colorStateList0);
    }

    public void setLabelVisibilityMode(int v) {
    }

    public void setOnNavigationItemReselectedListener(OnNavigationItemReselectedListener bottomNavigationView$OnNavigationItemReselectedListener0) {
    }

    public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener bottomNavigationView$OnNavigationItemSelectedListener0) {
    }

    public void setSelectedItemId(int v) {
    }
}

