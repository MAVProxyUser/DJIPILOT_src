package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow.OnDismissListener;

public abstract class MenuPopup implements AdapterView.OnItemClickListener, MenuPresenter, ShowableListMenu {
    private Rect jj;

    protected boolean Ssss() {
    }

    public abstract void Wwwwwwwwwwwww(boolean arg1);

    protected static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder arg1);

    protected static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListAdapter listAdapter0, ViewGroup viewGroup0, Context context0, int v) {
    }

    protected static MenuAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListAdapter listAdapter0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    public Rect getEpicenterBounds() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context0, MenuBuilder menuBuilder0) {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    public abstract void setAnchorView(View arg1);

    public void setEpicenterBounds(Rect rect0) {
        this.jj = rect0;
    }

    public abstract void setForceShowIcon(boolean arg1);

    public abstract void setGravity(int arg1);

    public abstract void setHorizontalOffset(int arg1);

    public abstract void setOnDismissListener(PopupWindow.OnDismissListener arg1);

    public abstract void setVerticalOffset(int arg1);
}

