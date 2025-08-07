package com.google.android.material.navigation;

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
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;

public class NavigationView extends ScrimInsetsFrameLayout {
    public interface OnNavigationItemSelectedListener {
        boolean onNavigationItemSelected(MenuItem arg1);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public Bundle menuState;

        static {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.google.android.material.navigation.NavigationView.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState createFromParcel(Parcel parcel0) {
            }

            public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            public SavedState[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }
        }

    }

    private static final int[] CHECKED_STATE_SET;
    private static final int[] DISABLED_STATE_SET;
    private static final int PRESENTER_NAVIGATION_VIEW_ID;
    OnNavigationItemSelectedListener listener;
    private final int maxWidth;
    private final NavigationMenu menu;
    private MenuInflater menuInflater;
    private final NavigationMenuPresenter presenter;

    static {
    }

    public NavigationView(Context context0) {
    }

    public NavigationView(Context context0, AttributeSet attributeSet0) {
    }

    public NavigationView(Context context0, AttributeSet attributeSet0, int v) {

        class com.google.android.material.navigation.NavigationView.1 implements Callback {
            com.google.android.material.navigation.NavigationView.1(NavigationView navigationView0) {
            }

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
            }

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public void onMenuModeChange(MenuBuilder menuBuilder0) {
            }
        }

    }

    public void addHeaderView(View view0) {
        this.presenter.addHeaderView(view0);
    }

    private ColorStateList createDefaultColorStateList(int v) {
    }

    public MenuItem getCheckedItem() {
    }

    public int getHeaderCount() {
        return this.presenter.getHeaderCount();
    }

    public View getHeaderView(int v) {
    }

    public Drawable getItemBackground() {
    }

    public int getItemHorizontalPadding() {
    }

    public int getItemIconPadding() {
        return this.presenter.getItemIconPadding();
    }

    public ColorStateList getItemIconTintList() {
    }

    public ColorStateList getItemTextColor() {
    }

    public Menu getMenu() {
    }

    private MenuInflater getMenuInflater() {
        if(this.menuInflater == null) {
            this.menuInflater = new SupportMenuInflater(this.getContext());
        }
        return this.menuInflater;
    }

    public View inflateHeaderView(int v) {
    }

    public void inflateMenu(int v) {
    }

    @Override  // com.google.android.material.internal.ScrimInsetsFrameLayout
    public void onInsetsChanged(WindowInsetsCompat windowInsetsCompat0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        parcelable0.menuState = new Bundle();
        this.menu.savePresenterStates(parcelable0.menuState);
        return parcelable0;
    }

    public void removeHeaderView(View view0) {
    }

    public void setCheckedItem(int v) {
        MenuItem menuItem0 = this.menu.findItem(v);
        if(menuItem0 != null) {
            this.presenter.setCheckedItem(((MenuItemImpl)menuItem0));
        }
    }

    public void setCheckedItem(MenuItem menuItem0) {
    }

    public void setItemBackground(Drawable drawable0) {
        this.presenter.setItemBackground(drawable0);
    }

    public void setItemBackgroundResource(int v) {
    }

    public void setItemHorizontalPadding(int v) {
    }

    public void setItemHorizontalPaddingResource(int v) {
    }

    public void setItemIconPadding(int v) {
    }

    public void setItemIconPaddingResource(int v) {
        int v1 = this.getResources().getDimensionPixelSize(v);
        this.presenter.setItemIconPadding(v1);
    }

    public void setItemIconTintList(ColorStateList colorStateList0) {
    }

    public void setItemTextAppearance(int v) {
        this.presenter.setItemTextAppearance(v);
    }

    public void setItemTextColor(ColorStateList colorStateList0) {
        this.presenter.setItemTextColor(colorStateList0);
    }

    public void setNavigationItemSelectedListener(OnNavigationItemSelectedListener navigationView$OnNavigationItemSelectedListener0) {
        this.listener = navigationView$OnNavigationItemSelectedListener0;
    }
}

