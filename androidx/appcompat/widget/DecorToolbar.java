package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window.Callback;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.core.view.ViewPropertyAnimatorCompat;

public interface DecorToolbar {
    ViewGroup D();

    void E();

    void F();

    int G();

    int H();

    boolean Illllllll();

    boolean Illlllllll();

    void Illllllllllllllllllll(int arg1);

    void Illlllllllllllllllllll(int arg1);

    void Kkkkkkkkk(int arg1);

    boolean O000();

    void Wwwwwwwwwwwwwwwwwwwwww(Drawable arg1);

    ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu arg1, Callback arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter arg1, AdapterView.OnItemSelectedListener arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollingTabContainerView arg1);

    void Xxxxxxxxxx();

    boolean canShowOverflowMenu();

    void collapseActionView();

    void dismissPopupMenus();

    Context getContext();

    View getCustomView();

    int getDisplayOptions();

    int getHeight();

    Menu getMenu();

    int getNavigationMode();

    CharSequence getSubtitle();

    CharSequence getTitle();

    int getVisibility();

    boolean hasExpandedActionView();

    boolean hideOverflowMenu();

    boolean isOverflowMenuShowPending();

    boolean isOverflowMenuShowing();

    boolean isTitleTruncated();

    void restoreHierarchyState(SparseArray arg1);

    void saveHierarchyState(SparseArray arg1);

    void setBackgroundDrawable(Drawable arg1);

    void setCollapsible(boolean arg1);

    void setCustomView(View arg1);

    void setDisplayOptions(int arg1);

    void setHomeButtonEnabled(boolean arg1);

    void setIcon(int arg1);

    void setIcon(Drawable arg1);

    void setLogo(int arg1);

    void setLogo(Drawable arg1);

    void setMenuCallbacks(Callback arg1, androidx.appcompat.view.menu.MenuBuilder.Callback arg2);

    void setNavigationContentDescription(int arg1);

    void setNavigationContentDescription(CharSequence arg1);

    void setNavigationIcon(int arg1);

    void setNavigationIcon(Drawable arg1);

    void setNavigationMode(int arg1);

    void setSubtitle(CharSequence arg1);

    void setTitle(CharSequence arg1);

    void setVisibility(int arg1);

    void setWindowCallback(Window.Callback arg1);

    void setWindowTitle(CharSequence arg1);

    boolean showOverflowMenu();
}

